package com.alpha.dailynewsapp.Blogs.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.Articles.domain.repository.ArticlesRepository
import com.alpha.dailynewsapp.Blogs.domain.repository.BlogApiRepository
import com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository
import com.alpha.dailynewsapp.Home.domain.model.NewsItem
import com.alpha.dailynewsapp.Home.domain.model.NewsResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class FetchBlogUiState(
    val isLoading: Boolean = false,
    val data: List<NewsResponse> = emptyList(),
    val error: String? = null
)

class BlogApiViewModel(
    private val repository: BlogApiRepository,
    private val prefRepository: PreferenceRepository   // NEW

) : ViewModel() {

    private val _blogs = MutableStateFlow<List<NewsItem>>(emptyList())
    val blogs: StateFlow<List<NewsItem>> = _blogs


    private suspend fun getSelectedSites(): List<String> {
        return prefRepository.getSavedSites()
    }


    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading


    private val _loadingMore = MutableStateFlow(false)
    val loadingMore: StateFlow<Boolean> = _loadingMore

    private var currentSearch: String? = null


    private var offset = 0
    private val limit = 10
    private var isLastPage = false

    fun loadBlogs(
        initial: Boolean = false,
        search: String? = null
    ) {

        if (_loading.value || _loadingMore.value) return

        if (initial) {
            offset = 0
            isLastPage = false
            currentSearch = search   // ALWAYS UPDATE
            _blogs.value = emptyList()
        }

        if (isLastPage) return

        viewModelScope.launch {

            val selectedSites = getSelectedSites()

            if (initial) _loading.value = true
            else _loadingMore.value = true

            repository.getBlogs(
                limit = limit,
                offset = offset,
                search = currentSearch,
                sites = selectedSites
            ).collect { result ->

                when (result) {

                    is APIResultHandler.Success -> {
                        val newItems = result.data.results

                        if (newItems.isEmpty()) {
                            isLastPage = true
                        } else {
                            offset += limit
                            _blogs.value =
                                if (initial) newItems
                                else _blogs.value + newItems
                        }
                    }

                    is APIResultHandler.Error -> {
                        isLastPage = true
                    }

                    else -> Unit
                }
            }

            _loading.value = false
            _loadingMore.value = false
        }
    }


}

