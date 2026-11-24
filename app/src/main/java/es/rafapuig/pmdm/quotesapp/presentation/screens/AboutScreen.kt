package es.rafapuig.pmdm.quotesapp.presentation.screens

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.presentation.components.TopAppBarWithBackNavigationButton
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun AboutScreen(
    modifier: Modifier = Modifier,
    onBack : () -> Unit = {}
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBarWithBackNavigationButton(
                title = stringResource(R.string.about),
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.googlelogo_color_272x92dp),
                contentDescription = null
            )
            Text("Acerca de la aplicación")
            Text("Version 1.0")
            Text("Desarrollada por Rafael Puig")

        }
    }
}

@Preview(
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun AboutScreenPreview() {
    QuotesAppTheme {
        AboutScreen()
    }
}