package com.alpha.dailynewsapp.Report.data

import com.alpha.dailynewsapp.Home.domain.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ReportsApi {
    @GET("reports")
    suspend fun getReports(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int,
        @Query("search") search: String? = null,
        @Query("news_site") newsSites: String? = null
    ): NewsResponse
}
