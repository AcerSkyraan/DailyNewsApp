package com.alpha.dailynewsapp.Home.di

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.Articles.domain.model.Article
import com.alpha.dailynewsapp.Articles.domain.model.ArticleResponse
import com.alpha.dailynewsapp.Articles.domain.repository.ArticlesRepository
import com.alpha.dailynewsapp.Blogs.domain.repository.BlogApiRepository
import com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository
import com.alpha.dailynewsapp.Home.domain.model.NewsItem
import com.alpha.dailynewsapp.Home.domain.model.NewsResponse
import com.alpha.dailynewsapp.Report.domain.repository.ReportApiRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


sealed class HomeFeedItem {
    data class ArticleItem(val article: Article) : HomeFeedItem()
    data class BlogItem(val blog: NewsItem) : HomeFeedItem()
    data class ReportItem(val report: NewsItem) : HomeFeedItem()

    data class Details(
        val id: String,
        val title: String,
        val summary: String?,
        val imageUrl: String?,
        val url: String
    )

    enum class Type { ARTICLE, BLOG, REPORT }

}

data class HomeUiState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val isPaginating: Boolean = false,

    val carouselItems: List<HomeFeedItem> = emptyList(),
    val recommendations: List<HomeFeedItem> = emptyList(),

    val searchQuery: String? = null,
    val error: String? = null,
    val endReached: Boolean = false
)


private fun mapToHomeFeed(
    articles: List<Article>,
    blogs: List<NewsItem>,
    reports: List<NewsItem>
): List<HomeFeedItem> {
    return buildList {
        articles.forEach { add(HomeFeedItem.ArticleItem(it)) }
        blogs.forEach { add(HomeFeedItem.BlogItem(it)) }
        reports.forEach { add(HomeFeedItem.ReportItem(it)) }
    }.shuffled()
}


class HomeViewModel(
    private val articlesRepo: ArticlesRepository,
    private val blogsRepo: BlogApiRepository,
    private val reportsRepo: ReportApiRepository,
    private val prefRepository: PreferenceRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState


    private suspend fun getSelectedSites(): List<String> {
        return prefRepository.getSavedSites() // returns List<String>
    }


    private var articleOffset = 0
    private var blogOffset = 0
    private var reportOffset = 0

    private val homePageSize = 5
    private val paginationSize = 3



    fun loadHome(
        isViewAll: Boolean = false,
        search: String? = null,
        loadMore: Boolean = false,
        isRefresh: Boolean = false
    ) {
        if (loadMore && _uiState.value.isPaginating) return

        viewModelScope.launch {

            when {
                loadMore -> _uiState.update { it.copy(isPaginating = true) }

                isRefresh -> {
                    articleOffset = 0
                    blogOffset = 0
                    reportOffset = 0
                    _uiState.update { it.copy(isRefreshing = true, error = null) }
                }

                else -> {
                    articleOffset = 0
                    blogOffset = 0
                    reportOffset = 0
                    _uiState.value = HomeUiState(
                        isLoading = true,
                        searchQuery = search
                    )
                }
            }

            try {
                coroutineScope {

                    val selectedSites = getSelectedSites()   // ⭐ NEW
                    val limit = if (isViewAll) paginationSize else homePageSize

                    val articles = async {
                        articlesRepo.getArticles(
                            limit,
                            articleOffset,
                            search,
                            selectedSites       // ⭐ NEW
                        ).first { it !is APIResultHandler.Loading }
                    }

                    val blogs = async {
                        blogsRepo.getBlogs(
                            limit,
                            blogOffset,
                            search,
                            selectedSites       // ⭐ NEW
                        ).first { it !is APIResultHandler.Loading }
                    }

                    val reports = async {
                        reportsRepo.getReports(
                            limit,
                            reportOffset,
                            search,
                            selectedSites       // ⭐ NEW
                        ).first { it !is APIResultHandler.Loading }
                    }

                    val merged = mapToHomeFeed(
                        articles = (articles.await() as? APIResultHandler.Success<ArticleResponse>)
                            ?.data?.results.orEmpty(),
                        blogs = (blogs.await() as? APIResultHandler.Success<NewsResponse>)
                            ?.data?.results.orEmpty(),
                        reports = (reports.await() as? APIResultHandler.Success<NewsResponse>)
                            ?.data?.results.orEmpty()
                    )

                    _uiState.update {
                        if (!isViewAll) {
                            it.copy(
                                isLoading = false,
                                isRefreshing = false,
                                carouselItems = merged.take(5),
                                recommendations = merged.drop(5).take(10)
                            )
                        } else {
                            it.copy(
                                isLoading = false,
                                isRefreshing = false,
                                isPaginating = false,
                                recommendations =
                                    if (loadMore) it.recommendations + merged else merged,
                                endReached = merged.isEmpty()
                            )
                        }
                    }

                    articleOffset += limit
                    blogOffset += limit
                    reportOffset += limit
                }

            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isRefreshing = false,
                        isPaginating = false,
                        error = e.message
                    )
                }
            }
        }
    }

}