package es.rafapuig.pmdm.quotesapp.data

import androidx.compose.runtime.mutableStateListOf
import es.rafapuig.pmdm.quotesapp.domain.model.Quote

object QuoteManager {

    val quotes = mutableStateListOf(
        *QuoteProvider.programmingQuotes.toTypedArray()
    )

    fun toggleFavorite(id: Int) {
        val index = quotes.indexOfFirst { it.id == id }
        if (index != -1) {
            quotes[index].let {
                quotes[index] = it.copy(isFavorite = !it.isFavorite)
            }
        }
    }

    fun filteredQuotes(query: String): List<Quote> =
        if (query.isNotBlank()) {
            quotes.filter {
                query.lowercase() in it.author.lowercase()
                 || query.lowercase() in it.text.lowercase()
            }
        } else {
            quotes
        }


    fun getQuoteById(id: Int): Quote? = quotes.find { it.id == id }

}