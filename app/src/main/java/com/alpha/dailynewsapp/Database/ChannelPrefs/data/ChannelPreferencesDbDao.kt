package com.alpha.dailynewsapp.Database.ChannelPrefs.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface NewsPreferenceDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePreference(pref: NewsPreferenceEntity)

    @Query("SELECT * FROM news_preferences WHERE id = 0")
    suspend fun getPreference(): NewsPreferenceEntity?

    @Query("DELETE FROM news_preferences")
    suspend fun clearPreference()
}
