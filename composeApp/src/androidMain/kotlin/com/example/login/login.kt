package com.example.login

import android.content.Context
import android.util.Base64
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import com.example.registration.AuthCallback
import com.example.registration.GoogleAuthHelper
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import java.security.SecureRandom

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class GoogleAuthHelperImpl(private val context: Context) : GoogleAuthHelper {

    // Web Client ID из Google Cloud Console (тип "Web application")
    private val webClientId = "YOUR_WEB_CLIENT_ID.apps.googleusercontent.com"

    private val credentialManager = CredentialManager.create(context)

    // Callback для передачи результата


    override fun startSignIn(callback: AuthCallback) {
        // 1. Сначала пробуем получить уже авторизованные аккаунты
        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(true)
            .setServerClientId(webClientId)
            .setNonce(generateSecureRandomNonce())
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        CoroutineScope(Dispatchers.Main).launch {
            try {
                val result = credentialManager.getCredential(
                    request = request,
                    context = context
                )
                handleResult(result, callback)
            } catch (e: Exception) {
                // Если нет авторизованных аккаунтов, показываем выбор всех аккаунтов
                if (e.message?.contains("NoCredentialException") == true) {
                    // 2. Показываем выбор любого Google аккаунта
                    showAccountPicker(callback)
                } else {
                    callback.onError("Ошибка: ${e.message}")
                }
            }
        }
    }

    private fun showAccountPicker(callback: AuthCallback) {
        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false) // Показываем все аккаунты
            .setServerClientId(webClientId)
            .setNonce(generateSecureRandomNonce())
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        CoroutineScope(Dispatchers.Main).launch {
            try {
                val result = credentialManager.getCredential(
                    request = request,
                    context = context
                )
                handleResult(result, callback)
            } catch (e: Exception) {
                callback.onError("Ошибка выбора аккаунта: ${e.message}")
            }
        }
    }

    private fun handleResult(result: GetCredentialResponse, callback: AuthCallback) {
        val credential = result.credential

        when (credential) {
            is CustomCredential -> {
                if (credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                    try {
                        val googleIdTokenCredential = GoogleIdTokenCredential
                            .createFrom(credential.data)

                        // Здесь и есть наш serverAuthCode!
                        val authCode = googleIdTokenCredential.idToken

                        if (!authCode.isNullOrEmpty()) {
                            callback.onAuthCodeReceived(authCode)
                        } else {
                            callback.onError("Не удалось получить код авторизации")
                        }

                    } catch (e: Exception) {
                        callback.onError("Ошибка парсинга токена: ${e.message}")
                    }
                } else {
                    callback.onError("Неизвестный тип учетных данных")
                }
            }
            else -> {
                callback.onError("Неизвестный тип учетных данных")
            }
        }
    }

    private fun generateSecureRandomNonce(byteLength: Int = 32): String {
        val randomBytes = ByteArray(byteLength)
        SecureRandom().nextBytes(randomBytes)
        return Base64.encodeToString(randomBytes, Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)
    }
}