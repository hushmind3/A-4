package defpackage

/**
 * Original w16.java's 32 immutable r20 localized labels and k(String).
 * UI accessibility/Compose methods of the mixed original class remain separate.
 * No localization strings have been invented or normalized.
 */
abstract class w16 {
    @JvmField val a: Int = 3
    abstract fun d(): Any?
    override fun toString(): String = d().toString()

    companion object {
        @JvmField val b = r20("Accept", "수락", "承認")
        @JvmField val c = r20("Back", "뒤로", "戻る")
        @JvmField val d = r20("Cancel", "취소", "キャンセル")
        @JvmField val e = r20("Close", "닫기", "閉じる")
        @JvmField val f = r20("Connections", "연결된 앱 및 서비스", "連携アプリ・サービス")
        @JvmField val g = r20("Copy", "복사", "コピー")
        @JvmField val X = r20("Decline", "거절", "拒否")
        @JvmField val Y = r20("Delete", "삭제", "削除")
        @JvmField val Z = r20("Deleted user", "탈퇴한 사용자", "退会したユーザー")
        @JvmField val y1 = r20("a deleted user’s Pickle", "탈퇴한 사용자의 피클", "退会したユーザーのピクル")
        @JvmField val z1 = r20("Edit", "편집", "編集")
        @JvmField val A1 = r20("File", "파일", "ファイル")
        @JvmField val B1 = r20("Loading", "불러오는 중", "読み込み中")
        @JvmField val C1 = r20("Me", "나", "自分")
        @JvmField val D1 = r20("OK", "확인", "OK")
        @JvmField val E1 = r20("Open Settings", "설정 열기", "設定を開く")
        @JvmField val F1 = r20("Page", "페이지", "ページ")
        @JvmField val G1 = r20("Photo", "사진", "写真")
        @JvmField val H1 = r20("Profile QR code", "프로필 QR 코드", "プロフィールのQRコード")
        @JvmField val I1 = r20("Retry", "다시 시도", "もう一度試す")
        @JvmField val J1 = r20("Save", "저장", "保存")
        @JvmField val K1 = r20("Save to Files", "파일에 저장", "「ファイル」に保存")
        @JvmField val L1 = r20("Search", "검색", "検索")
        @JvmField val M1 = r20("Share", "공유", "共有")
        @JvmField val N1 = r20("Voice chat", "음성 대화", "音声通話")
        @JvmField val O1 = r20("FRI", "금", "金")
        @JvmField val P1 = r20("MON", "월", "月")
        @JvmField val Q1 = r20("SAT", "토", "土")
        @JvmField val R1 = r20("SUN", "일", "日")
        @JvmField val S1 = r20("THU", "목", "木")
        @JvmField val T1 = r20("TUE", "화", "火")
        @JvmField val U1 = r20("WED", "수", "水")
        @JvmStatic fun k(name: String): r20 =
            r20(name + " profile", name + " 프로필", name + "のプロフィール")
    }
}
