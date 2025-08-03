package com.example.google_first_sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.google_first_sample.ui.theme.Google_first_sampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Google_first_sampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ComposeQuadrants(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ComposeQuadrants(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(modifier = Modifier
            .weight(1f)
            .background(color = Color.Cyan)
            .fillMaxWidth()) {
            Quadrant(text = "Text composable", subtext = "Displays text and follows the recommended Material Design guidelines.", color = Color.Cyan, modifier = Modifier.weight(1f))
            Quadrant(text = "Image composable", subtext = "Creates a composable that lays out and draws a given Painter class object.", color = Color.Magenta, modifier = Modifier.weight(1f))

        }
        Row(modifier = Modifier
            .weight(1f)
            .background(color = Color.Cyan)
            .fillMaxWidth()) {
            Quadrant(text = "Row composable", subtext = "A layout composable that places its children in a horizontal sequence.", color = Color.Gray, modifier = Modifier.weight(1f))
            Quadrant(text = "Column composable", subtext = "A layout composable that places its children in a vertical sequence.", color = Color.Red, modifier = Modifier.weight(1f))
        }
    }


}

@Composable
fun Quadrant(text: String,subtext: String, color: Color, modifier: Modifier) {
    Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier
        .background(color = color)
        .fillMaxWidth()
        .fillMaxHeight().padding(16.dp)) {
        Text(text = text, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.padding(8.dp))
        Text(text = subtext, textAlign = TextAlign.Justify, modifier = Modifier.padding(8.dp))
    }

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Google_first_sampleTheme {
        ComposeQuadrants()
    }
}