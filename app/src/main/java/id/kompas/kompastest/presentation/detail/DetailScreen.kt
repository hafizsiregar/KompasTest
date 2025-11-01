package id.kompas.kompastest.presentation.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(title: String) {
    Scaffold(topBar = { TopAppBar(title = { Text("Detail") }) }) { p ->
        Column(Modifier.padding(p).padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.headlineSmall)
        }
    }
}
