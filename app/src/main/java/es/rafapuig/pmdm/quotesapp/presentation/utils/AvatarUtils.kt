package es.rafapuig.pmdm.quotesapp.presentation.utils

fun String.avatarInitials() = trim()
    .split("\\s+".toRegex())
    .filter { word -> word.isNotBlank() }
    .let { words ->
        when (words.size) {
            0 -> ""
            1 -> words.first().take(1)
            else -> "${words.first().take(1)}${words.last().take(1)}"
        }
    }
    .uppercase()
