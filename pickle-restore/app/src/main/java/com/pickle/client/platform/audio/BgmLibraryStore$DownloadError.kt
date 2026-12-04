package com.pickle.client.platform.audio

abstract class `BgmLibraryStore$DownloadError` protected constructor(message: String) : Exception(message) {
    class HashMismatch private constructor() : `BgmLibraryStore$DownloadError`("hash mismatch") {
        companion object { @JvmField val a = HashMismatch() }
        override fun equals(other: Any?) = other is HashMismatch
        override fun hashCode() = -1406746175
        override fun toString() = "HashMismatch"
    }

    class Http(@JvmField val a: Int) : `BgmLibraryStore$DownloadError`("http $a") {
        override fun equals(other: Any?) = other is Http && a == other.a
        override fun hashCode() = a
        override fun toString() = "Http(status=$a)"
    }

    class NoToken private constructor() : `BgmLibraryStore$DownloadError`("no participant token") {
        companion object { @JvmField val a = NoToken() }
        override fun equals(other: Any?) = other is NoToken
        override fun hashCode() = -1049293613
        override fun toString() = "NoToken"
    }

    class Offline private constructor() : `BgmLibraryStore$DownloadError`("offline") {
        companion object { @JvmField val a = Offline() }
        override fun equals(other: Any?) = other is Offline
        override fun hashCode() = -402919938
        override fun toString() = "Offline"
    }

    class Storage private constructor() : `BgmLibraryStore$DownloadError`("storage") {
        companion object { @JvmField val a = Storage() }
        override fun equals(other: Any?) = other is Storage
        override fun hashCode() = -738581866
        override fun toString() = "Storage"
    }

    class Transport private constructor() : `BgmLibraryStore$DownloadError`("transport") {
        companion object { @JvmField val a = Transport() }
        override fun equals(other: Any?) = other is Transport
        override fun hashCode() = -1743438716
        override fun toString() = "Transport"
    }
}
