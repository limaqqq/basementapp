package com.example.basementapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basementapp.ui.theme.ColorButton
import com.example.basementapp.ui.theme.MyCustomFont
import com.example.basementapp.ui.theme.Spisokizbrannogo
import com.example.basementapp.R


@Composable
fun izbrannoe() {
Column(
    modifier = Modifier
        .padding(
            vertical = 15.dp
        )
        .fillMaxSize(),
    horizontalAlignment = Alignment.CenterHorizontally
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = ColorButton.copy(alpha = 0.1f)
        )
    )
    {
        Text(
            text = "Избранное",
            color = Color.White,
            style = TextStyle(
                fontFamily = MyCustomFont,
                fontWeight = FontWeight.Medium,
                fontSize = 20.sp
            ),
            modifier = Modifier
                .padding(20.dp)
            )

        LazyRow(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ){
            item {
                Card(
                    modifier = Modifier
                        .width(140.dp)
                        .padding(10.dp)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(19.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(R.drawable.kurtka),
                            contentDescription = null,
                            modifier = Modifier,
                            tint = Color.Unspecified

                        )
                    }
                }
            }
            item {
                Card(
                    modifier = Modifier
                        .width(140.dp)
                        .padding(10.dp)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(19.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(15.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(R.drawable.vans),
                            contentDescription = null,
                            modifier = Modifier,
                            tint = Color.Unspecified

                        )
                    }

                }
            }
            item {
                Card(
                    modifier = Modifier
                        .width(140.dp)
                        .padding(10.dp)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(19.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(15.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(R.drawable.dzinsi),
                            contentDescription = null,
                            modifier = Modifier,
                            tint = Color.Unspecified

                        )
                    }
                }
            }
            item {
                Card(
                    modifier = Modifier
                        .width(140.dp)
                        .padding(10.dp)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(19.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(15.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(R.drawable.kurtkaerd),
                            contentDescription = null,
                            modifier = Modifier,
                            tint = Color.Unspecified

                        )
                    }
                }
            }
        }

    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp) // Высота всей большой карточки
            .padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = ColorButton.copy(alpha = 0.1f)
        )
    )
    {
        Text(
            text = "Добавленные",
            color = Color.White,
            style = TextStyle(
                fontFamily = MyCustomFont,
                fontWeight = FontWeight.Medium,
                fontSize = 20.sp
            ),
            modifier = Modifier
                .padding(20.dp)
        )


        LazyRow(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ){
            item {
                Card(
                    modifier = Modifier
                        .width(140.dp)
                        .padding(10.dp)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(19.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(R.drawable.kurtka),
                            contentDescription = null,
                            modifier = Modifier,
                            tint = Color.Unspecified

                        )
                    }
                }
            }
            item {
                Card(
                    modifier = Modifier
                        .width(140.dp)
                        .padding(10.dp)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(19.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(15.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(R.drawable.vans),
                            contentDescription = null,
                            modifier = Modifier,
                            tint = Color.Unspecified

                        )
                    }

                }
            }
            item {
                Card(
                    modifier = Modifier
                        .width(140.dp)
                        .padding(10.dp)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(19.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(15.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(R.drawable.dzinsi),
                            contentDescription = null,
                            modifier = Modifier,
                            tint = Color.Unspecified

                        )
                    }
                }
            }
            item {
                Card(
                    modifier = Modifier
                        .width(140.dp)
                        .padding(10.dp)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(19.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(15.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(R.drawable.kurtkaerd),
                            contentDescription = null,
                            modifier = Modifier,
                            tint = Color.Unspecified

                        )
                    }
                }
            }
        }

    }
}
}

