package com.zeyadmamoun.sonrel.domain.utils

sealed interface Resource<out T> {
    data object Loading: Resource<Nothing>
    data class Success<out T>(val data: T): Resource<T>
    data class Failure(val message: String): Resource<Nothing>
}