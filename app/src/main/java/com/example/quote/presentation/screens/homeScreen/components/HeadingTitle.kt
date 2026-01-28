package com.example.quote.presentation.screens.homeScreen.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HeadingTitle(
    modifier: Modifier = Modifier,
    title: String
) {

    Text(
        text = title,
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp, horizontal = 10.dp),
        fontSize = 16.sp,
        fontWeight = FontWeight.W800,
        fontStyle = FontStyle.Italic
    )

}

@Preview(showBackground = true)
@Composable
fun HeadingTitlePreview() {
    HeadingTitle(title = "Random Quote")
}