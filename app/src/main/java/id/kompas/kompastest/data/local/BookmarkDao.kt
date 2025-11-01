package id.kompas.kompastest.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC") fun observe(): Flow<List<ArticleBookmark>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(b: ArticleBookmark)
    @Query("DELETE FROM bookmarks WHERE id=:id") suspend fun delete(id: String)
    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE id=:id)") suspend fun exists(id: String): Boolean
}
