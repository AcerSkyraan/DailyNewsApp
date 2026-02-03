package com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository

import com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceDao
import com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceEntity

class PreferenceRepository(
    private val dao: NewsPreferenceDao
) {

    suspend fun saveSites(sites: List<String>) {
        dao.savePreference(
            NewsPreferenceEntity(
                sites = sites.joinToString(",")
            )
        )
    }

    suspend fun getSavedSites(): List<String> {
        return dao.getPreference()
            ?.sites
            ?.split(",")
            ?.filter { it.isNotBlank() }
            ?: emptyList()
    }
}

