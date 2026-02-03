package com.alpha.dailynewsapp.Articles.domain.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.Articles.data.ArticlesInterface
import com.alpha.dailynewsapp.Articles.domain.model.ArticleResponse
import com.alpha.dailynewsapp.Database.AppDatabase
import com.alpha.dailynewsapp.offlineViewTryout.ArticleRemoteMediator
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import okhttp3.RequestBody
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import kotlin.coroutines.cancellation.CancellationException

class ArticlesRepository(
    private val api: ArticlesInterface
    ,    private val db: AppDatabase

)
{


    // offline caching using paging 3
    @OptIn(ExperimentalPagingApi::class)
    fun getArticlesPager(list: List<String>): Flow<PagingData<ArticleEntity>> {
        return Pager(
            config = PagingConfig(pageSize = 10),
            remoteMediator = ArticleRemoteMediator(api, db),
            pagingSourceFactory = { db.articleDao().pagingSource() }
        ).flow
    }


    fun getArticles(
        limit: Int,
        offset: Int,
        search: String? = null,
        sites: List<String> = emptyList()
    ): Flow<APIResultHandler<ArticleResponse>> = flow {

        emit(APIResultHandler.Loading)

        val response = api.getArticles(
            limit = limit,
            offset = offset,
            search = search,
            newsSites = sites.takeIf { it.isNotEmpty() }?.joinToString(",")
        )

        emit(APIResultHandler.Success(response))

    }.catch { e ->
        if (e is CancellationException) throw e

        val error = when (e) {
            is HttpException -> "Server error"
            is UnknownHostException -> "No internet connection"
            is SocketTimeoutException -> "Request timeout"
            is IOException -> "Network error"
            else -> "Something went wrong"
        }

        emit(APIResultHandler.Error(error, e))
    }

}
