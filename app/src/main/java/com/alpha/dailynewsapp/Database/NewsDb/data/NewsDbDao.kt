package com.alpha.dailynewsapp.Database.NewsDb.data


import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedItemDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: SavedItem)

    @Delete
    suspend fun delete(item: SavedItem)

    @Query("SELECT * FROM saved_items WHERE type = :type ORDER BY id DESC")
    fun getSavedItemsByType(type: String): Flow<List<SavedItem>>

    @Query("SELECT * FROM saved_items ORDER BY id DESC")
    fun getAllSavedItems(): Flow<List<SavedItem>>

    // ✅ New function to check if an item is saved
    @Query("SELECT EXISTS(SELECT 1 FROM saved_items WHERE id = :itemId)")
    fun isSaved(itemId: Int): Flow<Boolean>
}
