package com.alpha.dailynewsapp.Blogs.data

import com.alpha.dailynewsapp.Home.domain.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface BlogApi {

    @GET("blogs")
    suspend fun getBlogs(
        @Query("limit") limit: Int = 10,
        @Query("offset") offset: Int = 0,
        @Query("search") search: String? = null,
        @Query("news_site") newsSites: String? = null
    ): NewsResponse

}