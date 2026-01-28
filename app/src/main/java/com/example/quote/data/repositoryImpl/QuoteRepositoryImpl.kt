package com.example.quote.data.repositoryImpl

import com.example.quote.data.remote.ApiInterface
import com.example.quote.domain.models.quote.AllQuotes
import com.example.quote.domain.models.quote.Quote
import com.example.quote.domain.repository.QuoteRepository
import retrofit2.Response
import javax.inject.Inject

class QuoteRepositoryImpl @Inject constructor(
    private val apiInterface: ApiInterface
) : QuoteRepository {

    override suspend fun getAllQuote(): Response<AllQuotes> {
        return apiInterface.getAllQuotes()
    }

    override suspend fun getRandomQuote(): Response<Quote> {
        return apiInterface.getRandomQuote()
    }

    override suspend fun getSingleQuote(id: String): Response<Quote> {
        return apiInterface.getStringQuotes(id = id)
    }

}