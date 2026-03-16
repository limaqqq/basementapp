package com.example.basementapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.basementapp.screens.Authorization
import com.example.basementapp.screens.Home
import com.example.basementapp.screens.MainScreen
import com.example.basementapp.ui.theme.BasementAPPTheme
import kotlin.Boolean

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            BasementAPPTheme {
                val navController = rememberNavController()
                val Authorization = remember {mutableStateOf(false)}
                val Mainscreen = remember { mutableStateOf(false) }
//                val home = remember {mutableStateOf(false)}

                NavHost(
                    navController = navController,
                    startDestination = "main"
                ){
                    composable ("auth" ){
                        Authorization(
                            navController = navController,
                            Authorization = Authorization
                        )
                    }

composable("main") {
    MainScreen(
        navController = navController,
        Mainscreen = Mainscreen
    )
}



                }
            }
        }
    }
}



