package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.components.SearchBar

@Composable
fun FilteredQuoteList(
    quotes: List<Quote>,
    modifier: Modifier = Modifier
) {
    var query by rememberSaveable { mutableStateOf("") }

    val filteredQuotes = quotes

    LazyColumn(modifier = modifier) {

        item {
            SearchBar(
                query = query,
                hint = "Buscar cita o autor...",
                onQueryCharge = { newQuery -> query = newQuery }
            )
        }
    }

}

@Preview
@Composable
private fun FilteredQuoteListPreview() {

}