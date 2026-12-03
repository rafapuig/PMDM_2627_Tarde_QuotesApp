package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_details.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun AuthorText(
    authorText: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = authorText,
        modifier = modifier,
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.primary
    )
}

@PreviewLightDark
@Composable
private fun AuthorTextPreview() {
    QuotesAppTheme(dynamicColor = false) {
        Surface {
            AuthorText("Rafa Puig")
        }
    }
}