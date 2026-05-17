package com.example.catalogovideojuegos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.catalogovideojuegos.ui.theme.CatalogoVideojuegosTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            CatalogoVideojuegosTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    GameScreen()

                }
            }
        }
    }
}

data class Game(
    val titulo: String,
    val plataforma: String,
    val imagen: Int
)

val listaJuegos = listOf(

    Game("God of War", "PlayStation 5", R.drawable.gow),
    Game("Halo Infinite", "Xbox Series X", R.drawable.halo),
    Game("Minecraft", "Multiplataforma", R.drawable.minecraft),
    Game("Zelda TOTK", "Nintendo Switch", R.drawable.zelda),
    Game("EA FC 25", "PlayStation 5", R.drawable.fc25),
    Game("GTA V", "PC", R.drawable.gtav),
    Game("Resident Evil 4", "PlayStation 5", R.drawable.re4),
    Game("Fortnite", "Multiplataforma", R.drawable.fortnite),
    Game("Cyberpunk 2077", "PC", R.drawable.cyberpunk),
    Game("Mario Kart 8", "Nintendo Switch", R.drawable.mariokart)

)

@Composable
fun GameScreen() {

    Scaffold { paddingValues ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(12.dp),

            verticalArrangement = Arrangement.spacedBy(12.dp)

        ) {

            items(listaJuegos) { juego ->

                GameCard(juego)

            }
        }
    }
}

@Composable
fun GameCard(game: Game) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),

            verticalAlignment = Alignment.CenterVertically

        ) {

            Image(

                painter = painterResource(id = game.imagen),
                contentDescription = game.titulo,

                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(16.dp)),

                contentScale = ContentScale.Crop

            )

            Spacer(modifier = Modifier.size(16.dp))

            Column {

                Text(
                    text = game.titulo,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = game.plataforma,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}