package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.screens.AuthMode
import com.example.myapplication.ui.screens.AuthScreen
import com.example.myapplication.ui.screens.HomeScreen
import com.example.myapplication.ui.screens.LearnMoreScreen
import com.example.myapplication.ui.screens.WelcomeScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            FirebaseApp.initializeApp(this)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PersiaAppNavHost()
                }
            }
        }
    }
}

@Composable
fun PersiaAppNavHost() {
    val navController = rememberNavController()
    val auth = remember { FirebaseAuth.getInstance() }

    // Start destination: If user is already logged in with Firebase, go straight to Home
    val startDestination = if (auth.currentUser != null) "home" else "welcome"

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Welcome / Landing Screen (Matching Image 1)
        composable("welcome") {
            WelcomeScreen(
                onJoinCommunityClick = {
                    navController.navigate("auth")
                },
                onLearnMoreClick = {
                    navController.navigate("learn_more")
                },
                onSkipClick = {
                    navController.navigate("home")
                }
            )
        }

        // Auth Screen (Login & Register with Firebase Authentication)
        composable("auth") {
            AuthScreen(
                initialMode = AuthMode.LOGIN,
                onAuthSuccess = {
                    navController.navigate("home") {
                        popUpTo("welcome") { inclusive = true }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // Learn More Screen
        composable("learn_more") {
            LearnMoreScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onJoinClick = {
                    navController.navigate("auth")
                }
            )
        }

        // Home Screen / Activity X
        composable("home") {
            HomeScreen(
                onLogoutClick = {
                    navController.navigate("welcome") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
