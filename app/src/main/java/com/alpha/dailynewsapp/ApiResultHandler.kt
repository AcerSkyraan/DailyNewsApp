package com.alpha.dailynewsapp

sealed class APIResultHandler <out T> {

    data class Success<out T>(val data: T) : APIResultHandler<T>()
    data class Error(val message: String, val exception: Throwable? = null): APIResultHandler<Nothing>()
    object Loading : APIResultHandler<Nothing>()
}
