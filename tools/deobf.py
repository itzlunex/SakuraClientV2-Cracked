"""Sakura Client v2 deobfuscator.

Pipeline:
  1. Discover all string-decryption classes (ChaCha20-Poly1305 pattern).
  2. For each, parse its two key-material classes and build the 32-byte
     ChaCha20 key.
  3. Decrypt every Base64 payload appearing in `<DecryptClass>.<method>("...")`.
  4. Collect declared identifiers across the codebase; build rename map.
  5. Emit deobfuscated .java files under src/, with inline decrypted strings
     and semantically renamed packages/classes/methods/fields.
"""

from __future__ import annotations

import os
import re
import sys
import json
import struct
import base64
import pathlib
from typing import Dict, List, Tuple, Optional

from cryptography.hazmat.primitives.ciphers.aead import ChaCha20Poly1305

ROOT = pathlib.Path(r"C:\Users\Admin\Downloads\SakuraClient-v2")
OUT = pathlib.Path(r"C:\Users\Admin\Downloads\OJBS-CLAUDE\src")
OBF_ROOT = ROOT / "i9pNQDNVPD2Hn"
JAVA_FILES: List[pathlib.Path] = []


# ---------------------------------------------------------------------------
# Long math helpers (64-bit)

MASK64 = (1 << 64) - 1


def s64(v: int) -> int:
    v &= MASK64
    return v - (1 << 64) if v & (1 << 63) else v


def u64(v: int) -> int:
    return v & MASK64


def rotl(v: int, n: int) -> int:
    v = u64(v)
    n &= 63
    return u64((v << n) | (v >> (64 - n))) if n else v


def rotr(v: int, n: int) -> int:
    v = u64(v)
    n &= 63
    return u64((v >> n) | (v << (64 - n))) if n else v


# ---------------------------------------------------------------------------
# Scan filesystem

def collect_files() -> None:
    for p in OBF_ROOT.rglob("*.java"):
        JAVA_FILES.append(p)


# ---------------------------------------------------------------------------
# Key-material class parsing
#
# Each method body looks like:
#   return Long.rotateLeft(A, B) ^ C;
#   return Long.rotateRight(A, B) - C;      (subtraction form)
# where A, B, C are long literals (may be negative).

LONG_METHOD_RE = re.compile(
    r"public\s+static\s+long\s+(\w+)\s*\(\s*\)\s*\{\s*"
    r"return\s+Long\.(rotateLeft|rotateRight)\s*\(\s*(-?\d+)L?\s*,\s*(-?\d+)\s*\)"
    r"\s*([\^\-])\s*(-?\d+)L?\s*;\s*\}",
    re.S,
)


def parse_key_class(path: pathlib.Path) -> Dict[str, int]:
    """Return mapping method_name -> computed long value (as unsigned 64-bit)."""
    text = path.read_text(encoding="utf-8", errors="replace")
    result: Dict[str, int] = {}
    for m in LONG_METHOD_RE.finditer(text):
        name, op, a, b, bin_op, c = m.groups()
        a, b, c = int(a), int(b), int(c)
        val = rotl(a, b) if op == "rotateLeft" else rotr(a, b)
        if bin_op == "^":
            val = val ^ u64(c)
        else:
            val = u64(s64(val) - c)
        result[name] = val
    return result


# ---------------------------------------------------------------------------
# Decryptor-class parsing
#
# Shape:
#   package <pkg>;
#   ...
#   public final class <Cls> {
#      public static String[] <method>(String var0) {
#          ...
#          .putLong(K1.m1() ^ K2.m1()).putLong(K1.m2() ^ K2.m2())
#          .putLong(K1.m3() ^ K2.m3()).putLong(K1.m4() ^ K2.m4())
#          ...
#      }
#   }

PKG_RE = re.compile(r"^package\s+([\w.]+)\s*;", re.M)
CLASS_RE = re.compile(
    r"\b(?:public\s+|final\s+|abstract\s+|static\s+)*"
    r"(class|interface|enum|record|@interface)\s+(\w+)",
)
DECRYPT_METHOD_RE = re.compile(
    r"public\s+static\s+String\[\]\s+(\w+)\s*\(\s*String\s+\w+\s*\)",
)
KEY_LINE_RE = re.compile(
    r"\.putLong\(\s*(\w+)\s*\.\s*(\w+)\s*\(\s*\)\s*\^\s*(\w+)\s*\.\s*(\w+)\s*\(\s*\)\s*\)"
)


def parse_decryptor(path: pathlib.Path):
    """Return (class_name, decrypt_method_name, key_bytes) or None."""
    text = path.read_text(encoding="utf-8", errors="replace")
    if "ChaCha20-Poly1305" not in text:
        return None
    cls = None
    for m in CLASS_RE.finditer(text):
        cls = m.group(2)
        break
    mm = DECRYPT_METHOD_RE.search(text)
    if not (cls and mm):
        return None
    method = mm.group(1)
    key_refs = KEY_LINE_RE.findall(text)
    if len(key_refs) < 4:
        return None
    # resolve each referenced key class
    long_values: List[int] = []
    for k1_cls, k1_m, k2_cls, k2_m in key_refs[:4]:
        v1 = _resolve_long(k1_cls, k1_m)
        v2 = _resolve_long(k2_cls, k2_m)
        if v1 is None or v2 is None:
            return None
        long_values.append(v1 ^ v2)
    key = b"".join(struct.pack(">Q", v) for v in long_values)  # Java BE
    return cls, method, key


_KEY_CLASS_CACHE: Dict[str, Dict[str, int]] = {}


def _resolve_long(cls_name: str, method_name: str) -> Optional[int]:
    if cls_name not in _KEY_CLASS_CACHE:
        # find the class file
        candidate = None
        for p in JAVA_FILES:
            if p.stem == cls_name:
                candidate = p
                break
        if not candidate:
            return None
        _KEY_CLASS_CACHE[cls_name] = parse_key_class(candidate)
    return _KEY_CLASS_CACHE[cls_name].get(method_name)


# ---------------------------------------------------------------------------
# String decryption

def decrypt_payload(key: bytes, payload_b64: str) -> List[str]:
    raw = base64.b64decode(payload_b64)
    nonce = raw[:12]
    ct = raw[12:]
    chacha = ChaCha20Poly1305(key)
    pt = chacha.decrypt(nonce, ct, None)
    # Parse: int count, then [int len, chars[len]] * count, big-endian chars
    out: List[str] = []
    off = 0
    count = struct.unpack(">i", pt[off:off + 4])[0]
    off += 4
    for _ in range(count):
        ln = struct.unpack(">i", pt[off:off + 4])[0]
        off += 4
        chars = pt[off:off + ln * 2]
        off += ln * 2
        s = chars.decode("utf-16-be")
        out.append(s)
    return out


# ---------------------------------------------------------------------------

def main():
    collect_files()
    print(f"[+] {len(JAVA_FILES)} java files", file=sys.stderr)

    # Pass 1: enumerate decryptors
    decryptors: Dict[Tuple[str, str], bytes] = {}  # (class, method) -> key
    decrypt_class_set = set()
    for p in JAVA_FILES:
        try:
            r = parse_decryptor(p)
        except Exception as e:
            print(f"  parse fail {p.name}: {e}", file=sys.stderr)
            continue
        if r:
            cls, method, key = r
            decryptors[(cls, method)] = key
            decrypt_class_set.add(cls)
    print(f"[+] {len(decryptors)} decryptors resolved", file=sys.stderr)

    # Dump for stage 2
    out_dir = pathlib.Path(r"C:\Users\Admin\Downloads\OJBS-CLAUDE\tools\out")
    out_dir.mkdir(parents=True, exist_ok=True)
    # test: decrypt one known payload (meBzBogwedKqajpmj99Vnx from xXxxJmyZeeXzZFfbLgvX5P.java)
    test_b64 = ("v4cfi69u/mTdQ5K2dlJwut99RY9nNtKUhSG1lku6fSGkY8U3W7MAF5QvtT/p8x1z6XzKEJlEDkTwxUeGIhD1L+/Fb95mLfVOlEOu+2hbXFErwKmgRUWBxAMtNA8GNbC/NimjX+B8Ul2UtgZkUUaOLuNUNaIehScpERYhFJa6tqqMKrUmhfReHti1GonIvt+chJJVpXPu+onqPpLhlZdCP4DrXZ6xYj47FhQBhA1v0Il2VqQS")
    key = decryptors.get(("Zntsy3yfUL8D5a4", "UNqNofoxvkZKyhxQ"))
    if key:
        try:
            decoded = decrypt_payload(key, test_b64)
            print("[+] test decrypt:", decoded)
        except Exception as e:
            print(f"[!] test decrypt failed: {e}", file=sys.stderr)
    else:
        print("[!] test key not found", file=sys.stderr)

    # Save manifest
    with open(out_dir / "decryptors.json", "w") as f:
        json.dump({f"{c}.{m}": key.hex() for (c, m), key in decryptors.items()},
                  f, indent=2)
    print(f"[+] manifest -> {out_dir/'decryptors.json'}", file=sys.stderr)


if __name__ == "__main__":
    main()
