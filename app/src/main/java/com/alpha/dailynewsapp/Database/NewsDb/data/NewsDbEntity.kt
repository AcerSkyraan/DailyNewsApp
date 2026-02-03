package com.alpha.dailynewsapp.Database.NewsDb.data


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_items")
data class SavedItem(
    @PrimaryKey val id: Int,
    val type: String, // "ARTICLE", "BLOG", "REPORT"
    val title: String,
    val summary: String?,
    val imageUrl: String?,
    val url: String
)
