package com.napier.devops;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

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

        try {
            System.setOut(new PrintStream(output));

            printer.printPlacePopulation(
                    "Population Report", null);

            assertTrue(output.toString()
                    .contains("No data found."));
        } finally {
            System.setOut(originalOut);
        }
    }
}