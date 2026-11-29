package com.napier.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for CapitalReports edge cases
 * covering capital city reports R17-R22.
 * These tests do not require a database connection.
 */
class CapitalReportsTest {
    @Test
    void worldReportReturnsEmptyListForInvalidN() {
        CapitalReports reports = new CapitalReports(null);

        assertTrue(reports.getTopNCapitalCitiesWorld(0).isEmpty());
        assertTrue(reports.getTopNCapitalCitiesWorld(-1).isEmpty());
    }
    @Test
    void continentReportReturnsEmptyListForInvalidN() {
        CapitalReports reports = new CapitalReports(null);

        assertTrue(reports.getTopNCapitalCitiesContinent("Asia", 0).isEmpty());
        assertTrue(reports.getTopNCapitalCitiesContinent("Asia", -1).isEmpty());
    }
    @Test
    void regionReportReturnsEmptyListForInvalidN() {
        CapitalReports reports = new CapitalReports(null);

        assertTrue(reports.getTopNCapitalCitiesRegion("Southeast Asia", 0).isEmpty());
        assertTrue(reports.getTopNCapitalCitiesRegion("Southeast Asia", -1).isEmpty());
    }
    @Test
    void allCapitalCitiesThrowsWhenConnectionIsNull() {
        CapitalReports reports = new CapitalReports(null);

        assertThrows(ReportException.class,
                () -> reports.getAllCapitalCities());
    }
    @Test
    void printCapitalsHandlesNullResults() {
        ReportPrinter printer = new ReportPrinter();

        assertDoesNotThrow(() ->
                printer.printCapitals("Test", null));
    }
}
