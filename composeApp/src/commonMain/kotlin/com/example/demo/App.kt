package com.example.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.api.GoogleSignInResponse
import com.example.bar.ErrorSnackbar
import com.example.demo.api.AppClient
import com.example.handler.rememberErrorHandler
import com.example.link.redirect
import com.example.registration.AuthCallback
import com.example.registration.GoogleRegistrationDialog
import com.example.registration.getGoogleAuthHelper
import kotlinx.coroutines.launch


@Composable
@Preview
fun App() {
    MaterialTheme {
        MaterialTheme {
            var api = remember { AppClient() }
            val scope = rememberCoroutineScope()
            val snackbarHostState = remember { SnackbarHostState() }
            val errorHandler = rememberErrorHandler(snackbarHostState)

            var showRegistrationModal by remember { mutableStateOf(false) }
            Scaffold(
                snackbarHost = {
                    SnackbarHost(
                        hostState = snackbarHostState,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) { snackbarData ->
                        ErrorSnackbar(snackbarData)
                    }
                }
            ) { paddingValues ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .safeContentPadding()
                            .fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = "Event managing application",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp)
                        )

                        Button(
                            onClick = { showRegistrationModal = true },
                            modifier = Modifier.fillMaxWidth(0.7f)
                        ) {
                            Text(text = "Log in")
                        }

                        if (showRegistrationModal) {
                            GoogleRegistrationDialog(
                                onDismiss = { showRegistrationModal = false },
                                onGoogleSignIn = {
                                    scope.launch {
                                        val googleAuthHelper = getGoogleAuthHelper(null);

                                        val callback = object : AuthCallback {
                                            override fun onAuthCodeReceived(authCode: String) {
                                                println("Auth code: $authCode")
                                                // Handle auth code
                                            }

                                            override fun onError(error: String) {
                                                println("Error: $error")
                                                // Handle error
                                            }
                                        }

                                        googleAuthHelper.startSignIn(callback)

//                                        var googleLink: GoogleSignInResponse? = null;
//                                        try {
//                                             googleLink = api.getGoogleLink()
//
//                                        } catch (e: Error) {
//                                            println("Error appears ${e.message}")
//                                            errorHandler.handleError(e)
//                                        }
//                                        if (googleLink != null) {
//                                            redirect(googleLink.link);
//                                        }
//                                        showRegistrationModal = false
                                    }
                                })
                        }

                    }
                }


            }
        }

    }
}