package com.example.google_first_sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.google_first_sample.ui.theme.Google_first_sampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Google_first_sampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   JetpackComposeTutorial(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun JetpackComposeTutorial(modifier: Modifier = Modifier){
    val image = painterResource(R.drawable.jetpack_compose_tutorial_image)
    Column (modifier = modifier){
        Image(painter = image, contentDescription = null)
        JetpackComposeTutorialText()
    }
}

@Composable
fun JetpackComposeTutorialText(modifier: Modifier = Modifier) {
        Text(
            text = stringResource(R.string.jetpack_compose_tutorial),
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = stringResource(R.string.jetpack_compose_text_p1),
            fontSize = 16.sp,
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(16.dp).background(color = Color.Cyan)

        )
        Text(
            text = stringResource(R.string.jetpack_compose_text_p2),
            fontSize = 16.sp,
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(16.dp)
        )

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Google_first_sampleTheme {
        JetpackComposeTutorial(modifier = Modifier)
    }
}