package com.example.basementapp.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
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
import androidx.navigation.NavHostController
import com.example.basementapp.ui.theme.MyCustomFont

@Composable
fun Authorization(navController: NavHostController, Authorization: MutableState<Boolean>) {

    val login = remember { mutableStateOf(TextFieldValue("")) }
    val password = remember { mutableStateOf(TextFieldValue("")) }

    val savedlogin = "basement@mail.ru"
    val savedpassword = "basement"

    val context = LocalContext.current

    val gradientBackground = Brush.verticalGradient(
        colors = listOf<Color>(
            ColorBackgroundDark,
            Vtoroicvet
        )
    )

     val uriHandler = LocalUriHandler.current



        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
//            containerColor = Color.Transparent
//        containerColor = ColorBackgroundDark
//            .background(color = ColorBackgroundDark)
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .background(gradientBackground),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .padding(bottom = 10.dp),
                    contentAlignment = Alignment.BottomEnd
                ) {
                    Card(
                        modifier = Modifier,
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
//
//
//                Text(
//                    "User",
//                    fontSize = 18.sp,
//                    color = if (login.value.text == savedlogin && password.value.text == savedpassword){
//                        ColorFrame}
//                    else {
//                        Color.White
//                    }
//                )
                }
                Card(
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .padding(top = 32.dp),
                    shape = RoundedCornerShape(15.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = ColorButton.copy(alpha = 0.2f)
                    )

                ) {
                    Column(
                        modifier = Modifier
                            .padding(20.dp)
                    ) {
                        Text(
                            text = "Авторизация",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp),
                            color = ColorText,
                            textAlign = TextAlign.Center,
                                    style = TextStyle
                                    (
                                            fontFamily = MyCustomFont,
                            fontWeight = FontWeight.Medium,
                            fontSize = 25.sp
                        )
                        )

                        TextField(
                            value = login.value,
                            onValueChange = { login.value = it },
                            placeholder = { Text("Номер/Почта", color = Color.Gray,  style = TextStyle
                                (
                                fontFamily = MyCustomFont,
                                fontWeight = FontWeight.Normal,
                                fontSize = 15.sp
                            )) },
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
                            value = password.value,
                            onValueChange = { password.value = it },
                            placeholder = { Text("Пароль",
                                color = Color.Gray,
                                style = TextStyle
                                    (
                                fontFamily = MyCustomFont,
                                fontWeight = FontWeight.Normal,
                                fontSize = 15.sp
                                            )
                            )
                                          },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = ColorFrame,
                                unfocusedIndicatorColor = Color.Gray,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,

                            )
                        )

                        Button(
                            onClick = {
                                if (login.value.text == savedlogin && password.value.text == savedpassword) {
                                    Authorization.value = true
                                    navController.navigate("main"){
                                        popUpTo("auth") { inclusive = true }
                                    }
                                } else {
                                    Toast.makeText(context, "Неверный логин или пароль", Toast.LENGTH_SHORT).show()
                                }
                            },
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .fillMaxWidth(0.6f)
                                .height(55.dp)
                                .padding(top = 10.dp),
                            shape = RoundedCornerShape(13.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (login.value.text == savedlogin && password.value.text == savedpassword)
                                    ColorFrame else ColorButton
                            )
                        ) {
                            Text(text = "Вход",
                                color = Color.White,
                                style = TextStyle(
                                    fontFamily = MyCustomFont,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 20.sp
                                )
                            )

                        }

                    }
                }

                IconButton(
                    onClick = {
                        uriHandler.openUri("https://google.com")
                    },
                    modifier = Modifier
                        .size(45.dp)
                        .padding(top = 13.dp)
                ) {
                    Icon(
                        painterResource(R.drawable.googleicon),
                        contentDescription = "Перейти в гугл",
                        modifier = Modifier
                            .size(45.dp),
                        tint = Color.Unspecified
                    )
                }

//            IconButton(
//                onClick = {
//                    // Здесь указываешь нужную ссылку
//                    uriHandler.openUri("https://google.com")
//                },
//                modifier = Modifier
//                    .align(Alignment.BottomCenter)
//                    .size(45.dp)
//                    .padding(top = 13.dp)
//            ) {
//                Icon(
//                    painterResource(R.drawable.googleicon),
//                    contentDescription = "Перейти в гугл",
//                    modifier = Modifier.size(45.dp),
//                    tint = Color.Unspecified
//                )
//        }
            }
        }

}