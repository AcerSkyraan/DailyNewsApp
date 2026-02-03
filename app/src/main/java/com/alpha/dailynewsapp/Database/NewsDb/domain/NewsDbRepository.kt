package com.alpha.dailynewsapp.Database.NewsDb.domain


import com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem
import com.alpha.dailynewsapp.Database.NewsDb.data.SavedItemDao
import kotlinx.coroutines.flow.Flow

class SavedRepository(private val dao: SavedItemDao) {

    suspend fun saveItem(item: SavedItem) = dao.insert(item)

    suspend fun removeItem(item: SavedItem) = dao.delete(item)

    fun getSavedItems(type: String? = null): Flow<List<SavedItem>> {
        return if (type == null) dao.getAllSavedItems()
        else dao.getSavedItemsByType(type)
    }

    // ✅ Return Flow<Boolean> directly from DAO
    fun isItemSaved(id: Int): Flow<Boolean> = dao.isSaved(id)
}
