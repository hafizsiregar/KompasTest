package id.kompas.kompastest

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import androidx.core.net.toUri
import id.kompas.kompastest.presentation.detail.DetailScreen
import id.kompas.kompastest.presentation.home.HomeScreen
import id.kompas.kompastest.utlis.stopAudio

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val nav = rememberNavController()
                NavHost(nav, startDestination = "home") {
                    composable("home") {
                        HomeScreen(
                            onOpenDetail = { t -> nav.navigate("detail/${Uri.encode(t)}") },
                            onOpenUrl = { url -> startActivity(
                                Intent(
                                    Intent.ACTION_VIEW,
                                    url.toUri()
                                )
                            ) }
                        )
                    }
                    composable("detail/{title}") {
                        val title = it.arguments?.getString("title")!!
                        DetailScreen(title)
                    }
                }
            }
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        stopAudio()
    }
}