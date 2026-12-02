#version 330
uniform sampler2D InSampler;
in vec2 texCoord;
layout(std140) uniform ShaderConfig {
vec4 uA;
vec4 uB;
vec4 uC;
vec4 uD;
vec4 uE;
vec4 uF;
vec4 uG;
vec4 uH;
vec4 uTint;
vec4 uDuoLo;
vec4 uDuoHi;
vec4 uFrame;
};
out vec4 fragColor;
const float PI = 3.14159265;
vec3 bp(vec3 c, float t) { return max(c - vec3(t), 0.0); }
vec3 hueShiftRGB(vec3 col, float a) {
const vec3 k = vec3(0.57735026);
float c = cos(a), s = sin(a);
return col * c + cross(k, col) * s + k * dot(k, col) * (1.0 - c);
}
void main() {
vec2 res = max(uFrame.xy, vec2(1.0));
float time = uH.w;
vec2 uv = texCoord;
vec2 cen = uv - 0.5;
float bar = uD.w;
if (abs(bar) > 0.0001) {
float r2 = dot(cen, cen);
uv = 0.5 + cen * (1.0 + bar * r2);
}
float wA = uG.x;
if (wA > 0.0001) {
float wF = uG.y, wS = uG.z;
uv.x += sin(uv.y * wF + time * wS) * wA * 0.02;
uv.y += cos(uv.x * wF + time * wS * 0.9) * wA * 0.02;
}
float pix = uE.x;
if (pix > 0.001) {
vec2 blocks = mix(res, vec2(20.0), clamp(pix, 0.0, 1.0));
uv = (floor(uv * blocks) + 0.5) / blocks;
}
uv = clamp(uv, 0.0, 1.0);
float ca = uD.z;
vec3 col;
if (ca > 0.0001) {
vec2 off = (texCoord - 0.5) * ca * 0.03;
col.r = texture(InSampler, clamp(uv + off, 0.0, 1.0)).r;
col.g = texture(InSampler, uv).g;
col.b = texture(InSampler, clamp(uv - off, 0.0, 1.0)).b;
} else {
col = texture(InSampler, uv).rgb;
}
float sh = uE.y;
if (sh > 0.0001) {
vec2 tx = 1.0 / res;
vec3 blur = texture(InSampler, uv + vec2(tx.x, 0.0)).rgb
+ texture(InSampler, uv - vec2(tx.x, 0.0)).rgb
+ texture(InSampler, uv + vec2(0.0, tx.y)).rgb
+ texture(InSampler, uv - vec2(0.0, tx.y)).rgb;
blur *= 0.25;
col += (col - blur) * sh;
}
float bloom = uF.y;
if (bloom > 0.0001) {
float thr = uF.z;
vec2 tx = uF.w / res;
vec3 b = vec3(0.0);
b += bp(texture(InSampler, uv + tx * vec2( 1.0,  0.0)).rgb, thr);
b += bp(texture(InSampler, uv + tx * vec2(-1.0,  0.0)).rgb, thr);
b += bp(texture(InSampler, uv + tx * vec2( 0.0,  1.0)).rgb, thr);
b += bp(texture(InSampler, uv + tx * vec2( 0.0, -1.0)).rgb, thr);
b += bp(texture(InSampler, uv + tx * vec2( 1.0,  1.0)).rgb, thr);
b += bp(texture(InSampler, uv + tx * vec2(-1.0,  1.0)).rgb, thr);
b += bp(texture(InSampler, uv + tx * vec2( 1.0, -1.0)).rgb, thr);
b += bp(texture(InSampler, uv + tx * vec2(-1.0, -1.0)).rgb, thr);
vec2 tx2 = tx * 2.2;
b += bp(texture(InSampler, uv + tx2 * vec2( 1.0,  0.0)).rgb, thr);
b += bp(texture(InSampler, uv + tx2 * vec2(-1.0,  0.0)).rgb, thr);
b += bp(texture(InSampler, uv + tx2 * vec2( 0.0,  1.0)).rgb, thr);
b += bp(texture(InSampler, uv + tx2 * vec2( 0.0, -1.0)).rgb, thr);
col += (b / 12.0) * bloom * 2.0;
}
float exposure = uA.x, brightness = uA.y, contrast = uA.z, pivot = uA.w;
float gamma = uB.x, saturation = uB.y, vibrance = uB.z, temperature = uB.w;
col *= exposure;
col *= brightness;
col = (col - pivot) * contrast + pivot;
col = max(col, 0.0);
col = pow(col, vec3(1.0 / max(gamma, 0.01)));
float tgm = uC.x;
col.r += temperature * 0.10;
col.b -= temperature * 0.10;
col.g += tgm * 0.10;
col.r -= tgm * 0.05;
col.b -= tgm * 0.05;
col = max(col, 0.0);
float luma = dot(col, vec3(0.2126, 0.7152, 0.0722));
col = mix(vec3(luma), col, saturation);
if (abs(vibrance) > 0.0001) {
float mx = max(col.r, max(col.g, col.b));
float mn = min(col.r, min(col.g, col.b));
float sat = clamp(mx - mn, 0.0, 1.0);
col = mix(vec3(luma), col, 1.0 + vibrance * (1.0 - sat));
}
float hue = uC.y;
if (abs(hue) > 0.0001) col = hueShiftRGB(col, hue);
float tintS = uC.z;
if (tintS > 0.0001) col = mix(col, col * (uTint.rgb * 1.6), tintS);
if (uTint.w > 0.5) {
float l = clamp(dot(col, vec3(0.299, 0.587, 0.114)), 0.0, 1.0);
vec3 duo = mix(uDuoLo.rgb, uDuoHi.rgb, l);
col = mix(col, duo, clamp(uH.z, 0.0, 1.0));
}
float post = uG.w;
if (post > 0.001) {
float levels = max(2.0, mix(32.0, 2.0, clamp(post, 0.0, 1.0)));
col = floor(col * levels + 0.5) / levels;
}
float scan = uE.w;
if (scan > 0.0001) {
float lines = max(uF.x, 1.0);
float s = 0.5 + 0.5 * sin(texCoord.y * lines * PI - time * 6.0);
col *= mix(1.0, s, clamp(scan, 0.0, 1.0));
}
float grain = uE.z;
if (grain > 0.0001) {
float n = fract(sin(dot(texCoord * res + time * 11.0, vec2(12.9898, 78.233))) * 43758.5453);
col += (n - 0.5) * grain * 0.28;
}
float vig = uC.w;
if (vig > 0.0001) {
vec2 vc = texCoord - 0.5;
vc.x *= mix(1.0, res.x / res.y, clamp(uD.x, 0.0, 1.0));
float d = length(vc);
float soft = max(uD.y, 0.05);
float v = smoothstep(0.75, 0.75 - soft * 0.6, d);
col *= mix(1.0, v, clamp(vig, 0.0, 1.0));
}
float inv = uH.x;
if (inv > 0.0001) col = mix(col, 1.0 - clamp(col, 0.0, 1.0), clamp(inv, 0.0, 1.0));
vec3 orig = texture(InSampler, texCoord).rgb;
col = clamp(col, 0.0, 1.0);
fragColor = vec4(mix(orig, col, clamp(uH.y, 0.0, 1.0)), 1.0);
}
