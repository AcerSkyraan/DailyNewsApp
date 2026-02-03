package com.alpha.dailynewsapp.offlineViewTryout.OVDb

import androidx.room.Entity
import androidx.room.PrimaryKey

/// offline caching using paging 3
@Entity(tableName = "articles")
data class ArticleEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val summary: String,
    val imageUrl: String?,
    val newsSite: String,
    val publishedAt: String
)

@Entity(tableName = "remote_keys")
data class RemoteKey(
    @PrimaryKey val articleId: Int,
    val nextOffset: Int?
)

