package com.example.registration

import com.example.App
import com.example.login.GoogleAuthHelperImpl

actual fun getGoogleAuthHelper(context: Any?): GoogleAuthHelper {
    var context1 = App.context
    return GoogleAuthHelperImpl(context1)
}