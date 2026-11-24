package es.rafapuig.pmdm.quotesapp.presentation.components

import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.R

@Composable
fun TopAppBarWithBackNavigationButton(
    title: String,
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {}
) {
    TopAppBar(
        modifier = modifier,
        navigationIcon = { BackButtonIcon(onClick = onBack) },
        title = { Text(title) }
    )

}

@Preview(locale = "es")
@Composable
private fun TopAppBarWithBackNavigationButtonPreview() {
    TopAppBarWithBackNavigationButton(stringResource(R.string.about))
}