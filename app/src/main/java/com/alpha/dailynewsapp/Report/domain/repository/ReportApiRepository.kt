package com.alpha.dailynewsapp.Report.domain.repository

import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.Home.domain.model.NewsResponse
import com.alpha.dailynewsapp.Report.data.ReportsApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import kotlin.coroutines.cancellation.CancellationException


class ReportApiRepository(
    private val api: ReportsApi
)
{

    fun getReports(
        limit: Int,
        offset: Int,
        search: String? = null,
        sites: List<String> = emptyList()
    ): Flow<APIResultHandler<NewsResponse>> = flow {

        emit(APIResultHandler.Loading)

        val response = api.getReports(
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