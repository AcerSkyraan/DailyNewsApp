package com.alpha.dailynewsapp.Database.ChannelPrefs.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "news_preferences")
data class NewsPreferenceEntity(
    @PrimaryKey val id: Int = 0,
    val sites: String // "cnn,bbc,spacex"
)

