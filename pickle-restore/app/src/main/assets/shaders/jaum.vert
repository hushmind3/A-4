#version 300 es
// 자음이 정점 셰이더: 전면 삼각형 하나(iOS JaumShaders.metal의 jaumVertex). 정점 버퍼 없이 gl_VertexID 0..2로 화면을 덮는다.
// 소유 문서는 docs/sor/android/index.md jaum 패키지 절이다.

void main() {
    vec2 corner = vec2(float((gl_VertexID << 1) & 2), float(gl_VertexID & 2));
    gl_Position = vec4(corner * 2.0 - 1.0, 0.0, 1.0);
}
