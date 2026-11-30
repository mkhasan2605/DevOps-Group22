package com.napier.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for city file report edge cases (R07-R11).
 * Verifies that missing connections and invalid output
 * directories are handled correctly.
 */
class CityReportsTest {

    @Test
    void reportAllCitiesThrowsWhenConnectionIsNull() {
        CityReports reports = new CityReports(null);

        assertThrows(ReportException.class,
                () -> reports.reportAllCities());
    }
    @Test
    void constructorThrowsWhenOutputDirectoryIsNull() {
        assertThrows(NullPointerException.class,
                () -> new CityReports(null, null));
    }
}
