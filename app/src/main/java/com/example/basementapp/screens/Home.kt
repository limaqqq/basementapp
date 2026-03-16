package com.example.basementapp.screens

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basementapp.R
import com.example.basementapp.ui.theme.ColorButton
import com.example.basementapp.ui.theme.ColorText
import com.example.basementapp.ui.theme.MyCustomFont

@Composable
fun Home() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 5.dp),
            contentAlignment = Alignment.Center,
        ) {
            Button(
                onClick = {},
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ColorButton.copy(alpha = 0.1f)
                ),

            ) {
                Text(
                    text = "ВЫБРАТЬ КАТЕГОРИЮ",
                    color = Color.White,
                    style = TextStyle(
                        fontFamily = MyCustomFont,
                        fontWeight = FontWeight.Medium,
                    )
                )
            }
        }




        Spacer(modifier = Modifier.height(40.dp))
        ClothingItemRow(imageRes = R.drawable.kurtka)
        ClothingItemRow(imageRes = R.drawable.dzinsi)
        ClothingItemRow(imageRes = R.drawable.vans)
        Spacer(modifier = Modifier.weight(1f))

//        Box(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(bottom = 20.dp),
//            contentAlignment = Alignment.Center,
//        ) {
//            Button(
//                onClick = {},
//                shape = RoundedCornerShape(10.dp),
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = ColorButton.copy(alpha = 0.1f)
//                ),
//
//            ) {
//                Text(
//                    text = "ВЫБРАТЬ КАТЕГОРИЮ",
//                    style = TextStyle(
//                        fontFamily = MyCustomFont,
//                        fontWeight = FontWeight.Medium
//                    )
//                )
//            }
//        }
    }
}



@Composable

fun ClothingItemRow(imageRes: Int) {

    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Card (
            modifier = Modifier
                .height(170.dp)
                .width(140.dp)
                .size(170.dp),
                    colors = CardDefaults.cardColors(
                    containerColor = ColorButton.copy(alpha = 0.05f)
                    )
        ) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = "Сама вещь",
                    modifier = Modifier.size(130.dp)
                )
            }
        }

        Button(
            onClick = {
                Toast.makeText(context, "Скоро сделаем", Toast.LENGTH_SHORT).show()
            },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ColorButton.copy(alpha = 0.1f),
                contentColor = Color.White
            ),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = "Сменить",
                style = TextStyle(
                    fontFamily = MyCustomFont,
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp
                )
            )
        }
    }
}