package com.example.basementapp.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import com.example.basementapp.ui.theme.Cvetpoiska
import com.example.basementapp.ui.theme.MyCustomFont
import com.example.basementapp.R
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.foundation.text.BasicTextField

@Composable
fun search() {
    val searchText = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 15.dp, horizontal = 16.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = ColorButton.copy(alpha = 0.15f)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicTextField(
                    value = searchText.value,
                    onValueChange = { searchText.value = it },
                    modifier = Modifier.weight(1f),
                    textStyle = TextStyle(
                        fontFamily = MyCustomFont,
                        fontWeight = FontWeight.Medium,
                        color = Color.White, // Цвет того, что пишет пользователь
                        fontSize = 19.sp
                    ),
                    singleLine = true,
                    decorationBox = { innerTextField ->
                        if (searchText.value.isEmpty()) {
                            Text(
                                text = "Найти",
                                style = TextStyle(
                                    fontFamily = MyCustomFont,
                                    fontWeight = FontWeight.Medium,
                                    color = Cvetpoiska,
                                    fontSize = 19.sp
                                )
                            )
                        }
                        innerTextField()
                    }
                )

                Icon(
                    painter = painterResource(R.drawable.fotooparat),
                    contentDescription = "Поиск по фото",
                    modifier = Modifier
                        .width(24.dp),
                    tint = Cvetpoiska
                )
            }
        }
    }
}