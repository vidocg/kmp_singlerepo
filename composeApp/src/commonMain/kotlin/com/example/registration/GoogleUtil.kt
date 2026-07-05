package com.example.registration

interface AuthCallback {
    fun onAuthCodeReceived(authCode: String)
    fun onError(error: String)
}

interface GoogleAuthHelper {
    fun startSignIn(callback: AuthCallback)
}

expect fun getGoogleAuthHelper(context: Any?) : GoogleAuthHelper