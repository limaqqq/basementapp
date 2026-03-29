package com.example.basementapp.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basementapp.ui.theme.ColorBackgroundDark
import com.example.basementapp.ui.theme.ColorFrame
import com.example.basementapp.R
import com.example.basementapp.ui.theme.ColorButton
import com.example.basementapp.ui.theme.ColorText
import com.example.basementapp.ui.theme.Vtoroicvet
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.navigation.NavHostController
import com.example.basementapp.ui.theme.Cvettextaneznachit
import com.example.basementapp.ui.theme.MyCustomFont
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.compose.auth.composeAuth
import io.github.jan.supabase.compose.auth.composable.NativeSignInResult
import io.github.jan.supabase.compose.auth.composable.rememberSignInWithGoogle
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.compose.auth.composeAuth
import io.github.jan.supabase.compose.auth.composable.rememberSignInWithGoogle
import kotlinx.coroutines.launch


@Composable
fun Authorization(
    navController: NavHostController,
    isAuthorized: MutableState<Boolean>,
    supabase: SupabaseClient
) {
    val loginState = remember { mutableStateOf(TextFieldValue("")) }
    val passwordState = remember { mutableStateOf(TextFieldValue("")) }
    val context = LocalContext.current
    val scope = rememberCoroutineScope() // Для работы с сетью

    val action = supabase.composeAuth.rememberSignInWithGoogle(
        onResult = { result ->
            when (result) {
                is NativeSignInResult.Success -> {
                    isAuthorized.value = true
                    navController.navigate("main") {
                        popUpTo("auth") { inclusive = true }
                    }
                }
                is NativeSignInResult.Error -> {
                    Toast.makeText(context, "Ошибка Google: ${result.message}", Toast.LENGTH_SHORT).show()
                }
                else -> {}
            }
        }
    )

    val gradientBackground = Brush.verticalGradient(
        colors = listOf(ColorBackgroundDark, Vtoroicvet)
    )

    Scaffold(modifier = Modifier
        .fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(gradientBackground),
            //verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(
                modifier = Modifier
                .height(130.dp)
            )



            Box(modifier = Modifier
                .padding(bottom = 10.dp)
            ) {
                Card(
                    shape = CircleShape,
                    border = BorderStroke(2.dp, ColorFrame)
                ) {
                    Image(
                        painter = painterResource(R.drawable.profileicon),
                        contentDescription = "image",
                        modifier = Modifier
                            .size(70.dp),
                        contentScale = ContentScale.Crop,
                    )
                }
            }


            Card(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(top = 32.dp),
                shape = RoundedCornerShape(15.dp),
                colors = CardDefaults.cardColors(containerColor = ColorButton.copy(alpha = 0.2f))
            ) {
                Column(modifier = Modifier
                    .padding(20.dp)
                )
                 {
                    Text(
                        text = "Авторизация",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp),
                        color = ColorText,
                        textAlign = TextAlign.Center,
                        style = TextStyle(
                            fontFamily = MyCustomFont,
                            fontWeight = FontWeight.Medium,
                            fontSize = 25.sp
                        )
                    )

                    TextField(
                        value = loginState.value,
                        onValueChange = { loginState.value = it },
                        placeholder = { Text("Номер/Почта", color = Color.Gray, style = TextStyle(fontFamily = MyCustomFont, fontSize = 15.sp)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = ColorFrame,
                            unfocusedIndicatorColor = Color.Gray,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    TextField(
                        value = passwordState.value,
                        onValueChange = { passwordState.value = it },
                        placeholder = { Text("Пароль", color = Color.Gray, style = TextStyle(fontFamily = MyCustomFont, fontSize = 15.sp)) },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = ColorFrame,
                            unfocusedIndicatorColor = Color.Gray,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    Button(
                        onClick = {
                            // 1. Сохраняем текст в простые переменные ДО вызова Supabase
                            val inputEmail = loginState.value.text
                            val inputPassword = passwordState.value.text

                            scope.launch {
                                try {
                                    // 2. Теперь Котлин не запутается в именах
                                    supabase.auth.signInWith(Email) {
                                        email = inputEmail
                                        password = inputPassword
                                    }
                                    isAuthorized.value = true
                                    navController.navigate("main") {
                                        popUpTo("auth") { inclusive = true }
                                    }
                                } catch (e: Exception) {
                                    Toast.makeText(context, "Ошибка: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
                                }
                            }
                        },
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .fillMaxWidth(0.6f)
                            .height(55.dp)
                            .padding(top = 10.dp),
                        shape = RoundedCornerShape(13.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ColorFrame)
                    ) {
                        Text(
                            text = "Вход",
                            color = Color.White,
                            style = TextStyle(fontFamily = MyCustomFont, fontWeight = FontWeight.Medium, fontSize = 20.sp)
                        )
                    }
                }
            }

            // Твоя кнопка Google
            IconButton(
                onClick = { action.startFlow() },
                modifier = Modifier.size(45.dp).padding(top = 13.dp)
            ) {
                Icon(
                    painterResource(R.drawable.googleicon),
                    contentDescription = "Войти через Google",
                    modifier = Modifier.size(45.dp),
                    tint = Color.Unspecified
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            TextButton(
                onClick = { navController.navigate("signupp") },
            ) {
                Text(
                    text = "Создать новый аккаунт",
                    modifier = Modifier.padding(top = 10.dp),
                    color = Cvettextaneznachit,
                    style = TextStyle(fontFamily = MyCustomFont, fontSize = 15.sp, textAlign = TextAlign.Center)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}