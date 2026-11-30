package com.napier.devops;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests for the city file reports (UC02, R07-R11) against the world database.
 * Each test writes its files to a temporary folder.
 */
class CityReportsIT extends DatabaseIT {

    private static final String TOTAL = "Total cities listed: 4079";

    @TempDir
    Path tempDir;

    @Test
    void allCitiesReportListsEveryCity() throws IOException {
        new CityReports(con, tempDir).reportAllCities();

        String text = read("R07_All_Cities.txt");
        assertTrue(text.startsWith("R07: All Cities Worldwide"));
        assertTrue(text.contains(TOTAL));
    }

    @Test
    void allCitiesReportIsLargestFirst() throws IOException {
        new CityReports(con, tempDir).reportAllCities();

        String text = read("R07_All_Cities.txt");
        int mumbai = text.indexOf("Mumbai (Bombay)");
        int seoul = text.indexOf("Seoul");
        assertTrue(mumbai > 0 && mumbai < seoul);
    }

    private String read(String fileName) throws IOException {
        return Files.readString(tempDir.resolve(fileName));
    }
}
