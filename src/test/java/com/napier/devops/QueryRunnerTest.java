package com.napier.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the shared QueryRunner helper.
 * Tests limit validation and missing database connections
 * without requiring a running database.
 */
class QueryRunnerTest {
    @Test
    void zeroLimitIsInvalid() {
        assertFalse(QueryRunner.isValidLimit(0));
    }

    @Test
    void negativeLimitIsInvalid() {
        assertFalse(QueryRunner.isValidLimit(-1));
    }

    @Test
    void positiveLimitIsValid() {
        assertTrue(QueryRunner.isValidLimit(1));
    }

    @Test
    void queryThrowsWhenConnectionIsNull() {
        assertThrows(ReportException.class, () ->
                QueryRunner.query(null, "SELECT 1", rs -> 1));
    }
}
