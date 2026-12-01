package com.napier.devops;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlacePopulationReportsTest {

    @Test
    void returnsNullForNullContinentName() {
        PlacePopulationReports reports =
                new PlacePopulationReports(null);

        assertNull(reports.getContinentPopulation(null));
    }

    @Test
    void returnsNullForBlankContinentName() {
        PlacePopulationReports reports =
                new PlacePopulationReports(null);

        assertNull(reports.getContinentPopulation("   "));
    }

    @Test
    void returnsNullForBlankRegionName() {
        PlacePopulationReports reports =
                new PlacePopulationReports(null);

        assertNull(reports.getRegionPopulation("   "));
    }

    @Test
    void returnsNullForBlankCountryName() {
        PlacePopulationReports reports =
                new PlacePopulationReports(null);

        assertNull(reports.getCountryPopulation("   "));
    }

    @Test
    void throwsExceptionForNullDatabaseConnection() {
        PlacePopulationReports reports =
                new PlacePopulationReports(null);

        assertThrows(ReportException.class,
                () -> reports.getContinentPopulation("Asia"));
    }

    @Test
    void printsMessageForNullPopulationResult() {
        ReportPrinter printer = new ReportPrinter();

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        PrintStream originalOut = System.out;

        try (PrintStream capture =
                new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);

            printer.printPlacePopulation(
                    "Population Report", null);

            assertTrue(output.toString(StandardCharsets.UTF_8)
                    .contains("No data found."));
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void worldPopulationWithNullConnectionThrows() {
        PlacePopulationReports reports = new PlacePopulationReports(null);

        assertThrows(ReportException.class, reports::getWorldPopulation);
    }

    @Test
    void returnsNullForBlankDistrictName() {
        PlacePopulationReports reports = new PlacePopulationReports(null);

        assertNull(reports.getDistrictPopulation("   ", "United Kingdom"));
    }

    @Test
    void returnsNullForMissingDistrictCountry() {
        PlacePopulationReports reports = new PlacePopulationReports(null);

        assertNull(reports.getDistrictPopulation("England", null));
    }

    @Test
    void returnsNullForNullCityName() {
        PlacePopulationReports reports = new PlacePopulationReports(null);

        assertNull(reports.getCityPopulation(null, "United Kingdom"));
    }

    @Test
    void returnsNullForBlankCityCountry() {
        PlacePopulationReports reports = new PlacePopulationReports(null);

        assertNull(reports.getCityPopulation("Edinburgh", "  "));
    }

    @Test
    void cityPopulationWithNullConnectionThrows() {
        PlacePopulationReports reports = new PlacePopulationReports(null);

        assertThrows(ReportException.class,
                () -> reports.getCityPopulation("Edinburgh", "United Kingdom"));
    }
}