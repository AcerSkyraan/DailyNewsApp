data class ArticleResponseSingle(
    val id: Int,
    val title: String,
    val authors: List<Author> = emptyList(),
    val url: String,
    val image_url: String?,
    val news_site: String,
    val summary: String?,
    val published_at: String,
    val updated_at: String,
    val featured: Boolean,
    val launches: List<LaunchReference> = emptyList(),
    val events: List<EventReference> = emptyList()
)

data class NewsResponseSingle(
    val id: Int,
    val title: String,
    val authors: List<Author> = emptyList(),
    val url: String,
    val image_url: String?,
    val newsSite: String,
    val summary: String?,
    val published_at: String,
    val updated_at: String,
    val featured: Boolean,
    val launches: List<LaunchReference> = emptyList(),
    val events: List<EventReference> = emptyList()
)

data class Author(val name: String, val socials: List<String>? = null)
data class LaunchReference(val launch_id: String, val provider: String)
data class EventReference(val event_id: String? = null)
