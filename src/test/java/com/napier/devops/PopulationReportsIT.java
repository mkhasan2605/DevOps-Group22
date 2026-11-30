package com.napier.devops;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests for PopulationReports (UC04, R23-R25) against the world database.
 */
class PopulationReportsIT extends DatabaseIT {

    private static final double DELTA = 0.0001;

    @Test
    void byContinentReturnsSevenContinentsWithAsiaFirst() {
        List<PopulationReport> rows = new PopulationReports(con).byContinent();

        assertEquals(7, rows.size());
        assertEquals("Asia", rows.get(0).getName());
        assertEquals(3705025700L, rows.get(0).getTotalPopulation());
        assertSortedByPopulation(rows);
    }

    @Test
    void byContinentIncludesAntarcticaWithZeroPercent() {
        PopulationReport antarctica = find(new PopulationReports(con).byContinent(), "Antarctica");

        assertEquals(0, antarctica.getTotalPopulation());
        assertEquals(0.0, antarctica.getCityPercentage(), DELTA);
    }

    @Test
    void byRegionReturnsTwentyFiveRegions() {
        List<PopulationReport> rows = new PopulationReports(con).byRegion();

        assertEquals(25, rows.size());
        assertSortedByPopulation(rows);
    }

    @Test
    void byRegionHasSoutheastAsiaTotal() {
        PopulationReport row = find(new PopulationReports(con).byRegion(), "Southeast Asia");

        assertEquals(518541000L, row.getTotalPopulation());
    }

    @Test
    void byCountryReturnsAllCountriesWithChinaFirst() {
        List<PopulationReport> rows = new PopulationReports(con).byCountry();

        assertEquals(239, rows.size());
        assertEquals("China", rows.get(0).getName());
        assertSortedByPopulation(rows);
    }

    @Test
    void byCountryCapsSingaporeAtOneHundredPercent() {
        PopulationReport singapore = find(new PopulationReports(con).byCountry(), "Singapore");

        assertTrue(singapore.getCityPopulation() > singapore.getTotalPopulation());
        assertEquals(100.0, singapore.getCityPercentage(), DELTA);
        assertEquals(0, singapore.getNonCityPopulation());
    }

    @Test
    void cityPopulationNeverExceedsWorldTotal() {
        long total = 0;
        long inCities = 0;
        for (PopulationReport row : new PopulationReports(con).byContinent()) {
            total += row.getTotalPopulation();
            inCities += row.getCityPopulation();
        }

        assertEquals(6078749450L, total);
        assertTrue(inCities < total);
    }

    private static PopulationReport find(List<PopulationReport> rows, String name) {
        return rows.stream()
                .filter(r -> r.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new AssertionError(name + " not in report"));
    }

    private static void assertSortedByPopulation(List<PopulationReport> rows) {
        for (int i = 0; i < rows.size() - 1; i++) {
            assertTrue(rows.get(i).getTotalPopulation() >= rows.get(i + 1).getTotalPopulation());
        }
    }
}
