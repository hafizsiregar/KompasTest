package id.kompas.kompastest.utlis

import android.content.Context
import android.content.Intent
import java.security.MessageDigest

fun String.md5(): String = MessageDigest.getInstance("MD5")
    .digest(toByteArray()).joinToString("") { "%02x".format(it) }

fun Context.shareText(text: String) {
    val i = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"; putExtra(Intent.EXTRA_TEXT, text)
    }
    startActivity(Intent.createChooser(i, "Bagikan"))
}
