package id.kompas.kompastest.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import id.kompas.kompastest.presentation.components.ArticleRow
import id.kompas.kompastest.presentation.components.HeroArticle
import id.kompas.kompastest.presentation.components.SectionHeader
import id.kompas.kompastest.presentation.components.HotTopicCard
import id.kompas.kompastest.utlis.playSampleAudio
import id.kompas.kompastest.utlis.shareText

@Composable
fun HomeScreen(
    vm: HomeViewModel = hiltViewModel(),
    onOpenDetail: (String) -> Unit,
    onOpenUrl: (String) -> Unit,
) {
    val ctx = LocalContext.current
    when (val s = vm.state) {
        HomeState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        is HomeState.Error -> Text("Error: ${s.msg}")
        is HomeState.Success -> LazyColumn {
            item {
                val context = LocalContext.current
                val logoBitmap = remember {
                    try {
                        context.assets.open("logo_breaking_news.png").use { 
                            android.graphics.BitmapFactory.decodeStream(it)
                        }
                    } catch (e: Exception) {
                        null
                    }
                }
                
                Column {
                    if (logoBitmap != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                bitmap = logoBitmap.asImageBitmap(),
                                contentDescription = "Breaking News Logo",
                                modifier = Modifier
                                    .fillMaxWidth(0.3f)
                                    .height(50.dp),
                                contentScale = ContentScale.Fit
                            )
                        }
                    }
                    
                    HeroArticle(
                        title = s.data.breaking.headline,
                        description = s.data.breaking.subheadline,
                        isBookmarked = vm.isBookmarked(s.data.breaking.headline),
                        showBreakingLogo = false,
                        onClick = { onOpenDetail(s.data.breaking.headline) },
                        onShare = { ctx.shareText(s.data.breaking.headline) },
                        onBookmark = { vm.toggleBookmark(s.data.breaking.headline, s.data.breaking.subheadline) },
                        onAudio = { playSampleAudio(ctx) }
                    )
                }
            }
            
            items(s.data.breaking.articles) { it ->
                ArticleRow(
                    title = it.title, 
                    subtitle = it.published_time,
                    isBookmarked = vm.isBookmarked(it.title),
                    showThumbnail = true,
                    onClick = { onOpenDetail(it.title) },
                    onShare = { ctx.shareText(it.title) },
                    onBookmark = { vm.toggleBookmark(it.title, null) },
                    onAudio = { playSampleAudio(ctx) }
                )
            }
            
            item {
                Spacer(Modifier.height(16.dp))
                SectionHeader(
                    title = s.data.hot.section,
                    showAccentBar = true
                )
            }
            items(s.data.hot.topics) { t ->
                HotTopicCard(
                    title = t.title,
                    onClick = { onOpenDetail(t.title) }
                )
            }
            
            item {
                Spacer(Modifier.height(16.dp))
                SectionHeader(title = s.data.kabinet.section)
            }
            
            s.data.kabinet.articles.take(1).forEach { a ->
                item {
                    HeroArticle(
                        title = a.title,
                        description = a.description,
                        isBookmarked = vm.isBookmarked(a.title),
                        onClick = { onOpenDetail(a.title) },
                        onShare = { ctx.shareText(a.title) },
                        onBookmark = { vm.toggleBookmark(a.title, a.description) },
                        onAudio = { playSampleAudio(ctx) }
                    )
                }
            }
            
            items(s.data.kabinet.articles.drop(1)) { a ->
                ArticleRow(
                    title = a.title, 
                    subtitle = a.description,
                    isBookmarked = vm.isBookmarked(a.title),
                    showThumbnail = true,
                    onClick = { onOpenDetail(a.title) },
                    onShare = { ctx.shareText(a.title) },
                    onBookmark = { vm.toggleBookmark(a.title, a.description) },
                    onAudio = { playSampleAudio(ctx) }
                )
            }
            
            item {
                Spacer(Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onOpenUrl(s.data.ads.url) }
                ) {
                    val context = LocalContext.current
                    val bitmap = remember {
                        try {
                            context.assets.open("ads banner.png").use { 
                                android.graphics.BitmapFactory.decodeStream(it)
                            }
                        } catch (e: Exception) {
                            null
                        }
                    }
                    
                    if (bitmap != null) {
                        Image(
                            bitmap = bitmap.asImageBitmap(),
                            contentDescription = "Ads Banner",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Card(
                            modifier = Modifier.fillMaxWidth().height(140.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1565C0))
                        ) {
                            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text("Ads Banner", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
            
            item {
                Spacer(Modifier.height(16.dp))
                SectionHeader(title = "Berita Terkini")
            }
            
            s.data.articles.articles.take(1).forEach { a ->
                item {
                    HeroArticle(
                        title = a.title,
                        description = a.description,
                        isBookmarked = vm.isBookmarked(a.title),
                        onClick = { onOpenDetail(a.title) },
                        onShare = { ctx.shareText(a.title) },
                        onBookmark = { vm.toggleBookmark(a.title, a.description) },
                        onAudio = { playSampleAudio(ctx) }
                    )
                }
            }
            
            items(s.data.articles.articles.drop(1)) { a ->
                ArticleRow(
                    title = a.title, 
                    subtitle = a.description,
                    isBookmarked = vm.isBookmarked(a.title),
                    showThumbnail = true,
                    onClick = { onOpenDetail(a.title) },
                    onShare = { ctx.shareText(a.title) },
                    onBookmark = { vm.toggleBookmark(a.title, a.description) },
                    onAudio = { playSampleAudio(ctx) }
                )
            }
            
            item {
                Spacer(Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onOpenUrl(s.data.iframe.url) }
                ) {
                    val context = LocalContext.current
                    val bitmap = remember {
                        try {
                            context.assets.open("iframe_campaign.png").use { 
                                android.graphics.BitmapFactory.decodeStream(it)
                            }
                        } catch (e: Exception) {
                            null
                        }
                    }
                    
                    if (bitmap != null) {
                        Image(
                            bitmap = bitmap.asImageBitmap(),
                            contentDescription = "Campaign Banner",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        // Fallback
                        Card(
                            modifier = Modifier.fillMaxWidth().height(120.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0D47A1))
                        ) {
                            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text("Campaign Banner", color = Color.White, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
