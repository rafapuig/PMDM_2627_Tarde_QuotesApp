package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_details.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteText(
    quoteText: String,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    Text(
        modifier = modifier
            .verticalScroll(scrollState)
            .wrapContentHeight(align = Alignment.CenterVertically),
        text = "“$quoteText”",
        textAlign = TextAlign.Center,
        fontStyle = FontStyle.Italic,
        style = LocalTextStyle.current
            .merge(MaterialTheme.typography.headlineLarge)
    )

}

@Preview(showBackground = true)
@Composable
private fun QuoteTextPreview(
    @PreviewParameter(
        provider = QuoteParameterProvider::class,
        limit = 3
    )
    quote: Quote
) {
    QuotesAppTheme(darkTheme = true) {
        Surface {
            QuoteText(
                quoteText = quote.text,
                modifier = Modifier.height(150.dp)
            )
        }
    }
}