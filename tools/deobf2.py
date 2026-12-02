"""Sakura Client v2 full deobfuscator.

Produces deobfuscated source tree in OUT.
  * Decrypts every ChaCha20-Poly1305 string literal inline.
  * Renames packages i9pNQDNVPD2Hn.<obf> -> com.sakura.<semantic>.
  * Renames all declared obfuscated class / method / field identifiers
    to stable readable names.
  * Writes META-INF, assets, fabric.mod.json, mixins.json alongside.
"""

from __future__ import annotations

import os
import re
import sys
import json
import shutil
import struct
import base64
import pathlib
from collections import defaultdict
from typing import Dict, List, Tuple, Optional, Set

from cryptography.hazmat.primitives.ciphers.aead import ChaCha20Poly1305

ROOT = pathlib.Path(r"C:\Users\Admin\Downloads\SakuraClient-v2")
OUT = pathlib.Path(r"C:\Users\Admin\Downloads\OJBS-CLAUDE\src")
OBF_ROOT = ROOT / "i9pNQDNVPD2Hn"

# Semantic package rename (top-level obfuscated dir -> final segment under com.sakura)
PACKAGE_MAP: Dict[str, str] = {
    "vMjEmBm2hQYWbsWYMtAjMy":  "client",
    "mPDgxyTFbnT8rZJm":        "mixins",
    "p2QZewirbadrNU":          "modules",
    "pvbs8tzRPcF6Ywc":         "render",
    "qCsB2ZhfYjCsd5y2hJoGFT":  "shaders",
    "QSbUpwLoLdmHMzDB8c9gV":   "gui",
    "S3HfNKCf9Zv7brN9wZMitSA": "screens",
    "SFZGj4RjXzUTw":           "config",
    "TJEtXQ4adnpzjouDWDnvP9K": "worldutil",
    "VaTsPp3jq6VNBSvf":        "hud",
    "h8YdUS9notbEFJwovD32BVLH":"events",
    "dLeC7a92YmkwcJVfuK57jZd": "loader",
    "dagf8DFjovZUVjY":         "util",
    "iPGk39ZwRcFPpMqFyt5sw":   "math",
    "VMyjCbJdnR9zJdu47N5":     "internal",
}
NEW_ROOT_PKG = ("com", "sakura")

# Hand-picked semantic names for specific obfuscated classes.
NAMED_CLASSES: Dict[str, str] = {
    "tpaXiMWLmb2icjT7ypktFGj":  "SakuraClient",          # Fabric entrypoint
    "xXxxJmyZeeXzZFfbLgvX5P":   "LegacyConfigMigrator",  # Migrates nyxvisuals.json
    "Zntsy3yfUL8D5a4":          "StringCrypt0",          # First string decryptor
    "VVxqhk4njgpaNqkg":         "KeyMat0A",
    "HrvJxU8RsaPbWbUvRqqZErwG": "KeyMat0B",
    "UHdXMBqQ8FkhpaRbS":        "ConfigPaths",
    "XPf5Da54GDRz5":            "Events",
    "nqiG9biVS3fY4hMAP":        "ClientEvents",
    "jGNqe5fE6jv7t":            "Bootstrap",
}

MASK64 = (1 << 64) - 1

def s64(v): v &= MASK64; return v - (1 << 64) if v & (1 << 63) else v
def u64(v): return v & MASK64
def rotl(v, n):
    v = u64(v); n &= 63
    return u64((v << n) | (v >> (64 - n))) if n else v
def rotr(v, n):
    v = u64(v); n &= 63
    return u64((v >> n) | (v << (64 - n))) if n else v


# ---------------------------------------------------------------------------
# Regexes

PKG_RE = re.compile(r"^package\s+([\w.]+)\s*;", re.M)
IMPORT_RE = re.compile(r"^import\s+(?:static\s+)?([\w.]+(?:\.\*)?)\s*;", re.M)
MIXIN_ANN_RE = re.compile(r"@Mixin\s*\((?P<body>[^)]*)\)", re.S)
MIXIN_VALUE_RE = re.compile(
    r"(?:value\s*=\s*)?\{?\s*([A-Za-z_][\w.]*)\s*\.class",
)
MIXIN_TARGETS_RE = re.compile(
    r"targets\s*=\s*\{?\s*\"([^\"]+)\"",
)

LONG_METHOD_RE = re.compile(
    r"public\s+static\s+long\s+(\w+)\s*\(\s*\)\s*\{\s*"
    r"return\s+Long\.(rotateLeft|rotateRight)\s*\(\s*(-?\d+)L?\s*,\s*(-?\d+)\s*\)"
    r"\s*([\^\-])\s*(-?\d+)L?\s*;\s*\}",
    re.S,
)
CLASS_HEAD_RE = re.compile(
    r"\b(?:public\s+|private\s+|protected\s+|final\s+|abstract\s+|static\s+|sealed\s+|non-sealed\s+)*"
    r"(class|interface|enum|record|@interface)\s+(\w+)",
)
DECRYPT_METHOD_RE = re.compile(
    r"public\s+static\s+String\[\]\s+(\w+)\s*\(\s*String\s+\w+\s*\)",
)
KEY_LINE_RE = re.compile(
    r"\.putLong\(\s*(\w+)\s*\.\s*(\w+)\s*\(\s*\)\s*\^\s*(\w+)\s*\.\s*(\w+)\s*\(\s*\)\s*\)"
)

# ---------------------------------------------------------------------------
# File discovery

JAVA_FILES: List[pathlib.Path] = []

def collect_files():
    for p in OBF_ROOT.rglob("*.java"):
        JAVA_FILES.append(p)

# ---------------------------------------------------------------------------
# Key-material parsing

_KEY_CLASS_CACHE: Dict[str, Dict[str, int]] = {}
_FILE_BY_STEM: Dict[str, pathlib.Path] = {}


def _locate_class(name: str) -> Optional[pathlib.Path]:
    return _FILE_BY_STEM.get(name)


def parse_key_class(path: pathlib.Path) -> Dict[str, int]:
    text = path.read_text(encoding="utf-8", errors="replace")
    result: Dict[str, int] = {}
    for m in LONG_METHOD_RE.finditer(text):
        name, op, a, b, bin_op, c = m.groups()
        a, b, c = int(a), int(b), int(c)
        val = rotl(a, b) if op == "rotateLeft" else rotr(a, b)
        val = val ^ u64(c) if bin_op == "^" else u64(s64(val) - c)
        result[name] = val
    return result


def _resolve_long(cls_name: str, method_name: str) -> Optional[int]:
    if cls_name not in _KEY_CLASS_CACHE:
        p = _locate_class(cls_name)
        if not p:
            return None
        _KEY_CLASS_CACHE[cls_name] = parse_key_class(p)
    return _KEY_CLASS_CACHE[cls_name].get(method_name)


def discover_decryptors() -> Dict[Tuple[str, str], bytes]:
    out: Dict[Tuple[str, str], bytes] = {}
    for p in JAVA_FILES:
        text = p.read_text(encoding="utf-8", errors="replace")
        if "ChaCha20-Poly1305" not in text:
            continue
        cls_m = CLASS_HEAD_RE.search(text)
        mm = DECRYPT_METHOD_RE.search(text)
        if not (cls_m and mm):
            continue
        cls = cls_m.group(2)
        method = mm.group(1)
        key_refs = KEY_LINE_RE.findall(text)
        if len(key_refs) < 4:
            continue
        long_values: List[int] = []
        ok = True
        for k1_cls, k1_m, k2_cls, k2_m in key_refs[:4]:
            v1 = _resolve_long(k1_cls, k1_m)
            v2 = _resolve_long(k2_cls, k2_m)
            if v1 is None or v2 is None:
                ok = False
                break
            long_values.append(v1 ^ v2)
        if not ok:
            continue
        key = b"".join(struct.pack(">Q", v) for v in long_values)
        out[(cls, method)] = key
    return out


# ---------------------------------------------------------------------------

def decrypt_payload(key: bytes, payload_b64: str) -> List[str]:
    raw = base64.b64decode(payload_b64)
    nonce = raw[:12]
    ct = raw[12:]
    pt = ChaCha20Poly1305(key).decrypt(nonce, ct, None)
    off = 0
    count = struct.unpack(">i", pt[off:off + 4])[0]; off += 4
    out: List[str] = []
    for _ in range(count):
        ln = struct.unpack(">i", pt[off:off + 4])[0]; off += 4
        s = pt[off:off + ln * 2].decode("utf-16-be"); off += ln * 2
        out.append(s)
    return out


def java_str_lit(s: str) -> str:
    """Render s as a Java string literal."""
    out = ['"']
    for ch in s:
        o = ord(ch)
        if ch == "\\": out.append("\\\\")
        elif ch == '"': out.append('\\"')
        elif ch == "\n": out.append("\\n")
        elif ch == "\r": out.append("\\r")
        elif ch == "\t": out.append("\\t")
        elif ch == "\b": out.append("\\b")
        elif ch == "\f": out.append("\\f")
        elif 0x20 <= o < 0x7f: out.append(ch)
        else:
            out.append(f"\\u{o:04x}")
    out.append('"')
    return "".join(out)


# ---------------------------------------------------------------------------
# Declaration collection

# Match top-level + nested declarations loosely; we scan with regexes rather
# than a proper parser. This handles the decompiled output which is regular.

# field: <mods>* <type> <name>[,=;]
# method: <mods>* <type> <name>(
# We only rename obfuscated-looking names (length>=8, mixed case + digit, or length>=10 mixed).

OBF_RE = re.compile(r"^[A-Za-z][A-Za-z0-9_]{7,}$")


def looks_obfuscated(name: str) -> bool:
    if not OBF_RE.match(name):
        return False
    has_upper = any(c.isupper() for c in name)
    has_lower = any(c.islower() for c in name)
    has_digit = any(c.isdigit() for c in name)
    if not (has_upper and has_lower):
        return False
    if has_digit:
        return True
    # No digit: use case-transition density to distinguish English CamelCase
    # (few transitions per word) from random-case obfuscation (many).
    letters = [c for c in name if c.isalpha()]
    transitions = sum(
        1 for i in range(1, len(letters))
        if letters[i].isupper() != letters[i - 1].isupper()
    )
    return transitions >= 4 and transitions / len(letters) > 0.35


# Reserved — never rename these names even if they look obfuscated-ish.
KEYWORDS = set("""
abstract assert boolean break byte case catch char class const continue default
do double else enum extends final finally float for goto if implements import
instanceof int interface long native new package private protected public return
short static strictfp super switch synchronized this throw throws transient try
void volatile while true false null var yield record sealed permits non-sealed
""".split())


def collect_declarations():
    """Walk all files, collect declared identifiers.

    Returns:
      pkg_segments: set of obfuscated package segments (second-level and deeper)
      class_names:  obf class name -> source file path
      method_names: set of obf method names
      field_names:  set of obf field names
    """
    pkg_segments: Set[str] = set()
    class_names: Dict[str, pathlib.Path] = {}
    method_names: Set[str] = set()
    field_names: Set[str] = set()

    # method/field regex at class-body indentation.
    # Simplified: look for lines like:
    #   <mods>* <type> name(   -> method
    #   <mods>* <type> name;   -> field
    #   <mods>* <type> name =  -> field
    #   <mods>* <type> name,   -> field (multi decl)

    MOD = r"(?:public|private|protected|static|final|abstract|synchronized|native|volatile|transient|default|strictfp)\s+"
    TYPE = r"(?:[\w.]+(?:\s*<[^>]*>)?(?:\[\])*)"

    METHOD_RE = re.compile(
        rf"^\s*(?:{MOD})*{TYPE}\s+(\w+)\s*\(",
        re.M,
    )
    FIELD_RE = re.compile(
        rf"^\s*(?:{MOD})+{TYPE}\s+(\w+)\s*[,=;]",
        re.M,
    )

    for p in JAVA_FILES:
        text = p.read_text(encoding="utf-8", errors="replace")
        # package segments
        pm = PKG_RE.search(text)
        if pm:
            segs = pm.group(1).split(".")
            # first seg is top-level dir; map it, then everything after is obf pkg
            for seg in segs[1:]:
                pkg_segments.add(seg)
        # class name = file stem (consistent since javac requires it for public classes)
        stem = p.stem
        if stem not in KEYWORDS and looks_obfuscated(stem):
            class_names[stem] = p
        # also gather nested class names
        for m in CLASS_HEAD_RE.finditer(text):
            name = m.group(2)
            if name in KEYWORDS:
                continue
            if looks_obfuscated(name):
                class_names.setdefault(name, p)
        # methods + fields
        for m in METHOD_RE.finditer(text):
            name = m.group(1)
            if name in KEYWORDS: continue
            if looks_obfuscated(name):
                method_names.add(name)
        for m in FIELD_RE.finditer(text):
            name = m.group(1)
            if name in KEYWORDS: continue
            if looks_obfuscated(name):
                field_names.add(name)

    return pkg_segments, class_names, method_names, field_names


# ---------------------------------------------------------------------------
# Rename map

def build_rename_map(pkg_segments, class_names, method_names, field_names, mixin_targets):
    rename: Dict[str, str] = {}

    # Packages: obf segment -> semantic
    for obf, nice in PACKAGE_MAP.items():
        rename[obf] = nice
    # Top-level root
    rename["i9pNQDNVPD2Hn"] = "com_sakura_ROOT"  # handled specially

    # Any OTHER package segments we didn't map
    extras = sorted(seg for seg in pkg_segments if seg not in rename)
    for i, seg in enumerate(extras):
        rename[seg] = f"pkg_{i:02d}"

    # Classes
    used = set(rename.values())
    # First: named manual overrides
    for obf, nice in NAMED_CLASSES.items():
        if obf in class_names and obf not in rename:
            nice2 = unique(nice, used)
            rename[obf] = nice2
            used.add(nice2)
    # Then: Mixin classes get names from their target
    class_counter = 0
    for obf, path in sorted(class_names.items()):
        if obf in rename:
            continue
        if obf in mixin_targets:
            target = mixin_targets[obf]
            nice = sanitize_mixin_name(target)
            nice = unique(nice, used)
        else:
            class_counter += 1
            nice = f"C{class_counter:04d}"
        rename[obf] = nice
        used.add(nice)

    # Methods
    mcount = 0
    for name in sorted(method_names):
        if name in rename: continue
        mcount += 1
        rename[name] = f"m{mcount:04d}"
    # Fields
    fcount = 0
    for name in sorted(field_names):
        if name in rename: continue
        fcount += 1
        rename[name] = f"f{fcount:04d}"

    return rename


def unique(name: str, used: Set[str]) -> str:
    if name not in used:
        return name
    i = 2
    while f"{name}_{i}" in used:
        i += 1
    return f"{name}_{i}"


def sanitize_mixin_name(target: str) -> str:
    target = target.strip().strip('"').strip()
    if target.endswith(".class"):
        target = target[:-6]
    target = re.split(r"[<\s]", target)[0]
    base = target.rsplit(".", 1)[-1]
    base = re.sub(r"[^A-Za-z0-9_]", "", base)
    if not base:
        return "MixinUnknown"
    # Yarn intermediary form: class_NNNN -> MixinC_NNNN (cleaner)
    m = re.fullmatch(r"class_(\d+)", base)
    if m:
        return "MixinMc_" + m.group(1)
    return "Mixin" + base


def collect_mixin_targets() -> Dict[str, str]:
    """For each class file, if it has @Mixin(X.class) or @Mixin(targets="..."),
    map its obf class name -> target class string.
    """
    out: Dict[str, str] = {}
    for p in JAVA_FILES:
        text = p.read_text(encoding="utf-8", errors="replace")
        m = MIXIN_ANN_RE.search(text)
        if not m: continue
        body = m.group("body")
        target = None
        tm = MIXIN_VALUE_RE.search(body)
        if tm:
            target = tm.group(1)
        else:
            tt = MIXIN_TARGETS_RE.search(body)
            if tt:
                target = tt.group(1)
        if not target:
            continue
        after = text[m.end():]
        cm = CLASS_HEAD_RE.search(after)
        if cm:
            out[cm.group(2)] = target
    return out


# ---------------------------------------------------------------------------
# Main rewrite

def apply_renames(text: str, rename: Dict[str, str]) -> str:
    """Replace whole-word identifiers using rename map, but only ones that
    actually appear in the map (safer against stray keyword replacement)."""
    # Build a single alternation regex of rename keys, longest-first.
    if not rename:
        return text
    keys = sorted(rename.keys(), key=len, reverse=True)
    pat = re.compile(r"\b(?:" + "|".join(re.escape(k) for k in keys) + r")\b")
    def repl(m):
        return rename.get(m.group(0), m.group(0))
    return pat.sub(repl, text)


# Find calls to decrypt method and inline the decrypted string[].
# Pattern:  <DecryptClass>.<method>("...base64...")

def build_decrypt_pattern(decryptors: Dict[Tuple[str, str], bytes]):
    alts = []
    for cls, method in decryptors.keys():
        alts.append(re.escape(f"{cls}.{method}"))
    # Also handle fully-qualified calls
    joined = "(?:" + "|".join(alts) + ")"
    return re.compile(
        joined + r"""\s*\(\s*"((?:\\.|[^"\\])*)"\s*\)""",
        re.S,
    )


def inline_decrypts(text: str, decryptors, decrypt_pattern):
    if decrypt_pattern is None:
        return text

    def repl(m):
        call = m.group(0)
        # recover which (cls, method)
        inside = call.split('(', 1)[0].strip()
        # qualified name may be `Cls.method` - match
        parts = inside.rsplit(".", 1)
        if len(parts) != 2:
            return call
        cls = parts[0]
        # may have package prefix on fully qualified ref - strip to simple
        cls = cls.rsplit(".", 1)[-1]
        method = parts[1]
        key = decryptors.get((cls, method))
        if key is None:
            return call
        payload = m.group(1)
        # unescape the Java string literal to get raw base64
        payload = re.sub(r'\\(.)', r'\1', payload)
        try:
            arr = decrypt_payload(key, payload)
        except Exception:
            return call
        # produce Java array literal
        inner = ", ".join(java_str_lit(s) for s in arr)
        return f"new String[]{{{inner}}}"

    return decrypt_pattern.sub(repl, text)


def rewrite_package(text: str, rename: Dict[str, str]) -> str:
    """Rewrite package and import statements with the new root prefix."""
    def pkg_repl(m):
        parts = m.group(1).split(".")
        return "package " + ".".join(_remap_pkg(parts)) + ";"

    def imp_repl(m):
        imp = m.group(1)
        # Only remap imports that start with the obf root package
        if imp.startswith("i9pNQDNVPD2Hn."):
            parts = imp.split(".")
            return "import " + ".".join(_remap_pkg(parts)) + ";"
        return m.group(0)

    text = PKG_RE.sub(pkg_repl, text)
    text = IMPORT_RE.sub(imp_repl, text)
    return text


def _remap_pkg(parts: List[str]) -> List[str]:
    """Translate an obf package / FQN path into the new tree.

    First segment i9pNQDNVPD2Hn -> com.sakura (two segments).
    Second segment: PACKAGE_MAP lookup, else pkg_NN.
    """
    if not parts or parts[0] != "i9pNQDNVPD2Hn":
        return parts
    out = list(NEW_ROOT_PKG)
    if len(parts) >= 2:
        sem = PACKAGE_MAP.get(parts[1], "pkg_" + parts[1][:6])
        out.append(sem)
    # remaining — class names, handled by rename map elsewhere
    out.extend(parts[2:])
    return out


# ---------------------------------------------------------------------------
# File output path computation

def compute_out_path(src_path: pathlib.Path, rename_classes: Dict[str, str]) -> pathlib.Path:
    """Map an obfuscated source path to the new src tree path."""
    rel = src_path.relative_to(OBF_ROOT)   # e.g. VMyjCbJdnR9zJdu47N5/Foo.java
    parts = list(rel.parts)
    # replace each directory segment
    new_dirs = []
    for seg in parts[:-1]:
        new_dirs.append(PACKAGE_MAP.get(seg, "pkg_" + seg[:6]))
    # file name: rename class, add .java
    stem = parts[-1][:-5]
    nice = rename_classes.get(stem, stem)
    new_dirs.append(nice + ".java")
    return OUT / "com" / "sakura" / pathlib.Path(*new_dirs)


# ---------------------------------------------------------------------------
# Main

def main():
    collect_files()
    for p in JAVA_FILES:
        _FILE_BY_STEM[p.stem] = p

    print(f"[+] files: {len(JAVA_FILES)}", file=sys.stderr)

    decryptors = discover_decryptors()
    print(f"[+] decryptors: {len(decryptors)}", file=sys.stderr)

    mixin_targets = collect_mixin_targets()
    print(f"[+] mixin targets: {len(mixin_targets)}", file=sys.stderr)

    pkgs, classes, methods, fields = collect_declarations()
    print(f"[+] pkg segments: {len(pkgs)}", file=sys.stderr)
    print(f"[+] classes:      {len(classes)}", file=sys.stderr)
    print(f"[+] methods (obf):{len(methods)}", file=sys.stderr)
    print(f"[+] fields (obf): {len(fields)}", file=sys.stderr)

    rename = build_rename_map(pkgs, classes, methods, fields, mixin_targets)
    # Hard safety net: strip Java keywords & common base-type names from map
    FORBIDDEN = KEYWORDS | {
        "String", "Object", "Integer", "Long", "Boolean", "Float", "Double",
        "Byte", "Short", "Character", "Number", "System", "Math", "Arrays",
        "List", "Map", "Set", "Collection", "Iterator", "Optional", "Stream",
        "Runnable", "Thread", "Exception", "Throwable", "Error",
    }
    for k in list(rename.keys()):
        if k in FORBIDDEN:
            del rename[k]

    # save manifest
    manifest_dir = pathlib.Path(r"C:\Users\Admin\Downloads\OJBS-CLAUDE\tools\out")
    manifest_dir.mkdir(parents=True, exist_ok=True)
    with open(manifest_dir / "rename.json", "w", encoding="utf-8") as f:
        json.dump(rename, f, indent=2, sort_keys=True)
    with open(manifest_dir / "mixins.json", "w", encoding="utf-8") as f:
        json.dump(mixin_targets, f, indent=2, sort_keys=True)

    dec_pat = build_decrypt_pattern(decryptors)

    # Clean / prep OUT
    if OUT.exists():
        shutil.rmtree(OUT)
    OUT.mkdir(parents=True, exist_ok=True)

    # Build class-name-only rename map (for file-path computation)
    class_rename = {k: v for k, v in rename.items() if k in classes}

    # Pre-build pattern for identifier rename (whole word)
    # single pass with lookup is fine
    counter = 0
    for p in JAVA_FILES:
        text = p.read_text(encoding="utf-8", errors="replace")
        text = inline_decrypts(text, decryptors, dec_pat)
        text = rewrite_package(text, rename)
        text = apply_renames(text, rename)
        out_path = compute_out_path(p, class_rename)
        out_path.parent.mkdir(parents=True, exist_ok=True)
        out_path.write_text(text, encoding="utf-8")
        counter += 1
    print(f"[+] wrote {counter} files to {OUT}", file=sys.stderr)

    # Copy META-INF, assets, fabric.mod.json, mixins.json, etc.
    for extra in ("assets", "META-INF", "sakurabridge"):
        s = ROOT / extra
        if s.exists():
            d = pathlib.Path(r"C:\Users\Admin\Downloads\OJBS-CLAUDE") / extra
            if d.exists():
                shutil.rmtree(d)
            shutil.copytree(s, d)

    # Rewrite fabric.mod.json / mixins.json with new entrypoint
    fm_in = (ROOT / "fabric.mod.json").read_text(encoding="utf-8")
    fm = json.loads(fm_in)
    orig_entry = fm["entrypoints"]["client"][0]
    parts = orig_entry.split(".")
    parts = _remap_pkg(parts)
    # last part is the class — translate too
    parts[-1] = rename.get(parts[-1], parts[-1])
    fm["entrypoints"]["client"][0] = ".".join(parts)
    (pathlib.Path(r"C:\Users\Admin\Downloads\OJBS-CLAUDE") / "fabric.mod.json").write_text(
        json.dumps(fm, indent=2), encoding="utf-8")

    mx_name = next(ROOT.glob("*.mixins.json"))
    mx = json.loads(mx_name.read_text(encoding="utf-8"))
    pkg_parts = mx["package"].split(".")
    pkg_parts = _remap_pkg(pkg_parts)
    mx["package"] = ".".join(pkg_parts)
    mx["client"] = [rename.get(c, c) for c in mx.get("client", [])]
    mx["mixins"] = [rename.get(c, c) for c in mx.get("mixins", [])]
    (pathlib.Path(r"C:\Users\Admin\Downloads\OJBS-CLAUDE") / "sakura.mixins.json").write_text(
        json.dumps(mx, indent=2), encoding="utf-8")

    # update fabric.mod.json mixin filename ref
    fm["mixins"] = ["sakura.mixins.json"]
    (pathlib.Path(r"C:\Users\Admin\Downloads\OJBS-CLAUDE") / "fabric.mod.json").write_text(
        json.dumps(fm, indent=2), encoding="utf-8")


if __name__ == "__main__":
    main()
