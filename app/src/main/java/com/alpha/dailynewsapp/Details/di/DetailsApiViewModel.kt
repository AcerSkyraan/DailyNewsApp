package com.alpha.dailynewsapp.Details.di

import ArticleResponseSingle
import NewsResponseSingle
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.Details.domain.repository.ArticlesDetailsRepository
import com.alpha.dailynewsapp.Details.domain.repository.BlogApiDetailsRepository
import com.alpha.dailynewsapp.Details.domain.repository.ReportApiDetailsRepository
import com.alpha.dailynewsapp.Home.di.HomeFeedItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch




data class DetailsUiState(
    val isLoading: Boolean = false,
    val pages: Map<Int, HomeFeedItem.Details> = emptyMap(),
    // ✅ Per-page errors: key = page index, value = error message
    val pageErrors: Map<Int, String> = emptyMap(),
    val error: String? = null   // kept for backward-compat; mirrors latest pageErrors entry
)


class DetailsViewModel(
    private val articlesRepo: ArticlesDetailsRepository,
    private val blogsRepo: BlogApiDetailsRepository,
    private val reportsRepo: ReportApiDetailsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailsUiState())
    val uiState: StateFlow<DetailsUiState> = _uiState

    // ── Backing list kept in sync with pages map for quick index access ──
    private val _pages = mutableStateListOf<HomeFeedItem.Details?>()
    val pages: List<HomeFeedItem.Details?> get() = _pages

    /**
     * Reset everything and pre-allocate null slots.
     * Called once per fresh DetailsScreen instance (guaranteed by navKey).
     */
    fun initPages(count: Int) {
        _pages.clear()
        repeat(count) { _pages.add(null) }
        // ✅ Wipe previous state so stale data from an old navigation never leaks through
        _uiState.value = DetailsUiState()
    }

    fun loadPage(
        index: Int,
        type: HomeFeedItem.Type,
        id: String
    ) {
        // Already successfully loaded → skip
        if (_uiState.value.pages.containsKey(index)) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val result = try {
                when (type) {
                    HomeFeedItem.Type.ARTICLE -> articlesRepo.getArticle(id)
                    HomeFeedItem.Type.BLOG    -> blogsRepo.getBlog(id)
                    HomeFeedItem.Type.REPORT  -> reportsRepo.getReport(id)
                }
            } catch (e: Exception) {
                val msg = e.message ?: "Network error"
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = msg,
                    pageErrors = _uiState.value.pageErrors + (index to msg)
                )
                return@launch
            }

            val details = when (result) {
                is APIResultHandler.Success<*> -> {
                    when (type) {
                        HomeFeedItem.Type.ARTICLE -> {
                            val a = result.data as ArticleResponseSingle
                            HomeFeedItem.Details(
                                id = a.id.toString(),
                                title = a.title,
                                summary = a.summary,
                                imageUrl = a.image_url,
                                url = a.url
                            )
                        }
                        HomeFeedItem.Type.BLOG,
                        HomeFeedItem.Type.REPORT -> {
                            val n = result.data as NewsResponseSingle
                            HomeFeedItem.Details(
                                id = n.id.toString(),
                                title = n.title,
                                summary = n.summary,
                                imageUrl = n.image_url,
                                url = n.url
                            )
                        }
                    }
                }
                else -> null
            }

            if (details != null) {
                // ✅ Success: store page, clear any previous error for this index
                _pages[index] = details
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    pages = _uiState.value.pages + (index to details),
                    pageErrors = _uiState.value.pageErrors - index   // clear error on success
                )
            } else {
                val msg = "Failed to load"
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = msg,
                    pageErrors = _uiState.value.pageErrors + (index to msg)
                )
            }
        }
    }
}
