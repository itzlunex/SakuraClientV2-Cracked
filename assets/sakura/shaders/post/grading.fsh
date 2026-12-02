#version 330
uniform sampler2D InSampler;
in vec2 texCoord;
layout(std140) uniform GradingConfig {
vec4 Tint;
float Saturation;
float Contrast;
float Brightness;
float Vignette;
};
out vec4 fragColor;
void main() {
vec3 c = texture(InSampler, texCoord).rgb;
c *= Brightness;
c = (c - 0.5) * Contrast + 0.5;
float luma = dot(c, vec3(0.2126, 0.7152, 0.0722));
c = mix(vec3(luma), c, Saturation);
c *= Tint.rgb;
vec2 d = texCoord - 0.5;
c *= clamp(1.0 - dot(d, d) * Vignette * 2.2, 0.0, 1.0);
fragColor = vec4(clamp(c, 0.0, 1.0), 1.0);
}
