package id.kompas.kompastest.data.repository

import id.kompas.kompastest.data.local.ArticleBookmark
import id.kompas.kompastest.data.local.BookmarkDao
import id.kompas.kompastest.data.model.HomeAggregate
import id.kompas.kompastest.utlis.md5
import jakarta.inject.Inject
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow

class NewsRepository @Inject constructor(
    private val assets: AssetDataSource,
    private val dao: BookmarkDao
) {
    suspend fun home(): HomeAggregate = coroutineScope {
        val ads = async { assets.ads() }
        val iframe = async { assets.iframe() }
        val breaking = async { assets.breaking() }
        val hot = async { assets.hot() }
        val kabinet = async { assets.kabinet() }
        val live = async { assets.live() }
        val pon = async { assets.pon() }
        val articles = async { assets.articles() }
        HomeAggregate(ads.await(), iframe.await(), breaking.await(), hot.await(),
            kabinet.await(), live.await(), pon.await(), articles.await())
    }

    fun bookmarks(): Flow<List<ArticleBookmark>> = dao.observe()

    suspend fun toggleBookmark(title: String, desc: String?) {
        val id = title.md5()
        if (dao.exists(id)) dao.delete(id) else dao.upsert(ArticleBookmark(id, title, desc))
    }
    suspend fun isBookmarked(title: String) = dao.exists(title.md5())
}
