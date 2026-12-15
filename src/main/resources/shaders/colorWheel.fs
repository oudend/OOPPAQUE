#version 330

#define PI 3.1415926535897932384626433832795

vec3 hsv2rgb(vec3 c) {
    vec3 rgb = clamp(abs(mod(c.x * 6.0 + vec3(0.0, 4.0, 2.0), 6.0) - 3.0) - 1.0, 0.0, 1.0);
    return c.z * mix(vec3(1.0), rgb, c.y);
}

in vec2 fragTexCoord;
in vec4 fragColor;

uniform float minSize;
uniform float maxSize;

out vec4 finalColor;

void main()
{
    vec2 center = vec2(0.5, 0.5);
    vec2 dir = (fragTexCoord - center);

    float dist = distance(center, fragTexCoord);
    if (dist < minSize || dist > maxSize) discard;

    vec3 col = hsv2rgb(vec3((atan(dir.y, dir.x)) / PI * 0.5f, 1, 1));

    // Output to screen
    finalColor = vec4(col, 1.0);// * (minDist < dist && dist < maxDist ? 1.0 : 0.0);
}