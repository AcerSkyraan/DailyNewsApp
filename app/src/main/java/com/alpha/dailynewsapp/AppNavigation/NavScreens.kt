package com.alpha.dailynewsapp.AppNavigation


import kotlinx.serialization.Serializable

import androidx.compose.runtime.*
import com.alpha.dailynewsapp.Home.di.HomeFeedItem


sealed interface Screen {

    @Serializable
    data object SplashScreen : Screen


    @Serializable
    data object MainScreen : Screen

    @Serializable
    data object ViewAllScreen : Screen

    @Serializable
    data object SavedItemsScreen : Screen

    @Serializable
    data object NewsPreferencesScreen : Screen


    @Serializable
    data class DetailsScreen(
        val ids: List<Int>,
        val types: List<HomeFeedItem.Type>,
        val startIndex: Int,
        val navKey: String = java.util.UUID.randomUUID().toString()
    ) : Screen



}

val LocalNavigator = staticCompositionLocalOf<AppNavigator> {
    error("Navigator not provided")
}










/////////////////////////////////////////