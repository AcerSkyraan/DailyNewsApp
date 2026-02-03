package com.alpha.dailynewsapp.Database.ChannelPrefs.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository
import com.alpha.dailynewsapp.PreferencesInfo.domain.repository.InfoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class InfoUiState(
    val allSites: List<String> = emptyList(),
    val filteredSites: List<String> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val selectedSites: List<String> = emptyList(),
    val error: String? = null
)

class InfoViewModel(
    private val repository: InfoRepository,
    private val prefRepository: PreferenceRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(InfoUiState())
    val uiState: StateFlow<InfoUiState> = _uiState

    // ---------- LOAD API + DB ----------
    fun loadInfo() {
        viewModelScope.launch {

            _uiState.update { it.copy(isLoading = true, error = null) }

            val savedSites = prefRepository.getSavedSites()

            when (val result = repository.getPrefsInfo()) {

                is APIResultHandler.Success -> {
                    val sites = result.data.news_sites

                    _uiState.update {
                        it.copy(
                            allSites = sites,
                            filteredSites = sites,
                            selectedSites = savedSites, // preload from DB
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

                else -> {}
            }
        }
    }

    // ---------- TOGGLE SELECTION ----------
    fun onSiteToggle(site: String) {
        _uiState.update { state ->

            val newList =
                if (state.selectedSites.contains(site))
                    state.selectedSites - site
                else
                    state.selectedSites + site

            state.copy(selectedSites = newList)
        }
    }

    // ---------- SAVE TO DB ----------
    fun onConfirmClick() {
        viewModelScope.launch {
            prefRepository.saveSites(_uiState.value.selectedSites)
        }
    }

    // ---------- SEARCH ----------
    fun onSearch(query: String) {
        _uiState.update { state ->

            val filtered =
                if (query.isBlank()) state.allSites
                else state.allSites.filter {
                    it.contains(query, ignoreCase = true)
                }

            state.copy(
                searchQuery = query,
                filteredSites = filtered
            )
        }
    }
}
