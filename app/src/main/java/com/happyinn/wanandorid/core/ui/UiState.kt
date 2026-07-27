package com.happyinn.wanandorid.core.ui

import android.content.Intent

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Content<T>(val data: T?) : UiState<T>
    data object Empty : UiState<Nothing>
    data class Error(val message: String , val canRetry: Boolean) : UiState<Nothing>
    data object Navigation : UiState<Nothing>
}
