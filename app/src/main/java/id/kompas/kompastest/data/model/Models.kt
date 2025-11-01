package id.kompas.kompastest.data.model

import kotlinx.serialization.Serializable

@Serializable data class AdsBanner(val url: String)

@Serializable data class ArticlesPayload(val articles: List<ArticleItem>)
@Serializable data class ArticleItem(
    val title: String,
    val description: String? = null,
    val label: String? = null,
    val image_description: String? = null
)

@Serializable data class BreakingNews(
    val headline: String, val subheadline: String,
    val published_time: String, val articles: List<MiniItem>, val source: String
)
@Serializable data class MiniItem(val title: String, val published_time: String)

@Serializable data class HotTopics(val section: String, val topics: List<TopicItem>)
@Serializable data class TopicItem(val title: String, val image_description: String? = null)

@Serializable data class IframeCampaign(val url: String)

@Serializable data class Kabinet(val section: String, val articles: List<KabinetItem>)
@Serializable data class KabinetItem(
    val title: String, val description: String? = null,
    val image_description: String? = null, val media_count: Int? = null
)

@Serializable data class LiveReport(
    val report_type: String, val main_article: MainArticle,
    val related_articles: List<MiniItem>, val more_reports: MoreReports,
    val featured_articles: List<TitleOnly>
)
@Serializable data class MainArticle(val category: String, val title: String, val published_time: String)
@Serializable data class MoreReports(val label: String, val count: String)
@Serializable data class TitleOnly(val title: String)

@Serializable data class PonAceh(val section: String, val articles: List<ArticleItem>)

data class HomeAggregate(
    val ads: AdsBanner,
    val iframe: IframeCampaign,
    val breaking: BreakingNews,
    val hot: HotTopics,
    val kabinet: Kabinet,
    val live: LiveReport,
    val pon: PonAceh,
    val articles: ArticlesPayload
)

