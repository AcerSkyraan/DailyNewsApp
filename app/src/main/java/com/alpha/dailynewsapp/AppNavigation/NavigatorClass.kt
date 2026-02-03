package com.alpha.dailynewsapp.AppNavigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

enum class NavDirection {
    Forward, Back
}

class AppNavigator {

    val backStack = mutableStateListOf<Screen>()
    var navDirection by mutableStateOf(NavDirection.Forward)
        private set

    fun navigate(screen: Screen) {
        navDirection = NavDirection.Forward
        backStack.add(screen)
    }

    fun pop(): Boolean {
        return if (backStack.size > 1) {
            navDirection = NavDirection.Back
            backStack.removeAt(backStack.lastIndex)
            true
        } else {
            false
        }
    }

    val currentScreen: Screen
        get() = backStack.last()
}