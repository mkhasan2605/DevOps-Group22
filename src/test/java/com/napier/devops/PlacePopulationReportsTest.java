package com.napier.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
}