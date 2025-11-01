package id.kompas.kompastest.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [ArticleBookmark::class], version = 1)
abstract class AppDatabase : RoomDatabase() { abstract fun bookmarkDao(): BookmarkDao }