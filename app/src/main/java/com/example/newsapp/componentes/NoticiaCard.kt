package com.example.newsapp.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.Noticia

@Composable
fun NoticiaCard(noticia: Noticia){
    Card(
        modifier = Modifier
            .width(150.dp)
            .wrapContentHeight()
            .padding(10.dp), // La altura de la Card se ajustará al contenido
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        // Usamos un solo Box para apilar el espacio de la imagen y el texto
        Box(
            modifier = Modifier
                .fillMaxSize() // El Box toma todo el espacio de la Card
        ) {
            // Primer elemento: El espacio gris que simula la imagen
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp) // Altura para el espacio de la imagen
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(Color.Gray)
            )

            // Segundo elemento: El Box con el texto, posicionado con offset
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .align(Alignment.TopCenter) // Alinea el Box de texto arriba inicialmente
                    .offset(y = 75.dp) // Desplaza el Box de texto hacia abajo (160dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFD3D3D3)) // Fondo gris para el texto
                        .padding(16.dp)
                ) {
                    Text(
                        text = noticia.titulo,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        textAlign = TextAlign.Start
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NoticiaCardSinImagenPreview() {
    NoticiaCard(noticia = Noticia(titulo = "Hola esta es una noticia seria", fecha = "..."))
}