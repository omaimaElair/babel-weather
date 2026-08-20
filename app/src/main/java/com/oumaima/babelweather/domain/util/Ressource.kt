package com.oumaima.babelweather.domain.util

sealed interface Resource<out T> {
    data class Success<out T>(val data: T) : Resource<T>
    object Error : Resource<Nothing>
}