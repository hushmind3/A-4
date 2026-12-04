package defpackage

import android.location.Location
import java.time.Instant

// App location conversion b from src/sources/defpackage/ome.java.
abstract class ome {
    companion object {
        @JvmStatic fun b(location: Location, precise: Boolean): s17 {
            val latitude = location.latitude
            val longitude = location.longitude
            val accuracy = location.accuracy.toDouble()
            val observedAt = Instant.ofEpochMilli(location.time)
            return s17(latitude, longitude, accuracy, precise, observedAt)
        }
    }
}
