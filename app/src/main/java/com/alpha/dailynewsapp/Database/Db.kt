package com.alpha.dailynewsapp.Database


import androidx.room.Database
import androidx.room.RoomDatabase
import com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceDao
import com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceEntity
import com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem
import com.alpha.dailynewsapp.Database.NewsDb.data.SavedItemDao
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleDao
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.RemoteKey
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.RemoteKeyDao

@Database(
    entities = [SavedItem::class , NewsPreferenceEntity::class , ArticleEntity::class , RemoteKey::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun savedItemDao(): SavedItemDao
    abstract fun newsPreferenceDao(): NewsPreferenceDao


    /// offline caching using paging 3
    abstract fun articleDao(): ArticleDao
    abstract fun remoteKeyDao(): RemoteKeyDao
}
