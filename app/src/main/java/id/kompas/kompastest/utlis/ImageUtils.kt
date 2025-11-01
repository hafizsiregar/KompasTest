package id.kompas.kompastest.utlis

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import java.io.IOException

fun Context.loadImageFromAssets(fileName: String): Bitmap? {
    return try {
        assets.open(fileName).use { inputStream ->
            BitmapFactory.decodeStream(inputStream)
        }
    } catch (e: IOException) {
        e.printStackTrace()
        null
    }
}

@Composable
fun rememberAssetBitmap(fileName: String): Bitmap? {
    val context = LocalContext.current
    return context.loadImageFromAssets(fileName)
}

