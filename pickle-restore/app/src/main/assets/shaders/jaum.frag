#version 300 es
// 자음이 조각 셰이더: iOS JaumShaders.metal의 조각 셰이더 jaumFragment와 그 보조 함수의 GLSL ES 3.00 이식이다. 부풂 필드는
// CPU(JaumFieldSolver)가 푼 RGBA16F 텍스처로 들어온다. 픽셀마다 화면 글리프 점을 몸 변형의 역사상으로 되돌려 부풂 필드(노멀)를
// 얻고, 재질의 matcap(노멀 원판 텍스처: R = 확산 조도, G = 흰 스페큘러, B = 가장자리 흰 후광)으로 몸 색을 입힌 평면 색(plain)을
// 변형된 노멀과 정지 노멀에서 각각 만든 뒤, 글리프 × 재질 셀 맵(그 재질 시트의 그 글리프 칸의 화소를 그대로 담은 텍스처: RGB =
// 시트 색 s, A = 덮임 α)과 반해상도 재조명 맵(시트 칸을 정지 평면 색에 대해 분해한 R = 회색 배율 m, G = 더하는 흰빛 w(0 이상).
// 두 맵은 sRGB 텍스처라 표본 값이 선형이고 보간·밉 평균이 선형 공간이다)으로 몸 색 = s + (변형 평면 색 − 정지 평면 색) × m을
// 만들고 덮임 α로 실루엣을 자른다. 고른 몸 색의 자음이는 시트 색·정지 평면 색에 배율 k, 변형 평면 색에 배율 s(cellCode)를 곱하고
// OKLab 오프셋(cellOffset)을 더해 몸 평균색을 대표 글리프 칸에 맞춘다. 발광의 안쪽 발광·맥동, 금속의 들뜸 섬광, 얼음·보석·도넛의
// 흰빛 반짝임만 절차 항이다. 그 위에 눈·눈꺼풀·눈썹·입·볼 홍조·화남 표시를 합성하고 후광·바닥 접촉 그림자 위에 올린다. 발광의
// 실루엣 밖 후광은 후광 맵(시트의 그 칸에서 뜬 알파 텍스처, 몸 좌표에 고정)에 몸 색을 입힌 것이고, 프로필 사진 구도에서는 드로어블에
// 내접하는 원 안에서만 그려지며 원 가장자리에서 kJaumHaloFade 띠로 0이 된다. 활동 층: 몸 변형의 역사상 맨 앞에 활동 변형(정지 몸
// 경계 상자 중심 기준의 2×2와 이동, 한쪽 수축·폭 차의 쌍선형 항)의 역이 서고, 변형 평면 색에 소품 광원(몸 평면 앞의 점광원: 램버트 ×
// 거리 감쇠)이 더해지며, 몸 위에 소품 층(윤곽 다각형의 부호 거리로 만든 덮임 × 색 텍스처)이 화남 표시 아래에 얹힌다. 출력은
// premultiplied 색이고 sRGB 부호화를 이 셰이더가 한다(표면과 FBO는 RGBA8 선형 포맷: docs/ssot/client/jaum-render.md 플랫폼 차이 표):
// 바닥 그림자·후광·몸·소품·화남 표시 전부를 sRGB 부호화 공간에서 덮임을 곱한 premultiplied 값으로 쌓아 그대로 저장하므로 저장값 =
// 덮임 × 부호화한 색이다(Metal의 sRGB 렌더 타깃이
// 저장하는 값과 같다. 부호화 공간에서 합성하는 레이어 합성기와 PNG 소비자에서 반가림 화소가 그 색보다 밝아지지 않는다). uniform
// block의 열 배치는 JaumShaderInputs.kt의 JaumUniforms와 같아야 한다. 소유 문서는 docs/sor/android/index.md jaum 패키지 절이다.
precision highp float;
precision highp int;
precision highp sampler2D;

// 불 벡터 식(bvec 생성, all·any·not, equal·lessThan 류 비교 함수, 불 선택 mix)은 쓰지 않고 스칼라 비교로 쓴다: PowerVR GLSL
// 컴파일러(Pixel 10의 DXT, build 24.3)가 jaumGlyph의 bvec3 교차 판정을 잘못 컴파일해 SDF 부호가 뒤집히지 않는다.

layout(std140) uniform JaumUniforms {
    vec4 frame;      // 드로어블 폭·높이(px), px당 글리프 단위, 시각(초: 반짝임·맥동의 위상)
    vec4 camera;     // 화면 중심의 글리프 점, 윤곽 꼭짓점 수, 재질 번호
    vec4 color;      // 몸 반사율(선형), 몸 불투명도
    vec4 field;      // 부풂 필드 왼쪽 x, 위쪽 y, 한 변 길이, 텍셀 길이
    vec4 relief;     // 부풂 배율, 단면 지수 γ, 0, 바닥 가림 세기
    vec4 tone;       // 스페큘러 배율, 후광 배율, 후광 흰 섞음, 확산 배율
    vec4 shade;      // 높이장 가림 세기, 가림 표본 반경(글리프 단위), 구도의 몸 회전 yaw(시청자 기준 왼쪽으로)·pitch(위로)(라디안. 0 = 정면)
    vec4 detail0;    // 재질 디테일 1(재질별 뜻은 조각 셰이더 분기 주석)
    vec4 detail1;    // 재질 디테일 2
    vec4 detail2;    // 재질 디테일 3
    vec4 eye;        // 눈알 색(선형: 그 글리프 × 재질 칸에서 잰 값), 0
    vec4 cell;       // 셀 맵 영역(글리프 단위): 왼쪽 x, 위쪽 y, 폭, 높이. 폭 0 = 셀 맵 없음(윤곽 덮임)
    vec4 cellCode;   // 재조명 맵 부호화와 재착색 배율: m 최댓값, w 최댓값, 변형 평면 색 배율 s, 시트 색·정지 평면 색 배율 k
    vec4 cellOffset; // 재착색의 OKLab 오프셋(ΔL, Δa, Δb: 전부 0이면 더하지 않는다), 후광 맵 부호화 최댓값 h_max
    vec4 nativeColor; // 정지 평면 색의 몸 반사율(선형: 그 글리프 자신의 시트 반사율), 0
    vec4 deform0;    // 이동, 배율
    vec4 deform1;    // 기준점, 기울어짐, 끌림 반경
    vec4 pull;       // 잡은 점, 끌린 변위
    vec4 jiggle;     // 잔물결 진폭, 위상, 후광 창 반지름(px: 드로어블에 내접하는 원. 0 = 창 없음), 그림자 불투명도
    vec4 eyeLeft;    // 왼눈 초타원: 중심 x, y, 반축 a, b(글리프 단위: 그 글리프 × 재질 칸에서 잰 값)
    vec4 eyeRight;   // 오른눈 초타원: 같은 뜻
    vec4 eyeShape;   // 왼눈 기울기, 오른눈 기울기(라디안, 양수 = 윗머리가 왼쪽: 그 칸에서 잰 값), 초타원 지수(대장의 공통 값), 동공 배율
    vec4 highlightLeft;  // 왼눈 반사점(그 칸에서 잰 값): 눈 좌표의 중심 x / a, y / b, 폭 / 눈 폭, 높이 / 눈 폭
    vec4 highlightRight; // 오른눈 반사점: 같은 뜻
    vec4 gaze;       // 시선 변위(글리프 단위), 0, 0
    vec4 lids;       // 윗꺼풀, 아랫꺼풀, 기울기, 0
    vec4 brows;      // 불투명도, 각, 들림, 0
    vec4 mouth;      // 불투명도, 벌림, 곡률, 반폭
    vec4 face;       // 볼 홍조, 화남 표시, 뜬 높이, 들뜸(잔물결 에너지)
    vec4 bounds;     // 정지 몸 경계 상자
    vec4 halo;       // 후광 맵 영역(글리프 단위): 왼쪽 x, 위쪽 y, 폭, 높이. 폭 0 = 후광 맵 없음
    vec4 activity0;  // 활동 변형의 2×2(열 우선 a, b, c, d: 정지 몸 경계 상자 중심 기준). 단위행렬 = 변형 없음
    vec4 activity1;  // 활동 변형의 이동 x, y, 감은 눈 선의 곡률 더함, 감기는 눈의 닫히는 높이(눈 반높이 단위)
    vec4 activity2;  // 활동 변형의 쌍선형 항(경계 상자 모서리에서의 변위 x, y), 0, 0
    vec4 light0;     // 소품 광원: 화면 글리프 점 x, y, 몸 평면 앞 깊이, 감쇠 반경(0 = 광원 없음)
    vec4 light1;     // 소품 광원: 색 × 세기(선형), 흰빛 비율
    vec4 prop0A;     // 소품 0: 화면 글리프 점 -> 텍스처 px의 x 행(계수 x, y, 이동), 불투명도(0 = 소품 없음)
    vec4 prop0B;     // 소품 0: 같은 사상의 y 행(계수 x, y, 이동), 텍스처 px당 글리프 단위
    vec4 prop0C;     // 소품 0: 텍스처 폭, 높이(px), 윤곽 꼭짓점 오프셋, 꼭짓점 수
    vec4 prop1A;     // 소품 1: 같은 뜻
    vec4 prop1B;
    vec4 prop1C;
    vec2 outline[128]; // 실루엣 윤곽 다각형의 꼭짓점 열(길이 = maxOutlineVertices, 유효 수 = camera.z)
    vec2 propOutline[192]; // 소품 층의 윤곽 꼭짓점 열(길이 = maxProps × 소품 maxOutlineVertices, 소품 자리마다의 오프셋·수 = propNC.zw)
} u;

uniform sampler2D fieldTexture;   // 부풂 필드(RGBA16F: u, ∂u/∂x, ∂u/∂y)
uniform sampler2D matcapTexture;  // 재질 matcap(선형 RGBA8, 밉맵 없음)
uniform sampler2D cellTexture;    // 셀 맵(SRGB8_ALPHA8, 밉맵)
uniform sampler2D relightTexture; // 재조명 맵(SRGB8_ALPHA8, 밉맵)
uniform sampler2D haloTexture;    // 후광 맵(선형 RGBA8: R = h / h_max, 밉맵 없음. 없는 외형은 1×1이고 halo.z = 0)
uniform sampler2D propTexture0;   // 소품 0의 색 텍스처(SRGB8_ALPHA8, 밉맵. 없는 자리는 1×1이고 prop0A.w = 0)
uniform sampler2D propTexture1;   // 소품 1의 색 텍스처(같은 형식)

out vec4 fragColor;

// 잡음

float jaumHash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

// Metal smoothstep과 같은 식: GLSL ES의 smoothstep은 edge0 >= edge1에서 정의되지 않으므로(바닥 발자국·혀의 뒤집힌 경계) 식을
// 직접 쓴다.
float jaumSmoothstep(float edge0, float edge1, float x) {
    float t = clamp((x - edge0) / (edge1 - edge0), 0.0, 1.0);
    return t * t * (3.0 - 2.0 * t);
}

// 글리프 SDF

float jaumCapsule(vec2 p, vec2 a, vec2 b, float r) {
    vec2 pa = p - a;
    vec2 ba = b - a;
    float h = clamp(dot(pa, ba) / max(dot(ba, ba), 1e-8), 0.0, 1.0);
    return length(pa - ba * h) - r;
}

// 실루엣 윤곽 다각형(꼭짓점 열, 닫힘)의 부호 있는 거리: 변까지의 최소 거리에 교차 수 홀짝으로 부호를 준다.
float jaumGlyph(vec2 p) {
    int count = int(u.camera.z);
    float d = dot(p - u.outline[0], p - u.outline[0]);
    float s = 1.0;
    for (int i = 0, j = count - 1; i < count; j = i, i++) {
        vec2 oi = u.outline[i];
        vec2 oj = u.outline[j];
        vec2 e = oj - oi;
        vec2 w = p - oi;
        vec2 b = w - e * clamp(dot(w, e) / max(dot(e, e), 1e-12), 0.0, 1.0);
        d = min(d, dot(b, b));
        bool c1 = p.y >= oi.y;
        bool c2 = p.y < oj.y;
        bool c3 = e.x * w.y > e.y * w.x;
        if ((c1 && c2 && c3) || (!c1 && !c2 && !c3)) {
            s = -s;
        }
    }
    return s * sqrt(d);
}

// 소품 윤곽 다각형(propOutline의 offset에서 count개)의 부호 있는 거리: jaumGlyph와 같은 식이다(Metal은 jaumGlyph 하나가 두 버퍼를
// 받는다. GLSL ES에는 배열 포인터가 없어 함수가 둘이다).
float jaumPropGlyph(vec2 p, int offset, int count) {
    float d = dot(p - u.propOutline[offset], p - u.propOutline[offset]);
    float s = 1.0;
    for (int i = 0, j = count - 1; i < count; j = i, i++) {
        vec2 oi = u.propOutline[offset + i];
        vec2 oj = u.propOutline[offset + j];
        vec2 e = oj - oi;
        vec2 w = p - oi;
        vec2 b = w - e * clamp(dot(w, e) / max(dot(e, e), 1e-12), 0.0, 1.0);
        d = min(d, dot(b, b));
        bool c1 = p.y >= oi.y;
        bool c2 = p.y < oj.y;
        bool c3 = e.x * w.y > e.y * w.x;
        if ((c1 && c2 && c3) || (!c1 && !c2 && !c3)) {
            s = -s;
        }
    }
    return s * sqrt(d);
}

// 몸 변형

// 활동 변형의 역: q = c + o + L(p − c) + κ · a · b(c = 정지 몸 경계 상자 중심, a·b = 경계 상자 반폭·반높이로 정규화한 p)를 p에 대해
// 푼다. 쌍선형 항이 있으면 고정점 반복 여섯 번이다.
vec2 jaumActivityPoint(vec2 q) {
    vec2 c = 0.5 * (u.bounds.xy + u.bounds.zw);
    vec4 m = u.activity0;
    float det = m.x * m.w - m.z * m.y;
    vec2 v = q - c - u.activity1.xy;
    vec2 p = c + vec2(m.w * v.x - m.z * v.y, -m.y * v.x + m.x * v.y) / det;
    vec2 kappa = u.activity2.xy;
    if (kappa.x != 0.0 || kappa.y != 0.0) {
        vec2 halfExtent = 0.5 * (u.bounds.zw - u.bounds.xy);
        for (int i = 0; i < 6; i++) {
            vec2 ab = (p - c) / halfExtent;
            vec2 w = v - kappa * ab.x * ab.y;
            p = c + vec2(m.w * w.x - m.z * w.y, -m.y * w.x + m.x * w.y) / det;
        }
    }
    return p;
}

// 화면의 글리프 점 q를 몸 좌표 p로 되돌린다: 활동 변형 -> 이동 -> 배율 -> 기울어짐 -> 드래그 끌림 -> 잔물결의 역순.
vec2 jaumBodyPoint(vec2 q) {
    vec2 anchor = u.deform1.xy;
    vec2 p = jaumActivityPoint(q) - u.deform0.xy;
    p = anchor + (p - anchor) / u.deform0.zw;
    p.x -= u.deform1.z * (p.y - anchor.y);
    vec2 disp = u.pull.zw;
    if (dot(disp, disp) > 1e-8) {
        vec2 grab = u.pull.xy;
        float inv = 1.0 / max(u.deform1.w * u.deform1.w, 1e-4);
        vec2 g0 = p - grab - disp;
        vec2 x = p - disp * exp(-dot(g0, g0) * inv);
        for (int i = 0; i < 2; i++) {
            vec2 g = x - grab;
            x = p - disp * exp(-dot(g, g) * inv);
        }
        p = x;
    }
    float amp = u.jiggle.x;
    if (amp > 1e-5) {
        float ph = u.jiggle.y;
        float rise = clamp((p.y - u.bounds.y) / max(u.bounds.w - u.bounds.y, 1e-3), 0.0, 1.0);
        p.x -= amp * sin(ph + p.y * 9.0) * rise;
        p.y -= amp * 0.6 * sin(ph * 1.31 + p.x * 7.0) * rise;
    }
    return p;
}

// 색 공간

// Metal select(a, b, c)의 대응은 성분마다의 조건 선택이다. pow의 밑은 0 이상으로 자른다(GLSL ES의 pow는 음수 밑에서 정의되지
// 않고, 그 성분은 선택되지 않는다).
vec3 jaumEncodeSrgb(vec3 c) {
    vec3 high = 1.055 * pow(max(c, vec3(0.0)), vec3(1.0 / 2.4)) - 0.055;
    vec3 low = c * 12.92;
    return vec3(c.r <= 0.0031308 ? low.r : high.r, c.g <= 0.0031308 ? low.g : high.g, c.b <= 0.0031308 ? low.b : high.b);
}

vec3 jaumDecodeSrgb(vec3 c) {
    vec3 high = pow(max((c + 0.055) / 1.055, vec3(0.0)), vec3(2.4));
    vec3 low = c / 12.92;
    return vec3(c.r <= 0.04045 ? low.r : high.r, c.g <= 0.04045 ? low.g : high.g, c.b <= 0.04045 ? low.b : high.b);
}

float jaumCbrt(float x) {
    return sign(x) * pow(abs(x), 1.0 / 3.0);
}

vec3 jaumLinearToOklab(vec3 c) {
    float l = 0.4122214708 * c.r + 0.5363325363 * c.g + 0.0514459929 * c.b;
    float m = 0.2119034982 * c.r + 0.6806995451 * c.g + 0.1073969566 * c.b;
    float s = 0.0883024619 * c.r + 0.2817188376 * c.g + 0.6299787005 * c.b;
    float l_ = jaumCbrt(l);
    float m_ = jaumCbrt(m);
    float s_ = jaumCbrt(s);
    return vec3(0.2104542553 * l_ + 0.7936177850 * m_ - 0.0040720468 * s_,
                1.9779984951 * l_ - 2.4285922050 * m_ + 0.4505937099 * s_,
                0.0259040371 * l_ + 0.7827717662 * m_ - 0.8086757660 * s_);
}

vec3 jaumOklabToLinear(vec3 lab) {
    float l_ = lab.x + 0.3963377774 * lab.y + 0.2158037573 * lab.z;
    float m_ = lab.x - 0.1055613458 * lab.y - 0.0638541728 * lab.z;
    float s_ = lab.x - 0.0894841775 * lab.y - 1.2914855480 * lab.z;
    float l = l_ * l_ * l_;
    float m = m_ * m_ * m_;
    float s = s_ * s_ * s_;
    return vec3(4.0767416621 * l - 3.3077115913 * m + 0.2309699292 * s,
                -1.2684380046 * l + 2.6097574011 * m - 0.3413193965 * s,
                -0.0041960863 * l - 0.7034186147 * m + 1.7076147010 * s);
}

// 얼굴

// 눈 모양: 초타원 |x / r.x|^n + |y / r.y|^n = 1(지수 n은 대장의 공통 값). 반환 x = 경계까지의 부호 있는 근사 거리
// (k − 1) / |∇k|(바깥 양수), y = 초타원 반지름 k(경계에서 1).
vec2 jaumSuperellipse(vec2 p, vec2 r, float n) {
    vec2 q = max(abs(p) / r, vec2(1e-6));
    vec2 f = pow(q, vec2(n));
    float k = pow(f.x + f.y, 1.0 / n);
    vec2 g = pow(k, 1.0 - n) * f / q / r;
    return vec2((k - 1.0) / max(length(g), 1e-6), k);
}

float jaumCoverage(float d) {
    float w = max(fwidth(d), 1e-5);
    return clamp(0.5 - d / w, 0.0, 1.0);
}

vec2 jaumRotate(vec2 p, float a) {
    float c = cos(a);
    float s = sin(a);
    return vec2(c * p.x + s * p.y, -s * p.x + c * p.y);
}

// 눈꺼풀이 잘라 낸 눈 모양의 거리(음수 = 보이는 눈알)와 윗꺼풀 선의 높이. dEye = 초타원 거리, side = -1 왼눈, 1 오른눈.
// 닫히는 높이(activity1.w)는 윗꺼풀이 덮은 만큼 두 눈꺼풀 선을 함께 올려 다 감긴 눈이 눈 아래끝이 아니라 그 높이에서 닫히게 하고,
// 곡률 더함(activity1.z)은 감은 눈 선의 양 끝을 더 내린다. 휨이 음수(양 끝이 올라간 선)이면 아랫꺼풀 선도 같은 휨으로 올라가 두
// 꺼풀이 그 선에서 만난다.
vec2 jaumEyeShape(vec2 local, vec2 r, float dEye, float side) {
    float lidTop = u.lids.x;
    float lidBottom = u.lids.y;
    float slope = tan(u.lids.z) * side * -1.0;
    float xn = clamp(local.x / r.x, -1.0, 1.0);
    float closeLift = u.activity1.w * r.y * lidTop;
    float bend = (0.12 + u.activity1.z) * r.y * xn * xn * lidTop;
    float topLine = r.y * (1.0 - 2.0 * lidTop) + closeLift + slope * local.x - bend;
    float bottomLine = -r.y + 2.0 * r.y * lidBottom * (1.0 - 0.45 * xn * xn) + closeLift - min(bend, 0.0);
    float dLids = max(local.y - topLine, bottomLine - local.y);
    return vec2(max(dEye, dLids), topLine);
}

// 눈 하나: 눈알 색의 구슬(그 글리프 × 재질 칸에서 잰 고른 어두운 색 eye.rgb, 가장자리의 얕은 어둠. 시트 눈처럼 눈알 안에
// 광택(초승달 반사)은 없다) + 흰 반사점(그 칸에서 잰 타원: 눈 좌표의 중심 (highlight.x · a, highlight.y · b), 반축 = a ×
// (highlight.z, highlight.w)). eye = 초타원의 중심과 반축, tilt = 그 눈의 기울기(양수 = 윗머리가 왼쪽)이고 눈 좌표 local은 그
// 기울기를 되돌린 좌표라 생성기의 측정 좌표와 같다. 시트 눈의 가장자리는 sRGB 부호화 공간의 혼합이라 반사점은 부호화 공간에서
// 섞는다. side = -1 왼눈, 1 오른눈. 반환 rgb = 부호화한 색, a = 덮임.
vec4 jaumEye(vec2 p, vec4 eye, float tilt, vec4 highlight, float side) {
    vec2 r = eye.zw * u.eyeShape.w;
    vec2 gazeShift = u.gaze.xy;
    vec2 local = jaumRotate(p - (eye.xy + gazeShift), tilt);
    vec2 se = jaumSuperellipse(local, r, u.eyeShape.z);
    vec2 shape = jaumEyeShape(local, r, se.x, side);
    float d = shape.x;
    float topLine = shape.y;
    float lidTop = u.lids.x;
    float cover = jaumCoverage(d);
    // 구슬 음영(초타원 반지름 rr = 경계에서 1): 가장자리의 얕은 어둠뿐이다
    float rr = se.y;
    vec3 col = u.eye.rgb;
    float rim = jaumSmoothstep(0.84, 1.0, rr);
    col *= 1.0 - 0.3 * rim;
    // 반사점: 중심 = (highlight.x · a, highlight.y · b), 반축 = a × (highlight.z, highlight.w)
    vec2 hc = r * highlight.xy - gazeShift * 0.3;
    vec2 hs = r.x * highlight.zw;
    float dh = (length((local - hc) / hs) - 1.0) * min(hs.x, hs.y);
    vec3 encoded = mix(jaumEncodeSrgb(col), vec3(1.0), jaumCoverage(dh));
    // 거의 감긴 눈의 속눈썹 선
    float closed = jaumSmoothstep(0.72, 0.98, lidTop);
    float dLash = max(abs(local.y - topLine) - r.y * 0.11, (abs(local.x) - r.x * 0.92));
    float lash = jaumCoverage(dLash) * closed;
    float a = max(cover, lash);
    encoded = cover >= lash ? encoded : jaumEncodeSrgb(u.eye.rgb);
    return vec4(encoded, a);
}

// 몸 색 위에 눈을 sRGB 부호화 공간에서 덮는다(눈 가장자리의 반가림이 시트처럼 부호화 값의 혼합이 된다).
vec3 jaumOverEye(vec3 lit, vec4 eye) {
    if (eye.a <= 0.0) {
        return lit;
    }
    return jaumDecodeSrgb(mix(jaumEncodeSrgb(clamp(lit, 0.0, 1.0)), eye.rgb, eye.a));
}

vec4 jaumBrow(vec2 p, vec4 eye, float side) {
    vec2 r = eye.zw * u.eyeShape.w;
    vec2 c = eye.xy + vec2(0.0, r.y + 0.045 + u.brows.z);
    float ang = u.brows.y * side;
    vec2 dir = vec2(cos(ang), sin(ang));
    float halfLength = r.x * 0.62;
    float d = jaumCapsule(p, c - dir * halfLength, c + dir * halfLength, 0.017);
    return vec4(u.eye.rgb, jaumCoverage(d) * u.brows.x);
}

vec4 jaumMouth(vec2 p) {
    vec2 mid = 0.5 * (u.eyeLeft.xy + u.eyeRight.xy);
    float ry = 0.5 * (u.eyeLeft.w + u.eyeRight.w) * u.eyeShape.w;
    vec2 m = mid + vec2(0.0, -ry - 0.07);
    float w = u.mouth.w;
    float open = u.mouth.y;
    float curve = u.mouth.z;
    float xn = (p.x - m.x) / w;
    float s = sqrt(clamp(1.0 - xn * xn, 0.0, 1.0));
    float arc = curve * 0.035 * (xn * xn - 0.5);
    float center = m.y + arc - open * 0.02 * s;
    float thick = max(0.011, open * 0.048 * s);
    float d = max(abs(p.y - center) - thick, (abs(xn) - 1.0) * w);
    float cover = jaumCoverage(d) * u.mouth.x;
    vec3 col = vec3(0.03, 0.004, 0.008);
    float tongue = jaumSmoothstep(0.25, 0.6, open) * jaumSmoothstep(center - thick * 0.15, center - thick * 0.9, p.y);
    col = mix(col, vec3(0.85, 0.12, 0.17), tongue * 0.9);
    return vec4(col, cover);
}

float jaumAngerMark(vec2 p) {
    float midY = 0.5 * (u.eyeLeft.y + u.eyeRight.y);
    float ry = 0.5 * (u.eyeLeft.w + u.eyeRight.w) * u.eyeShape.w;
    vec2 a = vec2(u.eyeRight.x + 0.12, midY + ry + 0.11);
    float s = 0.085;
    vec2 uv = (p - a) / s;
    float d = 1e3;
    for (int i = 0; i < 4; i++) {
        vec2 sgn = vec2((i & 1) != 0 ? 1.0 : -1.0, (i & 2) != 0 ? 1.0 : -1.0);
        vec2 c = sgn * 0.95;
        vec2 v = uv - c;
        float arc = abs(length(v) - 0.66) - 0.15;
        vec2 toward = normalize(-c);
        float facing = dot(normalize(v), toward);
        arc = max(arc, (0.72 - facing) * 0.8);
        d = min(d, arc);
    }
    return d * s;
}

// 화남 표시(💢)를 몸 위·밖 가리지 않고 맨 위에 얹는다(흰 테두리 + 빨간 획). color는 sRGB 부호화 공간의 premultiplied 색이고 반환도
// 같다.
vec4 jaumOverlayAnger(vec4 color, vec2 p) {
    float anger = u.face.y;
    if (anger <= 0.001) {
        return color;
    }
    float dm = jaumAngerMark(p);
    float rimA = jaumCoverage(dm - 0.012) * anger;
    float markA = jaumCoverage(dm) * anger;
    color = vec4(vec3(1.0) * rimA, rimA) + color * (1.0 - rimA);
    vec3 mark = jaumEncodeSrgb(vec3(0.73, 0.006, 0.01));
    return vec4(mark * markA, markA) + color * (1.0 - markA);
}

// 소품 층 하나(rgb = sRGB 부호화한 색, a = 덮임): 화면 글리프 점 q를 소품의 텍스처 px로 옮겨, 윤곽 다각형의 부호 거리로 덮임을
// 만들고(가장자리의 폭은 화소 하나라 어떤 배율·각도에서도 계단이 없다) 색 텍스처를 그 사상의 미분으로 고른 밉에서 읽는다(textureGrad).
// xa·xb·xc는 유니폼 propNA·propNB·propNC다.
vec4 jaumProp(vec2 q, float upx, vec4 xa, vec4 xb, vec4 xc, sampler2D colorMap) {
    if (xa.w <= 0.0) {
        return vec4(0.0);
    }
    vec2 t = vec2(dot(xa.xy, q) + xa.z, dot(xb.xy, q) + xb.z);
    float pixel = upx / xb.w;
    if (t.x < -pixel || t.y < -pixel || t.x > xc.x + pixel || t.y > xc.y + pixel) {
        return vec4(0.0);
    }
    float cover = clamp(0.5 - jaumPropGlyph(t, int(xc.z), int(xc.w)) / pixel, 0.0, 1.0) * xa.w;
    if (cover <= 0.0) {
        return vec4(0.0);
    }
    vec2 duvdx = vec2(xa.x, xb.x) * upx / xc.xy;
    vec2 duvdy = vec2(xa.y, xb.y) * upx / xc.xy;
    vec3 color = textureGrad(colorMap, t / xc.xy, duvdx, duvdy).rgb;
    return vec4(jaumEncodeSrgb(color), cover);
}

// 셰이더 출력: sRGB 부호화 공간의 premultiplied 색에 소품 층(뒤에 든 소품이 위)과 화남 표시를 얹어 그대로 저장한다. Metal의 조각
// 셰이더는 이 값을 선형으로 되돌려 내고 sRGB 렌더 타깃이 다시 부호화하므로 저장값이 같다(표면·FBO가 선형 RGBA8라 부호화를 셰이더가
// 한다).
vec4 jaumOutput(vec4 encoded, vec2 p, vec2 q) {
    vec4 prop = jaumProp(q, u.frame.z, u.prop0A, u.prop0B, u.prop0C, propTexture0);
    encoded = vec4(prop.rgb * prop.a, prop.a) + encoded * (1.0 - prop.a);
    prop = jaumProp(q, u.frame.z, u.prop1A, u.prop1B, u.prop1C, propTexture1);
    encoded = vec4(prop.rgb * prop.a, prop.a) + encoded * (1.0 - prop.a);
    encoded = jaumOverlayAnger(encoded, p);
    return vec4(clamp(encoded.rgb, 0.0, 1.0), encoded.a);
}

// 조각

// 재질 번호(JaumMaterial.shaderIndex와 같은 순서).
const int kJaumJelly = 1;
const int kJaumGlow = 3;
const int kJaumIce = 5;
const int kJaumGem = 6;
const int kJaumDonut = 9;
const int kJaumMetal = 10;

// 셀 맵 영역의 여백(글리프 단위): 윤곽 경계 상자 밖 이 거리까지 셀 맵이 덮임을 정한다(생성기 상수 CELL_MARGIN과 같아야 한다).
// 그 밖은 그리지 않는다.
const float kJaumCellMargin = 0.08;

// 후광 창(프로필 사진 구도: 드로어블에 내접하는 원)의 가장자리에서 후광이 0으로 내려가는 띠의 폭(글리프 단위).
const float kJaumHaloFade = 0.1;

// 셀 맵 표본의 밉 수준 치우침: 셀 맵의 텍셀은 시트 화소 하나(텍셀 밀도는 셀 맵 대장의 칸마다 px_per_unit)라 표시 밀도가 그 칸의
// 텍셀 밀도의 1/2 위인 동안 밉 0만 읽는다(λ = log2(텍셀 밀도 / 표시 밀도) − 1 ≤ 0. 삼선형이 섞는 밉 1은 2배 상자 흐림이라 가는
// 디테일을 깎는다). 밉 선택의 미분은 셰이더가 몸 사상의 야코비안으로 직접 넘긴다(textureGrad): 조기 반환한 이웃 픽셀이 섞인
// 쿼드의 암시 미분은 정의되지 않아 가장 작은 밉(맵 평균)을 읽는 띠가 생긴다.
const float kJaumCellLodBias = -1.0;

// 평면 색(plain): matcap 조회(R = 확산 조도(÷1.6 부호화), G = 흰 스페큘러, B = 가장자리 흰 후광) × 반사율 × 바닥 가림 × 높이장
// 가림 + 발광의 두께 가중 안쪽 발광(맥동 pulse) + 스페큘러·후광 띠. 반환 rgb = 평면 색, a = matcap의 스페큘러(금속 들뜸 섬광의
// 입력). 변형된 노멀로 부르면 변형 평면 색, 정지 노멀과 글리프 자신의 반사율로 부르면 정지 평면 색(생성기 bake와 같은 값)이다.
vec4 jaumPlain(vec3 n, vec3 albedo, float pulse, float groundAO, float cavity, float height, int material) {
    vec2 muv = vec2(n.x, -n.y) * 0.496 + 0.5;
    vec4 mc = texture(matcapTexture, muv);
    float diffuse = mc.r * 1.6 * u.tone.w;
    float spec = mc.g * u.tone.x;
    float rimGlow = mc.b * u.tone.y;
    vec3 lit = albedo * diffuse * groundAO * cavity;
    vec3 rimColor = mix(albedo, vec3(1.0), u.tone.z);
    if (material == kJaumGlow) {
        // 발광: detail0 = (안쪽 발광, 0, 0, 맥동 진폭), detail1 = (맥동 주기(초), 발광 흰 섞음, 발광이 다 켜지는 두께(글리프 단위), -).
        // 몸은 두꺼운 가운데가 제 빛으로 가장 밝고 얇은 가장자리로 갈수록 몸 색에 가깝다. 실루엣 밖 후광은 후광 맵(jaumHalo)이다.
        vec3 light = mix(albedo, vec3(1.0), u.detail1.y);
        float bleed = mix(0.15, 1.0, jaumSmoothstep(0.0, max(u.detail1.z, 1e-3), height));
        lit += light * u.detail0.x * pulse * bleed;
    }
    lit += (vec3(1.0) * spec + rimColor * rimGlow) * mix(1.0, cavity, 0.7);
    return vec4(lit, mc.g);
}

// 실루엣 밖 후광(sRGB 부호화 공간의 premultiplied): 후광 맵(시트의 그 칸에서 뜬 알파, 몸 좌표에 고정)의 알파에 몸 색을 입힌 것이고
// 발광의 맥동이 곱해진다. 후광 창(jiggle.z > 0: 드로어블에 내접하는 원)에서는 원 가장자리에서 kJaumHaloFade 띠로 0이 된다. 후광 맵이
// 없는 외형은 0이다. 후광 맵은 밉맵이 없어 texture()가 밉 0만 읽는다(Metal 샘플러 jaumLinear와 같다).
vec4 jaumHalo(vec2 p, vec2 pix, float upx, float time) {
    if (u.halo.z <= 0.0) {
        return vec4(0.0);
    }
    vec2 huv = vec2((p.x - u.halo.x) / u.halo.z, (u.halo.y - p.y) / u.halo.w);
    float pulse = 1.0 + u.detail0.w * sin(time * 6.2831853 / max(u.detail1.x, 0.1));
    float a = texture(haloTexture, huv).r * u.cellOffset.w * pulse;
    if (u.jiggle.z > 0.0) {
        float edge = (u.jiggle.z - length(pix - 0.5 * u.frame.xy)) * upx;
        a *= jaumSmoothstep(0.0, kJaumHaloFade, edge);
    }
    a = clamp(a, 0.0, 1.0);
    return vec4(jaumEncodeSrgb(u.color.rgb) * a, a);
}

// Catmull-Rom 표본(쌍선형 표본 아홉의 가중 합): 텍셀 사이를 읽을 때 쌍선형보다 가는 디테일을 덜 깎는다. 밉 선택은 쌍선형 표본의
// 미분이 한다.
vec4 jaumSampleCatmullRom(sampler2D tex, vec2 uv, vec2 duvdx, vec2 duvdy) {
    vec2 size = vec2(textureSize(tex, 0));
    vec2 samplePos = uv * size;
    vec2 texPos1 = floor(samplePos - 0.5) + 0.5;
    vec2 f = samplePos - texPos1;
    vec2 w0 = f * (-0.5 + f * (1.0 - 0.5 * f));
    vec2 w1 = 1.0 + f * f * (-2.5 + 1.5 * f);
    vec2 w2 = f * (0.5 + f * (2.0 - 1.5 * f));
    vec2 w3 = f * f * (-0.5 + 0.5 * f);
    vec2 w12 = w1 + w2;
    vec2 tex0 = (texPos1 - 1.0) / size;
    vec2 tex3 = (texPos1 + 2.0) / size;
    vec2 tex12 = (texPos1 + w2 / w12) / size;
    vec4 result = textureGrad(tex, vec2(tex0.x, tex0.y), duvdx, duvdy) * w0.x * w0.y;
    result += textureGrad(tex, vec2(tex12.x, tex0.y), duvdx, duvdy) * w12.x * w0.y;
    result += textureGrad(tex, vec2(tex3.x, tex0.y), duvdx, duvdy) * w3.x * w0.y;
    result += textureGrad(tex, vec2(tex0.x, tex12.y), duvdx, duvdy) * w0.x * w12.y;
    result += textureGrad(tex, vec2(tex12.x, tex12.y), duvdx, duvdy) * w12.x * w12.y;
    result += textureGrad(tex, vec2(tex3.x, tex12.y), duvdx, duvdy) * w3.x * w12.y;
    result += textureGrad(tex, vec2(tex0.x, tex3.y), duvdx, duvdy) * w0.x * w3.y;
    result += textureGrad(tex, vec2(tex12.x, tex3.y), duvdx, duvdy) * w12.x * w3.y;
    result += textureGrad(tex, vec2(tex3.x, tex3.y), duvdx, duvdy) * w3.x * w3.y;
    return result;
}

// 몸을 돌린 구도

// 돌린 구도에서 시선을 따라 부풂 표면을 찾는 등간격 표본 수(높이 상한에서 바닥 평면까지. 그 뒤 이분법 8회).
const int kJaumTurnSteps = 48;

// 몸 높이의 상한(부풂 배율 단위): 글리프 경계 상자(반폭 0.6 이하)에 드는 원판의 부풂 필드는 u ≤ 0.09이고 단면 지수 0.42 이상에서
// (2u)^γ ≤ 0.49다.
const float kJaumTurnHeightBound = 0.6;

// 돌린 구도의 카메라 회전 삼각함수: 몸을 시청자 기준 왼쪽으로 yaw, 위로 pitch(shade.zw, 라디안) 돌린 구도는 직교 카메라를 반대로
// 돌린 것과 같다. 반환 = (sin yawC, cos yawC, sin pitchC, cos pitchC), yawC = −yaw, pitchC = −pitch.
vec4 jaumTurnTrig() {
    return vec4(-sin(u.shade.z), cos(u.shade.z), -sin(u.shade.w), cos(u.shade.w));
}

// 카메라 좌표(화면 글리프 점 q, 시선 깊이 t: 큰 쪽이 카메라 쪽)의 점을 몸 좌표로 옮긴다: X = Ry(yawC) · Rx(pitchC) · (q, t).
vec3 jaumTurnPoint(vec2 q, float t, vec4 trig) {
    vec3 a = vec3(q.x, trig.w * q.y + trig.z * t, -trig.z * q.y + trig.w * t);
    return vec3(trig.y * a.x - trig.x * a.z, a.y, trig.x * a.x + trig.y * a.z);
}

// 몸 좌표의 노멀을 카메라 좌표로 옮긴다: Rx(pitchC)ᵀ · Ry(yawC)ᵀ · n.
vec3 jaumTurnNormal(vec3 n, vec4 trig) {
    n = vec3(trig.y * n.x + trig.x * n.z, n.y, -trig.x * n.x + trig.y * n.z);
    return normalize(vec3(n.x, trig.w * n.y - trig.z * n.z, trig.z * n.y + trig.w * n.z));
}

// 화면 글리프 점 x 위의 부풂 높이 h = 부풂 배율 · (2u)^γ(몸 변형을 되돌린 몸 좌표의 부풂 필드. 실루엣 밖은 0).
float jaumTurnHeight(vec2 x) {
    vec2 p = jaumBodyPoint(x);
    vec2 uv = vec2(p.x - u.field.x, u.field.y - p.y) / u.field.z;
    float potential = max(texture(fieldTexture, uv).x, 0.0);
    return u.relief.x * pow(2.0 * potential, u.relief.y);
}

// 돌린 구도에서 픽셀의 시선이 만나는 두 점의 화면 글리프 점. xy = 부풂 표면 z = h(x)와 처음 만나는 점: 높이 상한에서 바닥 평면 z = 0
// 까지 kJaumTurnSteps 단계로 내려가 처음 X.z ≤ h(X.xy)가 되는 구간을 이분법으로 좁힌다(만나지 않으면 바닥 평면 점). zw = 바닥
// 평면과 만나는 점. 실루엣 덮임은 zw로 판정한다: 돌아서 본 몸의 윤곽은 카메라 쪽에서 바닥 윤곽의 사영이고, 먼 쪽 측면이 바닥 윤곽
// 밖으로 비어져 나오는 양은 앱 아이콘 크기에서 1픽셀 미만이라 버린다. 표면을 맞춘 픽셀의 덮임을 표면 점으로 판정하면 가파른
// 측면에서 덮임이 들쭉날쭉해진다.
vec4 jaumTurnedPoints(vec2 q) {
    vec4 trig = jaumTurnTrig();
    // X.z = sin yawC · q.x + cos yawC · (−sin pitchC · q.y + cos pitchC · t)이므로 높이 z의 깊이는
    // t = (z − sin yawC · q.x + cos yawC · sin pitchC · q.y) / (cos yawC · cos pitchC)다
    float depthScale = 1.0 / (trig.y * trig.w);
    float tBase = (trig.y * trig.z * q.y - trig.x * q.x) * depthScale;
    float tTop = tBase + kJaumTurnHeightBound * u.relief.x * depthScale;
    vec2 base = jaumTurnPoint(q, tBase, trig).xy;
    float lo = tTop;
    float hi = tBase;
    bool hit = false;
    for (int k = 1; k <= kJaumTurnSteps; k++) {
        float t = mix(tTop, tBase, float(k) / float(kJaumTurnSteps));
        vec3 x = jaumTurnPoint(q, t, trig);
        if (x.z <= jaumTurnHeight(x.xy)) {
            hi = t;
            hit = true;
            break;
        }
        lo = t;
    }
    if (!hit) {
        return vec4(base, base);
    }
    for (int j = 0; j < 8; j++) {
        float m = 0.5 * (lo + hi);
        vec3 x = jaumTurnPoint(q, m, trig);
        if (x.z <= jaumTurnHeight(x.xy)) {
            hi = m;
        } else {
            lo = m;
        }
    }
    return vec4(jaumTurnPoint(q, hi, trig).xy, base);
}

void main() {
    float upx = u.frame.z;
    float time = u.frame.w;
    // Metal 조각 position(원점 왼쪽 위)의 대응: gl_FragCoord의 y는 아래에서 위로 늘어나므로 뒤집는다.
    vec2 pix = vec2(gl_FragCoord.x, u.frame.y - gl_FragCoord.y);
    vec2 q = vec2((pix.x - 0.5 * u.frame.x) * upx, (0.5 * u.frame.y - pix.y) * upx) + u.camera.xy;
    int material = int(u.camera.w + 0.5);
    vec3 albedo = u.color.rgb;
    float excitement = u.face.w;

    // 바닥 그림자(화면 좌표, 몸 변형의 가로 배율·이동만 따른다): 몸이 바닥에 닿는 발자국(바닥 위 0.05의 몸 단면) 아래의 짙은 핵 +
    // 발자국을 넓게 번진 반그늘.
    float lift = u.face.z;
    float width = 0.5 * (u.bounds.z - u.bounds.x) * u.deform0.z;
    float centerX = 0.5 * (u.bounds.x + u.bounds.z) * u.deform0.z + u.deform0.x;
    float liftFade = 1.0 - 0.65 * clamp(lift * 2.5, 0.0, 1.0);
    float shadowA = 0.0;
    float groundDy = q.y - (u.bounds.y + 0.004);
    if (u.jiggle.w > 0.0 && abs(groundDy) < 0.2 && abs(q.x - centerX) < width * 1.6) {
        float bodyX = u.deform1.x + (q.x - u.deform0.x - u.deform1.x) / u.deform0.z;
        float footY = u.bounds.y + 0.05;
        float foot = jaumSmoothstep(0.05, -0.03, jaumGlyph(vec2(bodyX, footY)));
        float spread = 0.0;
        for (int k = -2; k <= 2; k++) {
            float sx = bodyX + float(k) * 0.07;
            spread += jaumSmoothstep(0.08, -0.04, jaumGlyph(vec2(sx, footY)));
        }
        spread /= 5.0;
        // Metal pow(x, 2.0)의 대응은 x * x다(GLSL ES의 pow는 음수 밑에서 정의되지 않는다).
        float coreT = groundDy / 0.028;
        float softT = groundDy / 0.07;
        float core = foot * exp(-(coreT * coreT) * (groundDy > 0.0 ? 2.5 : 1.0));
        float soft = spread * exp(-(softT * softT));
        shadowA = (0.36 * core + 0.16 * soft) * u.jiggle.w * liftFade;
    }
    vec3 shadowC = vec3(0.0);
    if (material == kJaumJelly || material == kJaumIce || material == kJaumGem) {
        // 빛이 지나는 몸(젤리·얼음·보석)은 바닥에 색을 남긴다
        shadowC = albedo * 0.55;
        shadowA *= 1.1;
    } else if (material == kJaumGlow) {
        // 발광 몸은 바닥에 제 빛을 비춘다
        shadowC = mix(albedo, vec3(1.0), 0.3) * 0.9;
        shadowA *= 0.8;
    }
    // 몸 뒤 층(바닥 그림자, 발광 후광): sRGB 부호화 공간의 premultiplied 값(출력 규칙은 머리 주석)
    vec4 back = vec4(jaumEncodeSrgb(clamp(shadowC, 0.0, 1.0)) * shadowA, shadowA);

    vec2 p = jaumBodyPoint(q);
    // 몸을 돌린 구도(shade.zw ≠ 0): p는 시선이 맞는 부풂 표면 점의 몸 좌표(음영·셀 맵 색·얼굴), pCover는 시선이 바닥 평면과
    // 만나는 점의 몸 좌표(실루엣 덮임). 정면 구도에서는 둘이 같다.
    vec2 pCover = p;
    bool turned = any(notEqual(u.shade.zw, vec2(0.0)));
    if (turned) {
        vec4 turn = jaumTurnedPoints(q);
        p = jaumBodyPoint(turn.xy);
        pCover = jaumBodyPoint(turn.zw);
    }
    float d = jaumGlyph(pCover);
    // 실루엣 밖 셀 맵 여백(솜털의 술·뜨개질의 코 요철·아이스크림의 거친 가장자리는 셀 맵의 덮임이 만든다)까지 몸을 그리고, 그 밖은
    // 후광 맵 영역 안에서 후광만 그린다
    if (d > kJaumCellMargin + 2.0 * upx) {
        bool inHalo = u.halo.z > 0.0 && pCover.x >= u.halo.x && pCover.x <= u.halo.x + u.halo.z
            && pCover.y <= u.halo.y && pCover.y >= u.halo.y - u.halo.w;
        if (inHalo) {
            vec4 halo = jaumHalo(pCover, pix, upx, time);
            back = halo + back * (1.0 - halo.a);
        }
        fragColor = jaumOutput(back, pCover, q);
        return;
    }

    // 부풂 필드 표본과 가장자리 보정: 실루엣 근처(텍셀 1.5개 안)는 SDF 거리 × 흐름으로 u를 잡는다.
    float dBody = turned ? jaumGlyph(p) : d;
    float texel = u.field.w;
    vec2 uv = vec2(p.x - u.field.x, u.field.y - p.y) / u.field.z;
    vec4 fs = texture(fieldTexture, uv);
    vec2 gradU = fs.yz;
    float flux = length(gradU);
    float edgeBlend = jaumSmoothstep(0.0, 1.5 * texel, -dBody);
    float uEff = max(mix(max(-dBody, 0.0) * flux, max(fs.x, 0.0), edgeBlend), 1e-7);
    float gamma = u.relief.y;
    float inflate = u.relief.x;
    float height = inflate * pow(2.0 * uEff, gamma);
    float dHdU = inflate * gamma * 2.0 * pow(2.0 * uEff, gamma - 1.0);
    vec2 gradBody = min(dHdU, 4000.0) * gradU;
    // 화면 기울기 = 몸 사상의 야코비안 전치 × 몸 기울기. 정지 자세(배율 1, 기울어짐 0, 끌림 0, 잔물결 0, 활동 변형 없음)의 야코비안은
    // 단위행렬이라 몸 기울기 그대로다(변형 평면 색 = 정지 평면 색).
    bool rest = u.deform0.z == 1.0 && u.deform0.w == 1.0 && u.deform1.z == 0.0 && dot(u.pull.zw, u.pull.zw) <= 1e-8
        && u.jiggle.x <= 1e-5 && u.activity0.x == 1.0 && u.activity0.y == 0.0 && u.activity0.z == 0.0 && u.activity0.w == 1.0
        && u.activity2.x == 0.0 && u.activity2.y == 0.0;
    vec2 px = vec2(1.0, 0.0);
    vec2 py = vec2(0.0, 1.0);
    if (!rest) {
        float je = 0.004;
        px = (jaumBodyPoint(q + vec2(je, 0.0)) - p) / je;
        py = (jaumBodyPoint(q + vec2(0.0, je)) - p) / je;
    }
    vec2 gradScreen = rest ? gradBody : vec2(dot(gradBody, px), dot(gradBody, py));
    vec3 n = normalize(vec3(-gradScreen, 1.0));
    vec3 nRest = normalize(vec3(-gradBody, 1.0));
    if (turned) {
        // 돌린 구도의 노멀: 몸 좌표의 두 노멀을 카메라 좌표로 옮긴 뒤 matcap을 조회한다
        vec4 trig = jaumTurnTrig();
        n = jaumTurnNormal(n, trig);
        nRest = jaumTurnNormal(nRest, trig);
    }

    // 높이장 가림: 둘레 8점의 표면이 접평면보다 솟은 정도(골·오목한 이음·꺼진 자리만 어두워지고 볼록한 윗면과 실루엣 가장자리는 0)
    float occlusion = 0.0;
    if (u.shade.x > 0.0) {
        vec3 nBody = nRest;
        for (int k = 0; k < 8; k++) {
            float ang = float(k) * 0.785398 + 0.3;
            vec2 o = vec2(cos(ang), sin(ang)) * u.shade.y;
            vec2 so = p + o;
            float us = max(texture(fieldTexture, vec2(so.x - u.field.x, u.field.y - so.y) / u.field.z).x, 0.0);
            float hs = inflate * pow(2.0 * us, gamma);
            vec3 v = normalize(vec3(o, hs - height));
            occlusion += max(dot(v, nBody) - 0.08, 0.0);
        }
        occlusion = clamp(occlusion / 8.0 * 1.6, 0.0, 1.0);
    }
    float cavity = 1.0 - u.shade.x * occlusion;

    // 평면 색(plain): 변형된 노멀의 몸 색. 발광의 맥동은 시각 0에서 1이다.
    float groundFade = jaumSmoothstep(u.bounds.y, u.bounds.y + 0.14, p.y);
    float groundAO = mix(1.0 - u.relief.w * (0.4 + 0.6 * clamp(-n.y, 0.0, 1.0)), 1.0, groundFade);
    float groundAORest = mix(1.0 - u.relief.w * (0.4 + 0.6 * clamp(-nRest.y, 0.0, 1.0)), 1.0, groundFade);
    float pulse = 1.0;
    float coverageOutline = jaumCoverage(d);
    if (material == kJaumGlow) {
        pulse = 1.0 + u.detail0.w * sin(time * 6.2831853 / max(u.detail1.x, 0.1));
    }
    vec4 halo = jaumHalo(p, pix, upx, time);
    vec4 plain = jaumPlain(n, albedo, pulse, groundAO, cavity, height, material);
    if (u.light0.w > 0.0) {
        // 소품 광원: 몸 평면 앞의 점광원이 변형된 노멀에 비추는 빛(램버트 × 거리 감쇠)을 평면 색에 더한다. 흰빛 비율만큼은 반사율을
        // 거치지 않는다. 셀 맵 합성에서 재조명 배율 m을 거쳐 재질마다 다르게 얹힌다
        vec3 toLight = vec3(u.light0.xy, u.light0.z) - vec3(q, height);
        float reach = length(toLight);
        float lambert = max(dot(n, toLight / max(reach, 1e-4)), 0.0);
        float falloff = 1.0 / (1.0 + (reach / u.light0.w) * (reach / u.light0.w));
        vec3 glow = u.light1.rgb * lambert * falloff;
        plain.rgb += albedo * glow * (1.0 - u.light1.w) + glow * u.light1.w;
    }
    vec3 lit = plain.rgb;
    if (material == kJaumMetal) {
        // 금속: detail0.x = 들뜸 섬광 세기(놓음·착지의 들뜸이 하이라이트를 잠깐 키운다. 정지에서는 0)
        lit += vec3(1.0) * plain.a * u.detail0.x * excitement;
    }

    // 셀 맵: 몸 색 = s × k + (변형 평면 색 × s_fit − 정지 평면 색 × k) × m + w × (반짝임 계수 − 1) × k, 덮임 α(셀 맵 RGB = 시트
    // 색 s(sRGB 텍스처라 표본 값은 선형), A = α. 재조명 맵 R × m 최댓값 = m, G × w 최댓값 = w. cellCode = (m 최댓값, w 최댓값,
    // 변형 평면 색 배율 s_fit, 시트 색·정지 평면 색 배율 k): 고르지 않은 몸 색은 (·, ·, 1, 1)이고 정지 자세에서 몸 색은 시트 색
    // 그대로다). 고른 몸 색은 그 위에 OKLab 오프셋 cellOffset을 더한다. 얼음·보석·도넛은 흰빛 w가 반짝인다: detail0 = (반짝임
    // 진폭, 주기(Hz), 반짝임 칸 배율(글리프 단위당), 들뜸 이득). 칸마다 제 위상이고 시각 0에서 계수는 1이다.
    float coverage = coverageOutline;
    if (u.cell.z > 0.0) {
        vec2 cuv = vec2((p.x - u.cell.x) / u.cell.z, (u.cell.y - p.y) / u.cell.w);
        // 셀 맵 좌표의 화면 미분 = 몸 사상 야코비안(px, py: 글리프 점당 몸 좌표) × px당 글리프 단위 / 셀 영역 크기, 밉 치우침은
        // 미분의 배율 2^bias로 건다
        float lodScale = exp2(kJaumCellLodBias) * upx;
        vec2 duvdx = vec2(px.x / u.cell.z, -px.y / u.cell.w) * lodScale;
        vec2 duvdy = vec2(py.x / u.cell.z, -py.y / u.cell.w) * lodScale;
        vec4 t = jaumSampleCatmullRom(cellTexture, cuv, duvdx, duvdy);
        vec2 relight = textureGrad(relightTexture, cuv, duvdx, duvdy).rg;
        float m = max(relight.r, 0.0) * u.cellCode.x;
        float w = max(relight.g, 0.0) * u.cellCode.y;
        vec3 plainRest = jaumPlain(nRest, u.nativeColor.rgb, 1.0, groundAORest, cavity, height, material).rgb;
        float sparkle = 0.0;
        if ((material == kJaumIce || material == kJaumGem || material == kJaumDonut) && u.detail0.x > 0.0) {
            vec2 cellId = floor(p * u.detail0.z);
            float phase = jaumHash12(cellId + 2.7) * 6.2831853;
            float amp = u.detail0.x * (1.0 + u.detail0.w * excitement);
            sparkle = amp * (sin(time * 6.2831853 * u.detail0.y + phase) - sin(phase));
        }
        float k = u.cellCode.w;
        lit = max(t.rgb, 0.0) * k + (lit * u.cellCode.z - plainRest * k) * m + w * sparkle * k;
        if (u.cellOffset.x != 0.0 || u.cellOffset.y != 0.0 || u.cellOffset.z != 0.0) {
            lit = jaumOklabToLinear(jaumLinearToOklab(clamp(lit, 0.0, 1.0)) + u.cellOffset.xyz);
        }
        float alpha = t.a;
        if (turned) {
            // 돌린 구도의 덮임은 바닥 평면 점의 셀 맵 덮임이다
            vec2 cuvCover = vec2((pCover.x - u.cell.x) / u.cell.z, (u.cell.y - pCover.y) / u.cell.w);
            alpha = jaumSampleCatmullRom(cellTexture, cuvCover, duvdx, duvdy).a;
        }
        coverage = clamp(alpha, 0.0, 1.0);
    }

    // 얼굴: 볼 홍조 -> 눈 -> 눈썹 -> 입
    float blush = u.face.x;
    if (blush > 0.001) {
        for (int i = 0; i < 2; i++) {
            float side = i == 0 ? -1.0 : 1.0;
            vec4 e = i == 0 ? u.eyeLeft : u.eyeRight;
            vec2 er = e.zw * u.eyeShape.w;
            vec2 bc = e.xy + vec2(side * er.x * 0.85, -er.y * 1.0);
            vec2 bd = (p - bc) / vec2(0.075, 0.042);
            float b = exp(-dot(bd, bd) * 1.6);
            lit = mix(lit, vec3(1.0, 0.13, 0.2), b * blush * 0.5);
        }
    }
    lit = jaumOverEye(lit, jaumEye(p, u.eyeLeft, u.eyeShape.x, u.highlightLeft, -1.0));
    lit = jaumOverEye(lit, jaumEye(p, u.eyeRight, u.eyeShape.y, u.highlightRight, 1.0));
    if (u.brows.x > 0.001) {
        vec4 brow = jaumBrow(p, u.eyeLeft, -1.0);
        lit = mix(lit, brow.rgb, brow.a);
        brow = jaumBrow(p, u.eyeRight, 1.0);
        lit = mix(lit, brow.rgb, brow.a);
    }
    if (u.mouth.x > 0.001) {
        vec4 mouth = jaumMouth(p);
        lit = mix(lit, mouth.rgb, mouth.a);
    }
    float a = coverage * u.color.a;
    halo *= 1.0 - coverage;
    back = halo + back * (1.0 - halo.a);
    // 몸은 sRGB 부호화 공간에서 덮임을 곱해 뒤 층 위에 올린다: 저장값 = 덮임 × 부호화한 몸 색 + (1 − 덮임) × 뒤 층이고, 부호화
    // 공간에서 합성하는 레이어 합성기(뷰 계층 합성기, PNG 소비자)에서 반가림 가장자리가 몸 색과 바탕의 부호화 값 혼합이 된다. 선형
    // premultiplied 값을 부호화해 저장하면 부호화 곡선의 오목함 때문에 반가림 화소가 그 색보다 밝아진다(어두운 바탕의 밝은 테두리,
    // 저알파 후광의 흰 판).
    vec4 result = vec4(jaumEncodeSrgb(clamp(lit, 0.0, 1.0)) * a + back.rgb * (1.0 - a), a + back.a * (1.0 - a));
    fragColor = jaumOutput(result, p, q);
}
