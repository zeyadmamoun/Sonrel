package com.zeyadmamoun.sonrel.presentation.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope

actual open class BaseViewModel : ViewModel(){
    actual val scope: CoroutineScope
        get() = viewModelScope
}