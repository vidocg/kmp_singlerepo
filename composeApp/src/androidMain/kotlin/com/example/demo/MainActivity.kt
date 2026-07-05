package com.example.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.login.GoogleAuthHelper
import com.example.registration.GoogleAuthHelper
import com.example.registration.getGoogleAuthHelper

class MainActivity : ComponentActivity() {

//    private lateinit var authHelper: GoogleAuthHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

//        authHelper = getGoogleAuthHelper(this.applicationContext)

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}