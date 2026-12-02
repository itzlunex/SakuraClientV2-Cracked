#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
layout(std140) uniform Projection {
    mat4 ProjMat;
};

// Position.xy = pozycja na ekranie, Position.z = spakowane parametry (promien + 4096 * round(param * 2))
// UV0 = pozycja wzgledem srodka prostokata, UV2 = polowa rozmiaru * 4
in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV2;

out vec4 vertexColor;
out vec2 localPos;
flat out vec2 halfSize;
flat out float radius;
flat out float param;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position.xy, 0.0, 1.0);
    vertexColor = Color;
    localPos = UV0;
    halfSize = vec2(UV2) / 4.0;
    float packedParam = floor(Position.z / 4096.0);
    param = packedParam / 2.0;
    radius = Position.z - packedParam * 4096.0;
}
