package com.example.quote.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quote.domain.models.HomeQuotes
import com.example.quote.domain.useCases.AllQuotesUseCase
import com.example.quote.domain.useCases.RandomQuoteUseCase
import com.example.quote.network.NetworkUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val allQuotesUseCase: AllQuotesUseCase,
    private val randomQuoteUseCase: RandomQuoteUseCase
) : ViewModel() {

    private val _quoteData =
        MutableStateFlow<NetworkUiState<HomeQuotes>>(NetworkUiState.LOADING())
    val quoteData = _quoteData

    init {
        getQuotes()
    }

    private fun getQuotes() {

        combine(
            allQuotesUseCase(),
            randomQuoteUseCase()
        ) { quoteList, randomQuote ->
            HomeQuotes(randomQuote, quoteList)
        }
            .onStart {
                _quoteData.emit(NetworkUiState.LOADING())
            }
            .catch { e ->
                _quoteData.emit(
                    NetworkUiState.ERROR(e.message ?: "Something went wrong")
                )
            }
            .onEach { homeQuotes ->
                _quoteData.emit(NetworkUiState.SUCCESS(homeQuotes))
            }
            .launchIn(viewModelScope)

    }
}
