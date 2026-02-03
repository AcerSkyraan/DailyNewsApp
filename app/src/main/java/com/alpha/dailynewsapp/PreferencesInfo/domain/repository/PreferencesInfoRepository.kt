package com.alpha.dailynewsapp.PreferencesInfo.domain.repository

import ArticleResponseSingle
import com.alpha.dailynewsapp.APIResultHandler
import com.alpha.dailynewsapp.PreferencesInfo.data.InfoApi
import com.alpha.dailynewsapp.PreferencesInfo.domain.model.InfoResponse


class InfoRepository(
    private val api: InfoApi
) {

    suspend fun getPrefsInfo(): APIResultHandler<InfoResponse> {
        return try {
            val response = api.getInfo()
            APIResultHandler.Success(response)
        } catch (e: Exception) {
            APIResultHandler.Error(e.message ?: "")
        }
    }

}

