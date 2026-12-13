package com.zeyadmamoun.sonrel.presentation.base

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel

actual open class BaseViewModel {
    actual val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    fun clear(){
        scope.cancel()
    }
}