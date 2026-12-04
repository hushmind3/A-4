package com.pickle.client.app.auth

class SealUnavailableException(cause: Exception?) : Exception("seal key unavailable", cause)
