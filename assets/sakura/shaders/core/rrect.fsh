#version 330
layout(std140) uniform DynamicTransforms {
mat4 ModelViewMat;
vec4 ColorModulator;
vec3 ModelOffset;
mat4 TextureMat;
};
in vec4 vertexColor;
in vec2 localPos;
flat in vec2 halfSize;
flat in float radius;
flat in float param;
out vec4 fragColor;
float sdRoundBox(vec2 p, vec2 b, float r) {
vec2 q = abs(p) - b + vec2(r);
return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}
void main() {
float r = min(radius, min(halfSize.x, halfSize.y));
float d = sdRoundBox(localPos, halfSize, r);
float aa = max(fwidth(d), 0.0001) * 0.7;
float alpha;
#ifdef SHADOW
float soft = max(param, 0.5);
alpha = 1.0 - smoothstep(-soft, soft, d);
alpha = alpha * alpha;
#elif defined(OUTLINE)
float t = max(param, 0.5);
alpha = (1.0 - smoothstep(-aa, aa, d)) * smoothstep(-aa, aa, d + t);
#else
alpha = 1.0 - smoothstep(-aa, aa, d);
#endif
vec4 color = vec4(vertexColor.rgb, vertexColor.a * alpha);
if (color.a <= 0.0) {
discard;
}
fragColor = color * ColorModulator;
}
