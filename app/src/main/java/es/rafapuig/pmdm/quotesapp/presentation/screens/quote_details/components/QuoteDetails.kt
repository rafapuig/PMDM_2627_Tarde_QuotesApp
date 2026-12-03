package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_details.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteDetails(
    quote: Quote,
    modifier: Modifier = Modifier,
    onFavoriteClick: (Quote) -> Unit = {},
    onShareClick: (Quote) -> Unit = {}
) {
    Column(
        modifier = modifier
            .padding(
                horizontal = 32.dp,
                vertical = 16.dp
            )
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        QuoteImage(
            quote = quote,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )

        QuoteText(
            quoteText = quote.text,
            modifier = Modifier.height(250.dp)
        )

        AuthorText(
            authorText = quote.author,
            modifier = Modifier.align(Alignment.End)
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FavoriteChip(
                isFavorite = quote.isFavorite,
                onClick = { onFavoriteClick(quote) }
            )
            ShareChip(
                onClick = { onShareClick(quote) }
            )
        }
    }
}

@PreviewLightDark
@Preview
@Composable
private fun QuoteDetailsPreview(
    @PreviewParameter(QuoteParameterProvider::class, 1)
    quote: Quote
) {
    QuotesAppTheme {
        Surface {
            QuoteDetails(quote = quote)
        }
    }

}