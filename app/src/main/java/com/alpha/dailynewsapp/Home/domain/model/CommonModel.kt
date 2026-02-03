package com.alpha.dailynewsapp.Home.domain.model




data class NewsResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<NewsItem>
)

data class NewsItem(
    val id: Int,
    val title: String,
    val summary: String,
    val image_url: String?,
    val news_site: String,
    val published_at: String,
    val url: String
)




data class LaunchResponse(
    val count: Int,
    val results: List<Launch>
)

data class Launch(
    val id: String,
    val name: String,
    val status: LaunchStatus,
    val net: String
)

data class LaunchStatus(
    val name: String
)


data class EventResponse(
    val count: Int,
    val results: List<Event>
)

data class Event(
    val id: Int,
    val name: String,
    val description: String?,
    val date: String?
)
