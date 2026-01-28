package com.example.quote.domain.models.quote

import com.google.gson.annotations.SerializedName

data class Quote(
    @SerializedName("author")
    val author: String? = null,
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("quote")
    val quote: String? = null
)