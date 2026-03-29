package com.example.basementapp.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.basementapp.ui.theme.*
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.coroutines.launch

@Composable
fun signupp(
    navController: NavHostController,
    supabase: SupabaseClient
) {
    val emailState = remember { mutableStateOf(TextFieldValue("")) }
    val passwordState = remember { mutableStateOf(TextFieldValue("")) }

    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ColorBackgroundDark)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Регистрация",
            color = Color.White,
            fontSize = 28.sp,
            style = TextStyle(fontFamily = MyCustomFont)
        )
        Spacer(modifier = Modifier.height(30.dp))

        //Email
        TextField(
            value = emailState.value,
            onValueChange = { emailState.value = it },
            placeholder = { Text("Email", color = Color.Gray, style = TextStyle(fontFamily = MyCustomFont)) },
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

        Spacer(modifier = Modifier.height(10.dp))

        // Password
        TextField(
            value = passwordState.value,
            onValueChange = { passwordState.value = it },
            placeholder = { Text("Пароль", color = Color.Gray, style = TextStyle(fontFamily = MyCustomFont)) },
            visualTransformation = PasswordVisualTransformation(), // Скрываем пароль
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

        Spacer(modifier = Modifier.height(30.dp))

        // Кнопка регистрации
        Button(
            onClick = {
                val inputEmail = emailState.value.text
                val inputPassword = passwordState.value.text

                scope.launch {
                    try {
                        // РЕГИСТРАЦИЯ В SUPABASE
                        supabase.auth.signUpWith(Email) {
                            email = inputEmail
                            password = inputPassword
                        }

                        // Если успешно:
                        Toast.makeText(context, "Проверьте почту для подтверждения", Toast.LENGTH_LONG).show()
                        navController.popBackStack() // Возвращаемся на экран входа
                    } catch (e: Exception) {
                        Toast.makeText(context, "Ошибка: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(55.dp),
            shape = RoundedCornerShape(13.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ColorFrame)
        ) {
            Text(
                text = "Зарегистрироваться",
                color = Color.White,
                style = TextStyle(
                    fontFamily = MyCustomFont,
                    fontSize = 15.sp)
            )
        }
    }
}