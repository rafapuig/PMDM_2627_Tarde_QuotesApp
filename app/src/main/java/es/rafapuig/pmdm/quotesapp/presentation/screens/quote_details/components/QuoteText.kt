package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_details.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteText(
    quoteText: String,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
    ) {
        Text(
            modifier = Modifier
                .padding(vertical = 24.dp)
                .verticalScroll(scrollState)
                .wrapContentHeight(align = Alignment.CenterVertically),
            text = "“$quoteText”",
            textAlign = TextAlign.Center,
            fontStyle = FontStyle.Italic,
            style = LocalTextStyle.current
                .merge(MaterialTheme.typography.headlineLarge)
        )

        when {
            scrollState.canScrollBackward -> {
                Icon(
                    modifier = Modifier.align(Alignment.TopCenter),
                    painter = painterResource(R.drawable.keyboard_arrow_up_24),
                    contentDescription = "Go back"
                )
            }

            scrollState.canScrollForward -> {
                Icon(
                    modifier = Modifier.align(Alignment.BottomCenter),
                    painter = painterResource(R.drawable.keyboard_arrow_down_24),
                    contentDescription = "More content"
                )
            }
        }
    }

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
                modifier = Modifier.height(250.dp)
            )
        }
    }
}