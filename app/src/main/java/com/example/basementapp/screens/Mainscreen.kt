package com.example.basementapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.basementapp.ui.theme.Barcolorr
import com.example.basementapp.ui.theme.Fonmain
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.basementapp.R
import com.example.basementapp.ui.theme.ColorFrame
import kotlin.Boolean

@Composable

fun MainScreen(
    navController: NavHostController,
    Mainscreen: MutableState<Boolean>,
    supabase: io.github.jan.supabase.SupabaseClient
) {
    var selectedItem by remember { mutableStateOf(1) }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = Fonmain,
        bottomBar = {
            NavigationBar(
                modifier = Modifier
                .padding(16.dp)
                .clip(RoundedCornerShape(13.dp)),
            containerColor = Barcolorr.copy(alpha = 0.3f),
            ) {
                NavigationBarItem(
                    selected = selectedItem == 0,
                    onClick = { selectedItem = 0 },
                    icon = {
                        Icon(
                            painter = painterResource(id = R.drawable.searchicon),
                            contentDescription = "Search",
                            modifier = Modifier.size(45.dp)
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                      indicatorColor = ColorFrame.copy(alpha = 1f),
                       selectedIconColor = Color.White,
                        unselectedIconColor = Color.Gray
                    )
                )
                NavigationBarItem(
                    selected = selectedItem == 1,
                    onClick = { selectedItem = 1 },
                    icon = {
                        Icon(
                        painterResource(id = R.drawable.homeicon),
                        "Main",
                        modifier = Modifier
                            .size(45.dp)
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = ColorFrame.copy(alpha = 1f),
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.Gray
                    )
                )
                NavigationBarItem(
                    selected = selectedItem == 2,
                    onClick = { selectedItem = 2 },
                    icon = { Icon(
                        painterResource(id = R.drawable.hearticon),
                        "Izbrannoe",
                        modifier = Modifier
                            .size(45.dp)

                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = ColorFrame.copy(alpha = 1f),
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.Gray
                    )
                )
                NavigationBarItem(
                    selected = selectedItem == 3,
                    onClick = { selectedItem = 3 },
                    icon = { Icon(
                        painterResource(id = R.drawable.profileicon),
                        "profileitem",
                        modifier = Modifier
                            .size(45.dp)

                    )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = ColorFrame.copy(alpha = 1f),
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.Gray
                    )
                )
            }
        }
    ){innerPadding->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            when (selectedItem) {
                0 -> search()
                1 -> Home()
                2 -> izbrannoe()
                3 -> profile(
                    supabase = supabase,
                    navController = navController
                )
            }
    }
    }
}