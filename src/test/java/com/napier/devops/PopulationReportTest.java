package com.napier.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for the PopulationReport row used by R23-R25:
 * the in-city and not-in-city totals and percentages.
 */
class PopulationReportTest {

    private static final double DELTA = 0.0001;

    @Test
    void gettersReturnConstructorValues() {
        PopulationReport row = new PopulationReport("Asia", 1000, 250);

        assertEquals("Asia", row.getName());
        assertEquals(1000, row.getTotalPopulation());
        assertEquals(250, row.getCityPopulation());
    }

    @Test
    void nonCityPopulationIsTotalMinusCityPopulation() {
        PopulationReport row = new PopulationReport("Asia", 1000, 250);

        assertEquals(750, row.getNonCityPopulation());
    }

    @Test
    void percentagesAreCalculatedFromTotal() {
        PopulationReport row = new PopulationReport("Asia", 1000, 250);

        assertEquals(25.0, row.getCityPercentage(), DELTA);
        assertEquals(75.0, row.getNonCityPercentage(), DELTA);
    }

    @Test
    void percentagesAddUpToOneHundred() {
        PopulationReport row = new PopulationReport("Europe", 730074600, 241942813);

        assertEquals(100.0, row.getCityPercentage() + row.getNonCityPercentage(), DELTA);
    }

    @Test
    void cityPercentageIsCappedWhenCitiesExceedTotal() {
        // Singapore lists more people in its cities than in the whole country.
        PopulationReport row = new PopulationReport("Singapore", 3567000, 4017733);

        assertEquals(100.0, row.getCityPercentage(), DELTA);
        assertEquals(0.0, row.getNonCityPercentage(), DELTA);
    }

    @Test
    void nonCityPopulationIsNeverNegative() {
        PopulationReport row = new PopulationReport("Singapore", 3567000, 4017733);

        assertEquals(0, row.getNonCityPopulation());
    }

    @Test
    void zeroTotalGivesZeroPercentages() {
        // Antarctica has no population, so there is nothing to divide by.
        PopulationReport row = new PopulationReport("Antarctica", 0, 0);

        assertEquals(0.0, row.getCityPercentage(), DELTA);
        assertEquals(0.0, row.getNonCityPercentage(), DELTA);
        assertEquals(0, row.getNonCityPopulation());
    }

    @Test
    void toStringContainsNameAndPopulations() {
        PopulationReport row = new PopulationReport("Asia", 1000, 250);

        String text = row.toString();

        assertTrue(text.contains("Asia"));
        assertTrue(text.contains("1000"));
        assertTrue(text.contains("250"));
    }
}
