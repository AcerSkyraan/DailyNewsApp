package com.alpha.dailynewsapp.Details.data


import ArticleResponseSingle
import NewsResponseSingle
import retrofit2.http.GET
import retrofit2.http.Path

// Articles API
interface ArticlesDetailsApi {
    @GET("articles/{id}/")
    suspend fun getArticle(@Path("id") id: String): ArticleResponseSingle
}

// Blogs API
interface BlogsDetailsApi {
    @GET("blogs/{id}/")
    suspend fun getBlog(@Path("id") id: String): NewsResponseSingle
}

// Reports API
interface ReportDetailsApi {
    @GET("reports/{id}/")
    suspend fun getReport(@Path("id") id: String): NewsResponseSingle
}
