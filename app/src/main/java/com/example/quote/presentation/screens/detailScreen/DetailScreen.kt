package com.example.quote.presentation.screens.detailScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.quote.network.NetworkUiState
import com.example.quote.presentation.component.AppProgressBar
import com.example.quote.presentation.component.ToolBarComponent
import com.example.quote.presentation.screens.detailScreen.components.DetailedQuote
import com.example.quote.presentation.viewmodel.DetailedViewModel

@Composable
fun DetailScreen(
    detailedViewModel: DetailedViewModel = hiltViewModel(),
    onBackPress: () -> Unit
) {

    val state = detailedViewModel.singleQuoteData.collectAsStateWithLifecycle().value

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            ToolBarComponent(
                showBackButton = true,
                title = "Detail",
                onBackPress = onBackPress
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                is NetworkUiState.LOADING -> {
                    AppProgressBar()
                }

                is NetworkUiState.SUCCESS -> {
                    DetailedQuote(state.data)
                }

                else -> Unit
            }
        }
    }

}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun DetailScreenPreview() {
    DetailScreen {}
}