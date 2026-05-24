package com.buildmitra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.buildmitra.ui.theme.BuildMitraTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BuildMitraTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BuildMitraApp()
                }
            }
        }
    }
}

@Composable
fun BuildMitraApp() {
    Text("Welcome to BuildMitra - Building Materials Estimator")
}

@Preview(showBackground = true)
@Composable
fun PreviewBuildMitraApp() {
    BuildMitraTheme {
        BuildMitraApp()
    }
}
