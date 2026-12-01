package com.myapp.tadu

import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.format.ResolverStyle
import java.util.Locale

@RequiresApi(26)
internal fun parseDeadlineForDisplay(deadline: String, currentYear: Int, locale: Locale): LocalDate? {
    val value = deadline.trim()
    val english = DateTimeFormatter.ofPattern("MMM d uuuu", Locale.ENGLISH)
        .withResolverStyle(ResolverStyle.STRICT)
    return parseDate(value, english)
        ?: parseDate(value, english.withLocale(locale))
        ?: parseDate("$value $currentYear", english)
}

@RequiresApi(26)
private fun parseDate(value: String, formatter: DateTimeFormatter): LocalDate? =
    try {
        LocalDate.parse(value, formatter)
    } catch (_: DateTimeParseException) {
        null
    }
