package com.napier.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for CapitalReports edge cases
 * covering capital city reports R17-R22.
 * These tests do not require a database connection.
 */
class CapitalReportsTest {
    @Test
    void worldReportReturnsEmptyListForInvalidN() {
        CapitalReports reports = new CapitalReports(null);

        assertTrue(reports.getTopNCapitalCitiesWorld(0).isEmpty());
        assertTrue(reports.getTopNCapitalCitiesWorld(-1).isEmpty());
    }
}
