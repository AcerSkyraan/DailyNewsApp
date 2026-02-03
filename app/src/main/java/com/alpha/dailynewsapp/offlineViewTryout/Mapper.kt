package com.alpha.dailynewsapp.offlineViewTryout

import com.alpha.dailynewsapp.Articles.domain.model.Article
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity


/// offline caching using paging 3

/// API → Entity

fun Article.toEntity() = ArticleEntity(
    id = id,
    title = title,
    summary = summary,
    imageUrl = image_url,
    newsSite = news_site,
    publishedAt = published_at
)
