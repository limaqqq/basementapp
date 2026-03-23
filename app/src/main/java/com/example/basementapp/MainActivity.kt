package com.example.basementapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.basementapp.screens.Authorization
import com.example.basementapp.screens.MainScreen
import com.example.basementapp.ui.theme.BasementAPPTheme

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.compose.auth.ComposeAuth
import io.github.jan.supabase.compose.auth.googleNativeLogin
import io.github.jan.supabase.postgrest.Postgrest

class MainActivity : ComponentActivity() {

    val supabase = createSupabaseClient(
        supabaseUrl = "https://hqnufvkahsizwzcncjzl.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImhxbnVmdmthaHNpend6Y25janpsIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzE4NTUyMjEsImV4cCI6MjA4NzQzMTIyMX0.nJISKByb2ZMlleo02Lmt7KiUCrGxdqIPvnqXPVxQ4CM"
    ) {
        install(Auth)
        install(Postgrest)
        install(ComposeAuth) {
            googleNativeLogin(serverClientId = "742224039776-rs19hjd289gojsg8r9mfdsb111ildokr.apps.googleusercontent.com")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BasementAPPTheme {
                val navController = rememberNavController()

                val authState = remember { mutableStateOf(false) }
                val mainScreenState = remember { mutableStateOf(false) }

                NavHost(
                    navController = navController,
                    startDestination = "auth"
                ) {
                    composable("auth") {
                        Authorization(
                            navController = navController,
                            isAuthorized = authState,
                            supabase = supabase
                        )
                    }

                    composable("main") {
                        MainScreen(
                            navController = navController,
                            Mainscreen = mainScreenState
                        )
                    }
                }
            }
        }
    }
}
