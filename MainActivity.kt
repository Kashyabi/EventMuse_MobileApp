package com.example.eventmuseindividual

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eventmuseindividual.ui.theme.EventMuseIndividualTheme
import com.example.eventmuseindividual.view.LandingScreen
import com.example.eventmuseindividual.view.LoginScreen
import com.example.eventmuseindividual.view.SignUpScreen
import com.example.eventmuseindividual.view.UserDashboardScreen
import com.example.eventmuseindividual.viewmodel.UserViewModel

enum class AppScreen {
    Landing,
    Login,
    SignUp,
    Dashboard
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EventMuseIndividualTheme {
                val userViewModel: UserViewModel = viewModel()
                var currentScreen by remember { mutableStateOf(AppScreen.Landing) }

                when (currentScreen) {
                    AppScreen.Landing -> {
                        LandingScreen(
                            onGetStarted = { currentScreen = AppScreen.SignUp },
                            onLogin = { currentScreen = AppScreen.Login }
                        )
                    }
                    AppScreen.Login -> {
                        LoginScreen(
                            onLogin = { email, password, onResult ->
                                userViewModel.login(email, password, onResult)
                            },
                            onForgotPassword = { email, onResult ->
                                userViewModel.forgetPassword(email, onResult)
                            },
                            onLoginSuccess = {
                                currentScreen = AppScreen.Dashboard
                            },
                            onCreateAccount = { currentScreen = AppScreen.SignUp }
                        )
                    }
                    AppScreen.SignUp -> {
                        SignUpScreen(
                            onRegister = { name, email, password, onResult ->
                                userViewModel.register(name, email, password, onResult)
                            },
                            onGoToLogin = { currentScreen = AppScreen.Login }
                        )
                    }
                    AppScreen.Dashboard -> {
                        val currentUser = userViewModel.getCurrentUser()
                        val userName = currentUser?.email?.substringBefore("@") ?: "User"
                        UserDashboardScreen(
                            userName = userName.replaceFirstChar { it.uppercase() },
                            onLogout = {
                                userViewModel.logout { _, _ -> }
                                currentScreen = AppScreen.Landing
                            }
                        )
                    }
                }
            }
        }
    }
}
