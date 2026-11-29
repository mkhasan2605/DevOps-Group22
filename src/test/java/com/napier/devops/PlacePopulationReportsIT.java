
package com.napier.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for PlacePopulationReports (R27-R29).
 */
public class PlacePopulationReportsIT extends DatabaseIT {

    // R27 - Population of a continent
    @Test
    void testContinentPopulation() {
        PlacePopulationReports reports =
                new PlacePopulationReports(con);

        PlacePopulation result =
                reports.getContinentPopulation("Asia");

        assertNotNull(result);
        assertEquals("Asia", result.getName());
        assertEquals(3705025700L, result.getPopulation());
    }

    // R28 - Population of a region
    @Test
    void testRegionPopulation() {
        PlacePopulationReports reports =
                new PlacePopulationReports(con);

        PlacePopulation result =
                reports.getRegionPopulation("Southeast Asia");

        assertNotNull(result);
        assertEquals("Southeast Asia", result.getName());
        assertEquals(518541000L, result.getPopulation());
    }

    // R29 - Population of a country
    @Test
    void testCountryPopulation() {
        PlacePopulationReports reports =
                new PlacePopulationReports(con);

        PlacePopulation result =
                reports.getCountryPopulation("United Kingdom");

        assertNotNull(result);
        assertEquals("United Kingdom", result.getName());
        assertEquals(59623400L, result.getPopulation());
    }

    // Unknown continent
    @Test
    void testUnknownContinent() {
        PlacePopulationReports reports =
                new PlacePopulationReports(con);

        PlacePopulation result =
                reports.getContinentPopulation("Atlantis");

        assertNull(result);
    }

    // Unknown region
    @Test
    void testUnknownRegion() {
        PlacePopulationReports reports =
                new PlacePopulationReports(con);

        PlacePopulation result =
                reports.getRegionPopulation("Atlantis");

        assertNull(result);
    }

    // Unknown country
    @Test
    void testUnknownCountry() {
        PlacePopulationReports reports =
                new PlacePopulationReports(con);

        PlacePopulation result =
                reports.getCountryPopulation("Atlantis");

        assertNull(result);
    }
}
