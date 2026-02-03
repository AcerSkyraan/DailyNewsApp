package com.alpha.dailynewsapp.Articles.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.Articles.domain.model.Article
import com.alpha.dailynewsapp.Articles.domain.model.ArticleResponse
import com.alpha.dailynewsapp.Articles.domain.repository.ArticlesRepository
import com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

data class FetchArticlesUiState(
    val isLoading: Boolean = false,
    val data: List<ArticleResponse> = emptyList(),
    val error: String? = null
)

class ArticlesViewModel(
    private val repository: ArticlesRepository,
    private val prefRepository: PreferenceRepository   // NEW
) : ViewModel()
{

    private val _articles = MutableStateFlow<List<Article>>(emptyList())
    val articles: StateFlow<List<Article>> = _articles

    private suspend fun getSelectedSites(): List<String> {
        return prefRepository.getSavedSites()
    }


    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _loadingMore = MutableStateFlow(false)
    val loadingMore: StateFlow<Boolean> = _loadingMore

    private var offset = 0
    private val limit = 10
    private var isLastPage = false
    private var currentSearch: String? = null

    fun loadArticles(
        initial: Boolean = false,
        search: String? = null
    ) {
        if (_loading.value || _loadingMore.value || isLastPage) return

        if (initial) {
            offset = 0
            isLastPage = false
            currentSearch = search
        }

        viewModelScope.launch {

            val selectedSites = getSelectedSites()   // ⭐ NEW

            if (initial) _loading.value = true
            else _loadingMore.value = true

            repository.getArticles(
                limit,
                offset,
                currentSearch,
                selectedSites       // ⭐ NEW
            ).collect { result ->

                when (result) {
                    is APIResultHandler.Success -> {
                        val newItems = result.data.results

                        if (newItems.isEmpty()) {
                            isLastPage = true
                        } else {
                            offset += limit
                            _articles.value =
                                if (initial) newItems
                                else _articles.value + newItems
                        }
                    }

                    is APIResultHandler.Error -> { }

                    else -> Unit
                }
            }

            _loading.value = false
            _loadingMore.value = false
        }
    }



}

//
//class ArticlesViewModel(
//    private val repository: ArticlesRepository,
//    private val prefRepository: PreferenceRepository
//) : ViewModel() {
//
//    val articles = flow {
//        val sites = prefRepository.getSavedSites()
//        emitAll(repository.getArticlesPager(sites))
//    }.cachedIn(viewModelScope)
//
//}
