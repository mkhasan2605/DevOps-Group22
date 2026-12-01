package com.napier.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the City model used in
 * city reports R07-R16.
 */
class CityTest {
    @Test
    void nameReturnsExpectedValue() {
        City city = new City(
                "Edinburgh", "United Kingdom",
                "Scotland", 450180);

        assertEquals("Edinburgh", city.getName());
    }
    @Test
    void countryReturnsExpectedValue() {
        City city = new City(
                "Edinburgh", "United Kingdom",
                "Scotland", 450180);

        assertEquals("United Kingdom", city.getCountry());
    }
    @Test
    void districtReturnsExpectedValue() {
        City city = new City(
                "Edinburgh", "United Kingdom",
                "Scotland", 450180);

        assertEquals("Scotland", city.getDistrict());
    }

    @Test
    void populationReturnsExpectedValue() {
        City city = new City(
                "Edinburgh", "United Kingdom",
                "Scotland", 450180);

        assertEquals(450180, city.getPopulation());
    }
    @Test
    void toStringContainsCityAndCountry() {
        City city = new City(
                "Edinburgh", "United Kingdom",
                "Scotland", 450180);

        String result = city.toString();

        assertTrue(result.contains("Edinburgh"));
        assertTrue(result.contains("United Kingdom"));
    }
}
