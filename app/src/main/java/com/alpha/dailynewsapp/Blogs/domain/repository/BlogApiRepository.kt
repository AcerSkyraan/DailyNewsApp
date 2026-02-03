package com.alpha.dailynewsapp.Blogs.domain.repository

import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.Articles.data.ArticlesInterface
import com.alpha.dailynewsapp.Blogs.data.BlogApi
import com.alpha.dailynewsapp.Home.domain.model.NewsResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import kotlin.coroutines.cancellation.CancellationException

class BlogApiRepository(
    private val api: BlogApi
)
{

    fun getBlogs(
        limit: Int,
        offset: Int,
        search: String? = null,
        sites: List<String> = emptyList()
    ): Flow<APIResultHandler<NewsResponse>> = flow {

        emit(APIResultHandler.Loading)

        val response = api.getBlogs(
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