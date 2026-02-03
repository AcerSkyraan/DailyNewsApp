package com.alpha.dailynewsapp.Details.domain.repository

import ArticleResponseSingle
import NewsResponseSingle
import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.Details.data.ArticlesDetailsApi
import com.alpha.dailynewsapp.Details.data.BlogsDetailsApi
import com.alpha.dailynewsapp.Details.data.ReportDetailsApi
import com.alpha.dailynewsapp.Report.data.ReportsApi


// ArticlesRepository.kt
class ArticlesDetailsRepository(private val api: ArticlesDetailsApi) {
    suspend fun getArticle(id: String): APIResultHandler<ArticleResponseSingle> {
        return try {
            val response = api.getArticle(id)
            APIResultHandler.Success(response)
        } catch (e: Exception) {
            APIResultHandler.Error(e.message ?: "")
        }
    }
}

// BlogApiRepository.kt
class BlogApiDetailsRepository(private val api: BlogsDetailsApi) {
    suspend fun getBlog(id: String): APIResultHandler<NewsResponseSingle> {
        return try {
            val response = api.getBlog(id)
            APIResultHandler.Success(response)
        } catch (e: Exception) {
            APIResultHandler.Error(e.message ?: "")
        }
    }
}

// ReportApiRepository.kt
class ReportApiDetailsRepository(private val api: ReportDetailsApi) {
    suspend fun getReport(id: String): APIResultHandler<NewsResponseSingle> {
        return try {
            val response = api.getReport(id)
            APIResultHandler.Success(response)
        } catch (e: Exception) {
            APIResultHandler.Error(e.message ?:"")
        }
    }
}
