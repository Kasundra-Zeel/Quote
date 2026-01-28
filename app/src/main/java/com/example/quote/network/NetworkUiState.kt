package com.example.quote.network

sealed class NetworkUiState<T> {
    class LOADING<T> : NetworkUiState<T>()
    data class SUCCESS<T>(val data: T) : NetworkUiState<T>()
    data class ERROR<T>(val error: Any) : NetworkUiState<T>()
}