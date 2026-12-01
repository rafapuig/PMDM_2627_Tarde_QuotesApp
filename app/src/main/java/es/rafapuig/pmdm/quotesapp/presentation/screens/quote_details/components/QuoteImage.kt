package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_details.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.compose.AsyncImagePainter
import coil3.compose.rememberAsyncImagePainter
import coil3.request.ImageRequest
import coil3.request.crossfade
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteImage(
    quote: Quote,
    modifier: Modifier = Modifier
) {
    val shape = MaterialTheme.shapes.extraLarge

    BoxWithConstraints(
        modifier = modifier.border(
            1.dp,
            color = MaterialTheme.colorScheme.primary,
            shape = shape
        ),
        contentAlignment = Alignment.Center
    ) {

        val density = LocalDensity.current

        val widthPx = with(density) {
            maxWidth.roundToPx()
        }

        val painter = rememberAsyncImagePainter(
            model = ImageRequest.Builder(LocalContext.current)
                .data("https://picsum.photos/id/${quote.id + 400}/$widthPx")
                .crossfade(true)
                .build()
        )

        val state by
        painter.state.collectAsStateWithLifecycle()


        when (state) {
            AsyncImagePainter.State.Empty -> Unit

            is AsyncImagePainter.State.Error -> Unit

            is AsyncImagePainter.State.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.size(
                        minOf(maxWidth, maxHeight) * .5f
                    ), strokeWidth = 12.dp
                )
            }

            is AsyncImagePainter.State.Success -> {
                val painter = (state as AsyncImagePainter.State.Success).painter
                Image(
                    painter = painter,
                    contentDescription = null,
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.extraLarge)
                )
            }
        }
    }
}

@Preview
@Composable
private fun QuoteImagePreview(
    @PreviewParameter(
        provider = QuoteParameterProvider::class,
        limit = 3
    )
    quote: Quote
) {
    QuotesAppTheme(dynamicColor = false, darkTheme = true) {
        Surface(modifier = Modifier.fillMaxSize()) {
            QuoteImage(
                quote = quote,
                modifier = Modifier
                    .padding(32.dp)
                    .aspectRatio(1f)
            )
        }
    }
}