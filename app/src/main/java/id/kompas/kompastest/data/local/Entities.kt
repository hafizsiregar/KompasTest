package id.kompas.kompastest.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class ArticleBookmark(
    @PrimaryKey val id: String,
    val title: String,
    val description: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)