package com.alpha.dailynewsapp.Articles.data

import com.alpha.dailynewsapp.Articles.domain.model.ArticleResponse
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Query

interface ArticlesInterface {

    @GET("articles")
    suspend fun getArticles(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int,
        @Query("search") search: String? = null,
        @Query("news_site") newsSites: String? = null
    ): ArticleResponse


}
