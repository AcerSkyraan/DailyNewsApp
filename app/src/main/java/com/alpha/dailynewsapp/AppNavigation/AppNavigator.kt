package com.alpha.dailynewsapp.AppNavigation

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.alpha.dailynewsapp.DbNews.ui.SavedItemsScreen
import com.alpha.dailynewsapp.Details.ui.DetailsScreen
import com.alpha.dailynewsapp.Home.ui.ViewAllScreen
import com.alpha.dailynewsapp.MainScreen.ui.MainScreen
import com.alpha.dailynewsapp.PreferencesInfo.ui.NewsPreferencesScreen
import org.koin.compose.koinInject

@Composable
fun AppNavigatorHost() {



    val navigator = remember {
        AppNavigator().apply {
            backStack.clear()
            backStack.add(Screen.MainScreen)
        }
    }

    Box()
    {
        CompositionLocalProvider(LocalNavigator provides navigator) {

            NavDisplay(
                backStack = navigator.backStack,

                onBack = {
                    navigator.pop()
                },

                transitionSpec = {
                    slideInHorizontally(
                        initialOffsetX = { it }
                    ) togetherWith
                            slideOutHorizontally(
                                targetOffsetX = { -it }
                            )
                },

                popTransitionSpec = {
                    slideInHorizontally(
                        initialOffsetX = { -it }
                    ) togetherWith
                            slideOutHorizontally(
                                targetOffsetX = { it }
                            )
                },

                entryProvider = entryProvider {
//                    entry<Screen.SplashScreen> { SplashScreen() }
                    entry<Screen.MainScreen> { MainScreen() }
                    entry<Screen.ViewAllScreen> { ViewAllScreen() }
                    entry<Screen.NewsPreferencesScreen> { NewsPreferencesScreen() }
                    entry<Screen.SavedItemsScreen> { SavedItemsScreen() }
                    entry<Screen.DetailsScreen> { screen ->
                        DetailsScreen(
                            ids = screen.ids,
                            types = screen.types,
                            startIndex = screen.startIndex,
                            navKey = java.util.UUID.randomUUID().toString()
                        )
                    }
                }
            )
        }

//        GlobalSnackbarHost()
    }



}