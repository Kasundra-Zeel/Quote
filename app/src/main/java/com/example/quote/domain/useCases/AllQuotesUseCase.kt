package com.example.quote.domain.useCases

import com.example.quote.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AllQuotesUseCase @Inject constructor(
    private val quoteRepository: QuoteRepository
) {

    operator fun invoke() = flow {
        quoteRepository.getAllQuote().let {
            if (it.isSuccessful) emit(it.body()?.quotes)
        }
    }

}