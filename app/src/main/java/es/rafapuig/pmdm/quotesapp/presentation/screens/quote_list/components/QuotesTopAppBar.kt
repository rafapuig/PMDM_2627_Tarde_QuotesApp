package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuotesTopAppBar(
    modifier: Modifier = Modifier,
    isFavoriteOn: Boolean = false,
    onMenu: () -> Unit = {},
    onRandom: () -> Unit = {},
    onFavorite: () -> Unit = {},
    onSearch: () -> Unit = {},
    onSettings: () -> Unit = {},
    onAbout: () -> Unit = {},
    scrollBehavior: TopAppBarScrollBehavior? = null

) {
    var moreVertMenuExpanded by remember { mutableStateOf(false) }

    MediumTopAppBar(
        scrollBehavior = scrollBehavior,
        modifier = modifier,
        title = {
            Text(
                text = stringResource(R.string.app_name),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            IconButton(onClick = { onMenu() }) {
                Icon(
                    painter = painterResource(R.drawable.outline_menu_24),
                    contentDescription = "Menu"
                )
            }
        },
        actions = {
            IconButton(onClick = { onRandom() }) {
                Icon(
                    painter = painterResource(R.drawable.outline_casino_24),
                    contentDescription = "Menu"
                )
            }
            IconButton(onClick = { onFavorite() }) {
                val iconId =
                    if (isFavoriteOn) R.drawable.baseline_favorite_24
                    else R.drawable.baseline_favorite_border_24
                Icon(
                    painter = painterResource(iconId),
                    contentDescription = "Menu"
                )
            }
            IconButton(onClick = { onSearch() }) {
                Icon(
                    painter = painterResource(R.drawable.outline_search_24),
                    contentDescription = "Menu"
                )
            }

            Box {
                IconButton(onClick = { moreVertMenuExpanded = true }) {
                    Icon(
                        painter = painterResource(R.drawable.outline_more_vert_24),
                        contentDescription = "Menu"
                    )
                }
                DropdownMenu(
                    expanded = moreVertMenuExpanded,
                    onDismissRequest = { moreVertMenuExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Configuracion") },
                        onClick = {
                            moreVertMenuExpanded = false
                            onSettings()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.about)) },
                        onClick = {
                            moreVertMenuExpanded = false
                            onAbout()
                        }
                    )
                }
            }

        }
    )

}

@Preview(locale = "es")
@Composable
private fun QuotesTopAppBarPreview() {
    QuotesAppTheme(darkTheme = true) {
        QuotesTopAppBar()
    }
}