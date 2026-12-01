package com.napier.devops;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests for App: connecting, checking the database and running every report.
 * Uses the same DB_LOCATION setting as DatabaseIT.
 */
class AppIT {

    private static final String LOCATION =
            System.getenv().getOrDefault("DB_LOCATION", "localhost:33060");

    private App app;

    @BeforeEach
    void setUp() {
        app = new App();
    }

    @AfterEach
    void tearDown() {
        app.disconnect();
    }

    @Test
    void connectSucceeds() {
        assertTrue(app.connect(LOCATION, 0));
    }

    @Test
    void printCityCountSucceedsWhenConnected() {
        assertTrue(app.connect(LOCATION, 0));

        assertTrue(app.printCityCount());
    }

    @Test
    void runReportsCompletesWithoutErrors() {
        assertTrue(app.connect(LOCATION, 0));

        assertDoesNotThrow(app::runReports);
    }

    @Test
    void disconnectTwiceDoesNotThrow() {
        assertTrue(app.connect(LOCATION, 0));

        app.disconnect();

        assertDoesNotThrow(app::disconnect);
    }

    @Test
    void runReportsWithoutConnectionThrows() {
        assertThrows(ReportException.class, app::runReports);
    }
}
