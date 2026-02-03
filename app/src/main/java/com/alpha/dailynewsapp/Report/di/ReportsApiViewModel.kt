package com.alpha.dailynewsapp.Report.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository
import com.alpha.dailynewsapp.Home.domain.model.NewsItem
import com.alpha.dailynewsapp.Report.domain.repository.ReportApiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ReportsViewModel(
    private val repository: ReportApiRepository,
    private val prefRepository: PreferenceRepository   // NEW
) : ViewModel()
{

    private val _reports = MutableStateFlow<List<NewsItem>>(emptyList())
    val reports: StateFlow<List<NewsItem>> = _reports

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

    fun loadReports(initial: Boolean = false ,  search: String? = null) {

        if (_loading.value || _loadingMore.value || isLastPage) return

        if (initial) {
            offset = 0
            isLastPage = false
            currentSearch = search
        }

        viewModelScope.launch {

            val selectedSites = getSelectedSites()

            if (initial) _loading.value = true
            else _loadingMore.value = true

            repository.getReports(
                limit,
                offset,
                search = currentSearch,
                sites = selectedSites     // ⭐ NEW
            ).collect { result ->

                when (result) {

                    is APIResultHandler.Success -> {
                        val newItems = result.data.results

                        if (newItems.isEmpty()) {
                            isLastPage = true
                        } else {
                            offset += limit
                            _reports.value =
                                if (initial) newItems
                                else _reports.value + newItems
                        }
                    }

                    else -> Unit
                }
            }

            _loading.value = false
            _loadingMore.value = false
        }
    }

}

