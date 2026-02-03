package com.alpha.dailynewsapp.PreferencesInfo.data

import com.alpha.dailynewsapp.PreferencesInfo.domain.model.InfoResponse
import retrofit2.http.GET

interface InfoApi {

    @GET("info/")
    suspend fun getInfo(): InfoResponse
}
