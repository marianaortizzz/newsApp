package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.componentes.Categories
import com.example.newsapp.componentes.NoticiaCard
import com.example.newsapp.componentes.SearchBar
import com.example.newsapp.componentes.UltimasNoticias
import com.example.newsapp.ui.theme.NewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NewsMainPage(innerPadding)
                }
            }
        }
    }
}
@Composable
fun NewsMainPage(external: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .fillMaxHeight()
            .padding(external)
    ) {
        SearchBar()
        Categories()
        //Ultimas noticias
        Text(text = "Ulitmas noticias",fontSize = 32.sp,
            fontWeight = FontWeight.Bold)
        val ultimasNoticias = listOf(
            Noticia("La guerra de aranceles entre CHina y E.U despega", "31-08-2025"),
            Noticia("Club Toluca vence al Atletico de San Luis en casa", "30-08-2025"),
            Noticia("Comienza La Liga Española con victori del Barcelona", "29-08-2025"),
            Noticia(titulo = "Universidad la Salle conmemeroa 25 años del MiM", "26-08-2025"))
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            items(ultimasNoticias) { noticia ->
                UltimasNoticias(noticia = noticia)
            }
        }
        //Alrededor del mundo
        Text(text = "Alrededor del mundo",fontSize = 32.sp,
            fontWeight = FontWeight.Bold)
        LazyVerticalGrid(
            columns = GridCells.Fixed(2)
        ) {
            items(ultimasNoticias){noticia ->
                NoticiaCard(noticia)

            }
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true,
    showSystemUi = true)
@Composable
fun GreetingPreview() {
    NewsAppTheme {
        NewsMainPage(external = PaddingValues(15.dp))
    }
}