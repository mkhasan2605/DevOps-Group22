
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
}
