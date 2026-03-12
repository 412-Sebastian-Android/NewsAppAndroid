package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.example.newsapp.components.FeaturedCard
import com.example.newsapp.components.SearchBar
import com.example.newsapp.components.TabsRow
import com.example.newsapp.components.WorldNewsCard
import com.example.newsapp.model.News
import com.example.newsapp.ui.theme.NewsAPPTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAPPTheme {
                NewsScreen()
            }
        }
    }
}

@Composable
fun NewsScreen() {
    val featuredNews = listOf(
        News(
            title = "El presidente de EE.UU. no muestra signos de arrepentimiento...", 
            isFeatured = true,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/a/ab/Trump_TACO_meme.jpg" // Trump Chicken
        ),
        News(
            title = "Bañarse en la piscina del desierto de Cleopatra", 
            isFeatured = true,
            imageUrl = "https://static.wikia.nocookie.net/amor-de-otro-mundo/images/b/b0/Cleopatra.png/revision/latest/thumbnail/width/360/height/360?cb=20221211124811&path-prefix=es" // Cleopatra
        )
    )

    val worldNews = listOf(
        News(
            title = "El presidente de EE.UU. no muestra signos de arrepentimiento...",
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSYqp3LLIV8iYNyoXvRcxuZI1G4wAe2VWbH_A&s"
        ),
        News(
            title = "Bañarse en la piscina del desierto de Cleopatra",
            imageUrl = "https://static.wikia.nocookie.net/amor-de-otro-mundo/images/b/b0/Cleopatra.png/revision/latest/thumbnail/width/360/height/360?cb=20221211124811&path-prefix=es"
        ),
        News(
            title = "Gigantes tecnológicos",
            imageUrl = "https://preview.redd.it/if-you-look-carefully-in-i-robot-you-can-see-that-will-v0-knm8ic7foevd1.jpeg?auto=webp&s=9258f46ecfce470886a12d26f48ac4d15d875344" // Sheinbaum Terminator
        ),
        News(
            title = "El rover de Marte envía",
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSCa_RoohqQ5-pUHhaPtShbqvSlxLVKTXeCBg&s" // Mars Rover
        )
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            SearchBar()
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            TabsRow()

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Ultimas noticias",
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(featuredNews) { news ->
                    FeaturedCard(news)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Alrededor del mundo",
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(worldNews) { news ->
                    WorldNewsCard(news)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NewsScreenPreview() {
    NewsAPPTheme {
        NewsScreen()
    }
}
