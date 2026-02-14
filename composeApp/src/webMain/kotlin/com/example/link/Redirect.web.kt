package com.example.link

import androidx.compose.runtime.Composable
import kotlinx.browser.window

actual fun redirect(link: String) {
    window.location.href = link
}