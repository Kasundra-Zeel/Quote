package com.example.quote.presentation.screens.homeScreen.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.quote.domain.models.quote.Quote

@Composable
fun RandomQuotesItem(quote: Quote) {
    QuoteItem(
        quote = quote,
        bgColor = Color.DarkGray,
        textColor = Color.White
    )
}

@Preview(showBackground = true)
@Composable
private fun RandomQuotesItemPreview() {
    RandomQuotesItem(Quote())
}