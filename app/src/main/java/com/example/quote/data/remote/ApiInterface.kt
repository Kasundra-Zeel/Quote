package com.example.quote.data.remote

import com.example.quote.domain.models.quote.AllQuotes
import com.example.quote.domain.models.quote.Quote
import com.example.quote.network.ALL_QUOTES
import com.example.quote.network.GET_SINGLE_QUOTE
import com.example.quote.network.RANDOM_QUOTE
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiInterface {

    @GET(ALL_QUOTES)
    suspend fun getAllQuotes(): Response<AllQuotes>

    @GET(RANDOM_QUOTE)
    suspend fun getRandomQuote(): Response<Quote>

    @GET(GET_SINGLE_QUOTE)
    suspend fun getStringQuotes(
        @Path("id") id: String
    ) : Response<Quote>

}