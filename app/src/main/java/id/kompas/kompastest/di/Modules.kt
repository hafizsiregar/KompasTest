package id.kompas.kompastest.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import id.kompas.kompastest.data.local.AppDatabase
import id.kompas.kompastest.data.local.BookmarkDao
import id.kompas.kompastest.data.repository.AssetDataSource
import id.kompas.kompastest.data.repository.NewsRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object Modules {
    @Provides
    @Singleton
    fun db(@ApplicationContext c: Context) =
        Room.databaseBuilder(c, AppDatabase::class.java, "kompas.db").build()
    @Provides fun dao(db: AppDatabase) = db.bookmarkDao()
    @Provides @Singleton fun jsonDS(@ApplicationContext c: Context) = AssetDataSource(c)
    @Provides @Singleton fun repo(ds: AssetDataSource, dao: BookmarkDao) = NewsRepository(ds, dao)
}
