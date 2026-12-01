package com.napier.devops;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for LanguageReports (R32) and their printing.
 * These tests do not need a database connection.
 */
class LanguageReportsTest {

    @Test
    void languagesAreTheFiveRequiredByR32() {
        assertEquals(List.of("Chinese", "English", "Hindi", "Spanish", "Arabic"),
                LanguageReports.LANGUAGES);
    }

    @Test
    void getLanguageSpeakersWithNullConnectionThrows() {
        LanguageReports reports = new LanguageReports(null);

        assertThrows(ReportException.class, reports::getLanguageSpeakers);
    }

    @Test
    void printLanguagesWithNullDoesNotThrow() {
        ReportPrinter printer = new ReportPrinter();

        assertDoesNotThrow(() -> printer.printLanguages("Test", null));
    }

    @Test
    void printLanguagesWithRowsDoesNotThrow() {
        ReportPrinter printer = new ReportPrinter();
        List<LanguageReport> rows = List.of(new LanguageReport("Chinese", 250, 1000));

        assertDoesNotThrow(() -> printer.printLanguages("Test", rows));
    }
}
