package com.example.quote.presentation.screens.homeScreen

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.quote.domain.models.HomeQuotes
import com.example.quote.network.NetworkUiState
import com.example.quote.presentation.component.AppProgressBar
import com.example.quote.presentation.component.ToolBarComponent
import com.example.quote.presentation.screens.homeScreen.components.HomeBody
import com.example.quote.presentation.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    homeViewModel: HomeViewModel = hiltViewModel(),
    onClick: (id: String) -> Unit
) {

    val state = homeViewModel.quoteData.collectAsStateWithLifecycle().value

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            ToolBarComponent(
                modifier = modifier,
                title = "Home",
                onBackPress = {}
            )
        }
    ) { paddingValues ->

        Box(
            modifier = modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            when (state) {
                is NetworkUiState.LOADING -> {
                    AppProgressBar()
                }
                is NetworkUiState.SUCCESS<HomeQuotes> -> {
                    HomeBody(homeQuotes = state.data, onClick = onClick)
                }
                else -> Unit
            }

        }

    }

}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen{}
}