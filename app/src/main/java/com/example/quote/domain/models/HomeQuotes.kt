package com.example.quote.domain.models

import com.example.quote.domain.models.quote.Quote

data class HomeQuotes(
    val randomQuote: Quote? = null,
    val allQuotes: List<Quote>? = null
)
