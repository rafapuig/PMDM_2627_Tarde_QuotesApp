package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list.components.QuotesTopAppBar
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteListScreen(
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = { QuotesTopAppBar() }
    ) { }

}

@Preview(showSystemUi = true)
@Composable
private fun QuoteListScreenPreview() {
    QuotesAppTheme(darkTheme = true) {
        QuoteListScreen()
    }
}