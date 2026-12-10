package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteListParameterProvider
import es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list.components.FilteredQuoteList
import es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list.components.QuotesTopAppBar
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteListScreen(
    quotes: List<Quote>,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = { QuotesTopAppBar() }
    ) {innerPadding ->
        FilteredQuoteList(
            modifier = Modifier.padding(innerPadding),
            quotes = quotes,
            isSearchBarVisible = false
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun QuoteListScreenPreview(
    @PreviewParameter(
        QuoteListParameterProvider::class
    ) quotes: List<Quote>
) {
    QuotesAppTheme(darkTheme = true) {
        QuoteListScreen(quotes)
    }
}