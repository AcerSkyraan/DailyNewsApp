package com.alpha.dailynewsapp.PreferencesInfo.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.PreferencesInfo.domain.repository.InfoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/*
data class InfoUiState(
    val allSites: List<String> = emptyList(),
    val filteredSites: List<String> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val selectedSite: String? = null,
    val error: String? = null
)



class InfoViewModel(
    private val repository: InfoRepository
) : ViewModel()
{

    private val _uiState = MutableStateFlow(InfoUiState())
    val uiState: StateFlow<InfoUiState> = _uiState

    fun onSiteSelected(site: String) {
        _uiState.update {
            it.copy(selectedSite = site)
        }
    }



     fun loadInfo() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            when (val result = repository.getPrefsInfo()) {

                is APIResultHandler.Loading -> {
                    _uiState.update {
                        it.copy(
                            isLoading = true,
                        )
                    }
                }

                is APIResultHandler.Success -> {
                    val sites = result.data.news_sites

                    _uiState.update {
                        it.copy(
                            allSites = sites,
                            filteredSites = sites,
                            isLoading = false
                        )
                    }
                }

                is APIResultHandler.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            }
        }
    }

    fun onSearch(query: String) {
        _uiState.update { state ->
            val filtered = if (query.isBlank()) {
                state.allSites
            } else {
                state.allSites.filter {
                    it.contains(query, ignoreCase = true)
                }
            }

            state.copy(
                searchQuery = query,
                filteredSites = filtered
            )
        }
    }
}
*/

