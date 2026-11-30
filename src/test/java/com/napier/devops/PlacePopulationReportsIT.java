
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

    // R26 - Population of the world
    @Test
    void testWorldPopulation() {
        PlacePopulation result = new PlacePopulationReports(con).getWorldPopulation();

        assertEquals("World", result.getName());
        assertEquals(6078749450L, result.getPopulation());
    }

    // R30 - Population of a district
    @Test
    void testDistrictPopulation() {
        PlacePopulation result = new PlacePopulationReports(con)
                .getDistrictPopulation("England", "United Kingdom");

        assertNotNull(result);
        assertEquals("England, United Kingdom", result.getName());
        assertEquals(19978543L, result.getPopulation());
    }

    // R30 - a district name in the wrong country is not found
    @Test
    void testDistrictInWrongCountry() {
        PlacePopulation result = new PlacePopulationReports(con)
                .getDistrictPopulation("England", "France");

        assertNull(result);
    }

    // R31 - Population of a city
    @Test
    void testCityPopulation() {
        PlacePopulation result = new PlacePopulationReports(con)
                .getCityPopulation("Edinburgh", "United Kingdom");

        assertNotNull(result);
        assertEquals("Edinburgh, United Kingdom", result.getName());
        assertEquals(450180L, result.getPopulation());
    }

    // R31 - the country picks the right city when names are shared
    @Test
    void testCityNameSharedByCountries() {
        PlacePopulation result = new PlacePopulationReports(con)
                .getCityPopulation("Hamilton", "Canada");

        assertNotNull(result);
        assertEquals("Hamilton, Canada", result.getName());
        assertEquals(335614L, result.getPopulation());
    }

    // R31 - Unknown city
    @Test
    void testUnknownCity() {
        PlacePopulation result = new PlacePopulationReports(con)
                .getCityPopulation("Atlantis", "United Kingdom");

        assertNull(result);
    }
}
