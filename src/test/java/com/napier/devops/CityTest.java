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
}
