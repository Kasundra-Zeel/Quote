package com.example.quote.domain.repository

import com.example.quote.domain.models.quote.AllQuotes
import com.example.quote.domain.models.quote.Quote
import retrofit2.Response

interface QuoteRepository {

    suspend fun getAllQuote(): Response<AllQuotes>

    suspend fun getRandomQuote(): Response<Quote>

    suspend fun getSingleQuote(id: String) : Response<Quote>

}