package com.myapp.tadu

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.LocalDate
import java.util.Locale

class DeadlineDisplayDateTest {
    @Test
    fun parsesDeadlineSavedByFrenchDatePicker() {
        assertEquals(LocalDate.of(2026, 11, 21), parseDeadlineForDisplay("nov. 21 2026", 2026, Locale.FRANCE))
    }

    @Test
    fun preservesEnglishDeadlinesOnFrenchDevices() {
        assertEquals(LocalDate.of(2026, 11, 1), parseDeadlineForDisplay("Nov 01 2026", 2027, Locale.FRANCE))
    }

    @Test
    fun usesCurrentYearForLegacyEnglishDeadlineWithoutYear() {
        assertEquals(LocalDate.of(2027, 11, 1), parseDeadlineForDisplay("Nov 01", 2027, Locale.FRANCE))
    }

    @Test
    fun invalidDeadlineDoesNotThrowOrBecomeAnotherDay() {
        assertNull(parseDeadlineForDisplay("nov. 31 2026", 2026, Locale.FRANCE))
        assertNull(parseDeadlineForDisplay("Feb 30 2026", 2026, Locale.ENGLISH))
        assertNull(parseDeadlineForDisplay("unrecognized old deadline", 2026, Locale.ENGLISH))
    }
}
