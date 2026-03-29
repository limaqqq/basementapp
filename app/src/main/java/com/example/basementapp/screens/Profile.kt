package com.example.basementapp.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import com.example.basementapp.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.UriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.basementapp.ui.theme.ColorText
import com.example.basementapp.ui.theme.Cvetpoiska
import com.example.basementapp.ui.theme.MyCustomFont
import com.example.basementapp.ui.theme.Spisokizbrannogo
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.launch


@Composable

fun profile(
    supabase: SupabaseClient,
    navController: NavHostController
){

    val uriHandler = LocalUriHandler.current  //открытие ссылки браузера

    val scope = rememberCoroutineScope()

    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }  //хранит ссылку на фото

        //лаунчер открывает выбор к фото и ждет пока пользователь выберет его
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        // Когда фото выбрано сохраняет его адрес в переменную
        selectedImageUri = uri
    }

    var promocode = remember { mutableStateOf("") }



    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
         {

             AvatarImage(
                 photoUri = selectedImageUri,
                 onAvatarClick = {
                     // При клике запускаем лаунчер выбора только фото
                     launcher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                 }
             )


           Card (
               modifier = Modifier
                   .height(150.dp)
                   .padding(10.dp)
                   .fillMaxWidth(),
               shape = RoundedCornerShape(19.dp),
               colors = CardDefaults.cardColors(
                   containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
               )
           ){
               Row(
                   modifier = Modifier
                       .fillMaxWidth()
                       .padding(10.dp),
                   horizontalArrangement = Arrangement.SpaceBetween,
                   verticalAlignment = Alignment.CenterVertically
               ){
                   Column(
                       modifier = Modifier
                           .weight(1f)
                   ) {
                       Text(
                           "Подписка\nBASEMENT+\nне активна",
                           color = Color.White,
                           style = TextStyle(
                               fontFamily = MyCustomFont,
                               fontWeight = FontWeight.Normal,
                               fontSize = 15.sp
                           )
                       )

                       Spacer(
                           modifier = Modifier
                               .height(8.dp)
                       )

                       TextButton(
                           onClick = {
                               uriHandler.openUri("https://project23149433.tilda.ws")
                           }
                       ) {
                             Text(
                                 "Подключить",
                                 modifier = Modifier,
                                 color = ColorText,
                                 style = TextStyle
                                     (
                                     fontFamily = MyCustomFont,
                                     fontWeight = FontWeight.Medium,
                                     fontSize = 15.sp
                                 )
                             )
                       }
                   }

                   Icon(
                       painterResource(R.drawable.premiumicon),
                       contentDescription = null,
                       modifier = Modifier,
                       tint = Color.Unspecified
                   )
               }
           }

             Card (
                 modifier = Modifier
                     .height(80.dp)
                     .padding(10.dp)
                     .fillMaxWidth(),
                 shape = RoundedCornerShape(19.dp),
                 colors = CardDefaults.cardColors(
                     containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
                 )
             ){
                 TextButton(
                     onClick = {
                         uriHandler.openUri("https://telegra.ph/Polzovatelskoe-soglashenie-03-15-16")
                     }
                 ) {
                     Text(
                         "Пользовательское соглашение",
                         modifier = Modifier
                             .padding(top = 10.dp),
                         color = Color.White,
                         style = TextStyle
                             (
                             fontFamily = MyCustomFont,
                             fontWeight = FontWeight.Normal,
                             fontSize = 15.sp,
                             textAlign = TextAlign.Center,
                         ),
                     )
                 }
             }

             Card (
                 modifier = Modifier
                     .height(80.dp)
                     .padding(10.dp)
                     .fillMaxWidth(),
                 shape = RoundedCornerShape(19.dp),
                 colors = CardDefaults.cardColors(
                     containerColor = Spisokizbrannogo.copy(alpha = 0.4f)
                 )
             ){
                 BasicTextField(
                     value = promocode.value,
                     onValueChange = { promocode.value = it },
                     modifier = Modifier
                         .weight(1f),
                     textStyle = TextStyle(
                         fontFamily = MyCustomFont,
                         fontWeight = FontWeight.Medium,
                         color = Color.White,
                         fontSize = 19.sp,
                         textAlign = TextAlign.Center
                     ),
                     singleLine = true,
                     decorationBox = { innerTextField ->
                         Box(
                             modifier = Modifier
                                 .fillMaxWidth(),
                             contentAlignment = Alignment.Center
                         ) {
                             if (promocode.value.isEmpty()) {
                                 Text(
                                     text = "Ввести промокод",
                                     style = TextStyle(
                                         fontFamily = MyCustomFont,
                                         fontWeight = FontWeight.Normal,
                                         color = Cvetpoiska,
                                         fontSize = 19.sp,
                                         textAlign = TextAlign.Center
                                     )
                                 )
                             }
                             innerTextField()
                         }
                     }
                 )
             }

             Spacer(
                 modifier = Modifier
                 .weight(1f)
             )

             TextButton(
                 onClick = {
                     scope.launch {
                         try {
                             supabase.auth.signOut()
                             // После выхода возвращаемся на экран авторизации и чистим историю
                             navController.navigate("auth") {
                                 popUpTo(0) { inclusive = true }
                             }
                         } catch (e: Exception) {
                             // Обработка ошибки выхода (если нужно)
                         }
                     }
                 },
                 modifier = Modifier.padding(bottom = 20.dp)
             ) {
                 Text(
                     "Выйти из аккаунта",
                     color = Color.Red.copy(alpha = 0.8f),
                     style = TextStyle(
                         fontFamily = MyCustomFont,
                         fontWeight = FontWeight.Medium,
                         fontSize = 13.sp)
                 )
             }
        }
    }

@Composable
fun AvatarImage(photoUri: Uri?, onAvatarClick: () -> Unit) {
    Image(
        painter = if (photoUri != null) {
            rememberAsyncImagePainter(photoUri) // Библиотека Coil
        } else {
            painterResource(id = R.drawable.profileicon)
        },
        contentDescription = "Аватарка",
        modifier = Modifier
            .size(100.dp)
            .clip(CircleShape)
            .border(2.dp, Color.Gray, CircleShape)
            .clickable { onAvatarClick() },
        contentScale = ContentScale.Crop // Чтобы фото заполнило круг без искажений
    )
}


