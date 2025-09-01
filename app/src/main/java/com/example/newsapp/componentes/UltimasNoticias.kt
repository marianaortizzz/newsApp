package com.example.newsapp.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.Noticia
import com.example.newsapp.ui.theme.morado


@Composable
fun UltimasNoticias(noticia: Noticia){
    Card(
        modifier = Modifier
            .height(200.dp)
            .width(250.dp)
            .padding(horizontal = 5.dp),
        colors = CardDefaults.cardColors(
            containerColor= morado
        )
    ){
        Column(
            modifier = Modifier
                .padding(5.dp)
                .padding(top = 50.dp)
        ){
            Text(
                text = noticia.titulo,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                color = Color.White
            )
            Text(
                text =  noticia.fecha,
                fontSize = 14.sp,
                color = Color.White
            )
        }
    }
}