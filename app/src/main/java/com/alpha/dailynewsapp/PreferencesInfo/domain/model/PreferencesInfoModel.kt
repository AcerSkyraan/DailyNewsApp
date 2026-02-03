package com.alpha.dailynewsapp.PreferencesInfo.domain.model

data class InfoResponse(
    val version: String,
    val news_sites: List<String>
)
