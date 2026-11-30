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

    @Test
    void continentReportGroupsByContinent() throws IOException {
        new CityReports(con, tempDir).reportCitiesByContinent();

        String text = read("R08_Cities_By_Continent.txt");
        assertTrue(text.contains("GROUP: Asia"));
        assertTrue(text.contains("Cities in this group: 1766"));
        assertTrue(text.contains(TOTAL));
    }

    @Test
    void regionCountryAndDistrictReportsListEveryCity() throws IOException {
        CityReports reports = new CityReports(con, tempDir);
        reports.reportCitiesByRegion();
        reports.reportCitiesByCountry();
        reports.reportCitiesByDistrict();

        String region = read("R09_Cities_By_Region.txt");
        String country = read("R10_Cities_By_Country.txt");
        String district = read("R11_Cities_By_District.txt");
        assertTrue(region.contains("GROUP: Southeast Asia") && region.contains(TOTAL));
        assertTrue(country.contains("GROUP: United Kingdom") && country.contains(TOTAL));
        assertTrue(district.contains("GROUP: England") && district.contains(TOTAL));
    }

    @Test
    void blankDistrictsAreReportedAsUnknown() throws IOException {
        new CityReports(con, tempDir).reportCitiesByDistrict();

        assertTrue(read("R11_Cities_By_District.txt").contains("GROUP: Unknown"));
    }

    @Test
    void runAllReportsWritesAllFiveFiles() {
        new CityReports(con, tempDir).runAllReports();

        assertTrue(Files.exists(tempDir.resolve("R07_All_Cities.txt")));
        assertTrue(Files.exists(tempDir.resolve("R08_Cities_By_Continent.txt")));
        assertTrue(Files.exists(tempDir.resolve("R09_Cities_By_Region.txt")));
        assertTrue(Files.exists(tempDir.resolve("R10_Cities_By_Country.txt")));
        assertTrue(Files.exists(tempDir.resolve("R11_Cities_By_District.txt")));
    }

    private String read(String fileName) throws IOException {
        return Files.readString(tempDir.resolve(fileName));
    }
}
