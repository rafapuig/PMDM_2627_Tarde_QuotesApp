package es.rafapuig.pmdm.quotesapp.data

import es.rafapuig.pmdm.quotesapp.domain.model.Quote

object QuoteProvider {

    val programmingQuotes = listOf(
        Quote(
            1,
            "Hablar es barato. Muéstrame el código",
            "Linus Torvals"
        ),
        Quote(
            2,
            "Los programas deben escribirse para que los lean las personas," +
                    "y solo incidentalmente para que los ejecuten las maquinas",
            "Harold Abelson"
        ),
        Quote(
            3,
            "Cualquier tonto puede escribir codigo que entienda una computadora." +
                    "Los buenos programadores escriben codigo que entiendes los humanos.",
            "Martin Fowler"
        )
    )
}