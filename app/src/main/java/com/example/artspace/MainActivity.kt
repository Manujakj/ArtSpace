package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ArtSpaceScreen()
                }
            }
        }
    }
}

/* -----------------------------
   DATA CLASS
------------------------------ */
data class Artwork(
    val imageRes: Int,
    val title: String,
    val artist: String
)

/* -----------------------------
   ART LIST
------------------------------ */
val artworkList = listOf(
    Artwork(R.drawable.art1, "Sunset View", "Rachana (2024)"),
    Artwork(R.drawable.art2, "Mountain Nature", "Rachana (2023)"),
    Artwork(R.drawable.art3, "Blue Ocean", "Rachana (2022)")
)

/* -----------------------------
   MAIN SCREEN
------------------------------ */
@Composable
fun ArtSpaceScreen() {

    var index by remember { mutableIntStateOf(0) }
    val artwork = artworkList[index]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = artwork.imageRes),
            contentDescription = artwork.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = artwork.title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = artwork.artist,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row {

            Button(onClick = {
                index = if (index == 0) artworkList.lastIndex else index - 1
            }) {
                Text("Previous")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(onClick = {
                index = (index + 1) % artworkList.size
            }) {
                Text("Next")
            }
        }
    }
}