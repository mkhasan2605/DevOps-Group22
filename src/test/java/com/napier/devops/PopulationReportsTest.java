package com.napier.devops;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for PopulationReports (R23-R25) and their printing.
 * These tests do not need a database connection.
 */
class PopulationReportsTest {

    @Test
    void byContinentWithNullConnectionThrows() {
        PopulationReports reports = new PopulationReports(null);

        assertThrows(ReportException.class, reports::byContinent);
    }

    @Test
    void byRegionWithNullConnectionThrows() {
        PopulationReports reports = new PopulationReports(null);

        assertThrows(ReportException.class, reports::byRegion);
    }

    @Test
    void byCountryWithNullConnectionThrows() {
        PopulationReports reports = new PopulationReports(null);

        assertThrows(ReportException.class, reports::byCountry);
    }

    @Test
    void printPopulationWithNullDoesNotThrow() {
        ReportPrinter printer = new ReportPrinter();

        assertDoesNotThrow(() -> printer.printPopulation("Test", null));
    }

    @Test
    void printPopulationWithEmptyListDoesNotThrow() {
        ReportPrinter printer = new ReportPrinter();

        assertDoesNotThrow(() -> printer.printPopulation("Test", List.of()));
    }

    @Test
    void printPopulationWithRowsDoesNotThrow() {
        ReportPrinter printer = new ReportPrinter();
        List<PopulationReport> rows = List.of(
                new PopulationReport("Asia", 1000, 250),
                new PopulationReport("Antarctica", 0, 0));

        assertDoesNotThrow(() -> printer.printPopulation("Test", rows));
    }
}
