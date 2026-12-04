package com.pickle.client.app.auth

abstract class AppKeyVendorError protected constructor(message: String, cause: Throwable?) : Exception(message, cause) {
    class Failed(cause: Exception?) : AppKeyVendorError("failed", cause)
    class Invalidated(cause: AppKeyVendorError) : AppKeyVendorError("invalidated", cause)
    class Unsupported(cause: Exception?) : AppKeyVendorError("unsupported", cause)
}
