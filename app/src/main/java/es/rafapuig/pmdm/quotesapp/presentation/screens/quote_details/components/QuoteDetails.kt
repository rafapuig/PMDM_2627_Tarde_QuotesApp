package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_details.components

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteDetails(modifier: Modifier = Modifier) {

}

@Preview
@Composable
private fun QuoteDetailsPreview(
    @PreviewParameter(QuoteParameterProvider::class, 1)
    quote: Quote
) {
    QuotesAppTheme() {
        Surface() {
            QuoteDetails()
        }
    }

}