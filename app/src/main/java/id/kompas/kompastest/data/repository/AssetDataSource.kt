package id.kompas.kompastest.data.repository

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import id.kompas.kompastest.data.model.AdsBanner
import id.kompas.kompastest.data.model.ArticlesPayload
import id.kompas.kompastest.data.model.BreakingNews
import id.kompas.kompastest.data.model.HotTopics
import id.kompas.kompastest.data.model.IframeCampaign
import id.kompas.kompastest.data.model.Kabinet
import id.kompas.kompastest.data.model.LiveReport
import id.kompas.kompastest.data.model.PonAceh
import kotlinx.serialization.json.Json
import javax.inject.Inject

class AssetDataSource @Inject constructor(
    @ApplicationContext private val ctx: Context
) {
    private val json = Json { ignoreUnknownKeys = true }
    private fun read(name: String) = ctx.assets.open(name).bufferedReader().use { it.readText() }

    suspend fun ads() = json.decodeFromString<AdsBanner>(read("ads banner.json"))
    suspend fun iframe() = json.decodeFromString<IframeCampaign>(read("iframe_campaign.json"))
    suspend fun breaking() = json.decodeFromString<BreakingNews>(read("breaking_news.json"))
    suspend fun hot() = json.decodeFromString<HotTopics>(read("hot_topics.json"))
    suspend fun kabinet() = json.decodeFromString<Kabinet>(read("kabinet.json"))
    suspend fun live() = json.decodeFromString<LiveReport>(read("live_report.json"))
    suspend fun pon() = json.decodeFromString<PonAceh>(read("pon_aceh_sumut.json"))
    suspend fun articles() = json.decodeFromString<ArticlesPayload>(read("articles.json"))
}
