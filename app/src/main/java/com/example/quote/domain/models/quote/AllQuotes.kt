package com.example.quote.domain.models.quote

import com.google.gson.annotations.SerializedName

data class AllQuotes(
    @SerializedName("quotes")
    val quotes: List<Quote>? = null
)