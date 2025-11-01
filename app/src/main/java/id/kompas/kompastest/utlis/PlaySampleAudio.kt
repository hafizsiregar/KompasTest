package id.kompas.kompastest.utlis

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

private var globalPlayer: ExoPlayer? = null

@Composable
fun rememberPlayer(context: Context) = remember {
    ExoPlayer.Builder(context).build()
}

fun playSampleAudio(ctx: Context) {
    val url = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"
    
    try {
        globalPlayer?.let {
            if (it.isPlaying) {
                it.stop()
            }
            it.release()
        }
        
        globalPlayer = ExoPlayer.Builder(ctx).build().apply {
            val item = MediaItem.fromUri(url)
            setMediaItem(item)
            prepare()
            play()
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

fun stopAudio() {
    globalPlayer?.let {
        if (it.isPlaying) {
            it.stop()
        }
        it.release()
        globalPlayer = null
    }
}