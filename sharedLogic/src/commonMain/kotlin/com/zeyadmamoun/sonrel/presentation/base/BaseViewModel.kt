package com.zeyadmamoun.sonrel.presentation.base

import kotlinx.coroutines.CoroutineScope

expect open class BaseViewModel() {

    val scope: CoroutineScope
}