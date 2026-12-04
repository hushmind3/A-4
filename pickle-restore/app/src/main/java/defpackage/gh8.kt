package defpackage

import android.os.Build

enum class gh8(@JvmField val a: String, @JvmField val b: List<String>) {
    NOTIFICATIONS("notifications", if (Build.VERSION.SDK_INT >= 33) listOf("android.permission.POST_NOTIFICATIONS") else emptyList()),
    LOCATION("location", listOf("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION")),
    CONTACTS("contacts", listOf("android.permission.READ_CONTACTS")),
    CAMERA("camera", listOf("android.permission.CAMERA")),
    PHOTOS("photos", listOf("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO") +
        if (Build.VERSION.SDK_INT >= 34) listOf("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") else emptyList()),
    RECORD_AUDIO("record_audio", listOf("android.permission.RECORD_AUDIO")),
    CALENDAR("calendar", listOf("android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"));
    companion object {
        @JvmField val c = NOTIFICATIONS
        @JvmField val d = LOCATION
        @JvmField val e = CONTACTS
        @JvmField val f = CAMERA
        @JvmField val g = PHOTOS
        @JvmField val X = RECORD_AUDIO
        @JvmField val Y = CALENDAR
        @JvmField val Z = values()
    }
}
