package com.example.handler

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class ErrorHandler(
    private val snackbarHostState: SnackbarHostState,
    private val scope: CoroutineScope
) {
    fun handleError(e: Error) {
        println("ErrorHandler handleError $e")
        scope.launch {
            val message = when (e) {
                else -> e.message ?: "Неизвестная ошибка"
            }

            println("showing snackbar: $message")

            snackbarHostState.showSnackbar(
                message = message,
                actionLabel = "OK",
                duration = SnackbarDuration.Short
            )
        }
    }
}

@Composable
fun rememberErrorHandler(snackbarHostState: SnackbarHostState): ErrorHandler {
    val scope = rememberCoroutineScope()
    return remember(snackbarHostState) {
        ErrorHandler(snackbarHostState, scope)
    }
}