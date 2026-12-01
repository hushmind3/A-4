// Mirror of Android KoreanServices.entries and KoreanWorkflows.portals.
// Public entry points only. Skill documentation is not an official service endpoint.
export const KOREAN_CATALOG=[
  {
    "id": "kakao-place",
    "title": "카카오맵 · 장소 검색",
    "portals": [
      {
        "label": "카카오맵 · 장소 검색",
        "url": "https://map.kakao.com/"
      }
    ]
  },
  {
    "id": "naver-news",
    "title": "네이버 · 최신 뉴스",
    "portals": [
      {
        "label": "네이버 · 최신 뉴스",
        "url": "https://news.naver.com/"
      }
    ]
  },
  {
    "id": "coupang",
    "title": "쿠팡 · 상품 검색",
    "portals": [
      {
        "label": "쿠팡 · 상품 검색",
        "url": "https://www.coupang.com/"
      }
    ]
  },
  {
    "id": "danawa",
    "title": "다나와 · 가격 비교",
    "portals": [
      {
        "label": "다나와 · 가격 비교",
        "url": "https://search.danawa.com/"
      }
    ]
  },
  {
    "id": "gov",
    "title": "정부24 · 민원·증명서",
    "portals": [
      {
        "label": "정부24 · 민원·증명서",
        "url": "https://www.gov.kr/"
      }
    ]
  },
  {
    "id": "welfare",
    "title": "복지로 · 지원금·복지",
    "portals": [
      {
        "label": "복지로 · 지원금·복지",
        "url": "https://www.bokjiro.go.kr/"
      }
    ]
  },
  {
    "id": "notice",
    "title": "국민비서 · 행정 알림",
    "portals": [
      {
        "label": "국민비서 · 행정 알림",
        "url": "https://www.ips.go.kr/"
      }
    ]
  },
  {
    "id": "petition",
    "title": "국민신문고 · 민원·제안",
    "portals": [
      {
        "label": "국민신문고 · 민원·제안",
        "url": "https://www.epeople.go.kr/"
      }
    ]
  },
  {
    "id": "law",
    "title": "국가법령정보센터",
    "portals": [
      {
        "label": "국가법령정보센터",
        "url": "https://law.go.kr/"
      }
    ]
  },
  {
    "id": "school",
    "title": "나이스 · 학교·학부모",
    "portals": [
      {
        "label": "나이스 · 학교·학부모",
        "url": "https://parents.neis.go.kr/"
      },
      {
        "label": "나이스 공개 교육데이터",
        "url": "https://open.neis.go.kr/"
      }
    ]
  },
  {
    "id": "employment",
    "title": "고용24 · 일자리·실업급여",
    "portals": [
      {
        "label": "고용24 · 일자리·실업급여",
        "url": "https://www.work24.go.kr/"
      }
    ]
  },
  {
    "id": "tax",
    "title": "홈택스 · 국세",
    "portals": [
      {
        "label": "홈택스 · 국세",
        "url": "https://www.hometax.go.kr/"
      }
    ]
  },
  {
    "id": "localtax",
    "title": "위택스 · 지방세",
    "portals": [
      {
        "label": "위택스 · 지방세",
        "url": "https://www.wetax.go.kr/"
      }
    ]
  },
  {
    "id": "health",
    "title": "건강보험 · 검진·요양",
    "portals": [
      {
        "label": "건강보험 · 검진·요양",
        "url": "https://www.nhis.or.kr/"
      }
    ]
  },
  {
    "id": "consumer",
    "title": "한국소비자원 · 환불·피해구제",
    "portals": [
      {
        "label": "한국소비자원 · 환불·피해구제",
        "url": "https://www.kca.go.kr/odr/pg/ma/cnsutInfo.do"
      }
    ]
  },
  {
    "id": "transit",
    "title": "교통 · 철도·버스·길찾기",
    "portals": [
      {
        "label": "국가대중교통정보센터",
        "url": "https://main.kotsa.or.kr/portal/contents.do?menuCode=01080800"
      }
    ],
    "reference": "https://github.com/NomaDamas/k-skill/blob/main/docs/features/korean-transit-route.md"
  },
  {
    "id": "housing",
    "title": "주거 · 공시가격·임대주택",
    "portals": [
      {
        "label": "LH 임대주택 공고",
        "url": "https://apply.lh.or.kr/lhapply/apply/wt/wrtanc/selectWrtancList.do?mi=1026"
      }
    ],
    "reference": "https://github.com/NomaDamas/k-skill/blob/main/docs/features/lh-notice-search.md"
  },
  {
    "id": "food",
    "title": "장보기 · 농수산물·가격",
    "portals": [
      {
        "label": "KAMIS 소매가격",
        "url": "https://www.kamis.or.kr/customer/price/agricultureRetail/catalogue.do"
      }
    ],
    "reference": "https://github.com/NomaDamas/k-skill/blob/main/docs/features/kamis-food-price.md"
  },
  {
    "id": "weather",
    "title": "날씨 · 미세먼지",
    "portals": [
      {
        "label": "기상청 날씨누리",
        "url": "https://www.weather.go.kr/w/index.do"
      },
      {
        "label": "에어코리아",
        "url": "https://www.airkorea.or.kr/web/dustForecast"
      }
    ],
    "reference": "https://github.com/NomaDamas/k-skill/blob/main/docs/features/korea-weather.md"
  },
  {
    "id": "waste",
    "title": "분리수거 · 생활쓰레기",
    "portals": [
      {
        "label": "전국 생활쓰레기 배출정보",
        "url": "https://www.data.go.kr/data/15025450/standard.do"
      }
    ],
    "reference": "https://github.com/NomaDamas/k-skill/blob/main/docs/features/household-waste-info.md"
  },
  {
    "id": "delivery",
    "title": "택배 · 배송조회",
    "portals": [],
    "reference": "https://github.com/NomaDamas/k-skill/blob/main/docs/features/delivery-tracking.md"
  }
];
export const KOREAN_SERVICE_IDS=KOREAN_CATALOG.map(s=>s.id);
export const KOREAN_PUBLIC_HOSTS=new Set(KOREAN_CATALOG.flatMap(s=>s.portals.map(p=>new URL(p.url).hostname)));
export function koreanPortal(id){const entry=KOREAN_CATALOG.find(s=>s.id===id);if(!entry)throw Error('Unknown Korean service');return 'Registered service entry points (discovery only, not live results): '+JSON.stringify(entry);}
