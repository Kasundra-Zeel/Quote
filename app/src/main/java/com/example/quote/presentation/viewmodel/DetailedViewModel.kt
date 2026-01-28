package com.example.quote.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quote.domain.models.quote.Quote
import com.example.quote.domain.useCases.GetSingleQuoteUseCase
import com.example.quote.network.NetworkUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@HiltViewModel
class DetailedViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val singleQuoteUseCase: GetSingleQuoteUseCase
) : ViewModel() {

    var singleQuoteData = MutableStateFlow<NetworkUiState<Quote?>>(NetworkUiState.LOADING())

    init {
        getSingleQuote(savedStateHandle.get<String>("id") ?: "")
    }

    private fun getSingleQuote(id: String) {
        singleQuoteData.tryEmit(NetworkUiState.LOADING())
        singleQuoteUseCase(id).onEach {
            singleQuoteData.tryEmit(NetworkUiState.SUCCESS(it))
        }.launchIn(viewModelScope)
    }

}