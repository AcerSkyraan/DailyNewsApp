package com.alpha.dailynewsapp.Database.NewsDb.di

import com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem
import com.alpha.dailynewsapp.Database.NewsDb.domain.SavedRepository


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

import kotlinx.coroutines.flow.map
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

data class SavedUiState(
    val items: List<SavedItem> = emptyList(),
    val isLoading: Boolean = false
)

/*

class SavedViewModel1(private val repository: SavedRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(SavedUiState())
    val uiState: StateFlow<SavedUiState> = _uiState

    fun loadSaved(type: String? = null) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.getSavedItems(type).collect { items ->
                _uiState.update { it.copy(items = items, isLoading = false) }
            }
        }
    }

    fun toggleSave(item: SavedItem) {
        viewModelScope.launch {
            val saved = repository.isItemSaved(item.id).first()
            if (saved) repository.removeItem(item)
            else repository.saveItem(item)
        }
    }

    // ✅ Now correctly exposes Flow<Boolean> for composables
    fun isItemSaved(itemId: Int): Flow<Boolean> {
        return repository.isItemSaved(itemId)
    }
}
*/


class SavedViewModel(private val repository: SavedRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(SavedUiState())
    val uiState: StateFlow<SavedUiState> = _uiState

    private var _searchQuery = ""
    private var collectJob: Job? = null

    fun loadSaved(type: String? = null) {
        // Cancel any previous collection before starting a new one
        collectJob?.cancel()
        collectJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.getSavedItems(type)
                .map { items ->
                    val query = _searchQuery.trim().lowercase()
                    if (query.isEmpty()) items
                    else items.filter { item ->
                        item.title.lowercase().contains(query) ||
                                item.summary?.lowercase()?.contains(query) == true
                    }
                }
                .collect { items ->
                    _uiState.update { it.copy(items = items, isLoading = false) }
                }
        }
    }

    fun updateSearch(query: String, type: String? = null) {
        _searchQuery = query
        loadSaved(type)  // restarts collection with new query
    }

    fun toggleSave(item: SavedItem) {
        viewModelScope.launch {
            val saved = repository.isItemSaved(item.id).first()
            if (saved) repository.removeItem(item)
            else repository.saveItem(item)
        }
    }

    fun isItemSaved(itemId: Int): Flow<Boolean> {
        return repository.isItemSaved(itemId)
    }
}
