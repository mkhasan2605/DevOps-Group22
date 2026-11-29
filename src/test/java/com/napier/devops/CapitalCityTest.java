package com.napier.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the CapitalCity record used in
 * capital city reports R17-R22.
 */
class CapitalCityTest {
    @Test
    void nameReturnsExpectedValue() {
        CapitalCity city = new CapitalCity(
                "Seoul", "South Korea", 9981619);

        assertEquals("Seoul", city.name());
    }
    @Test
    void countryReturnsExpectedValue() {
        CapitalCity city = new CapitalCity(
                "Seoul", "South Korea", 9981619);

        assertEquals("South Korea", city.country());
    }
    @Test
    void populationReturnsExpectedValue() {
        CapitalCity city = new CapitalCity(
                "Seoul", "South Korea", 9981619);

        assertEquals(9981619, city.population());
    }
    @Test
    void toStringReturnsExpectedFormat() {
        CapitalCity city = new CapitalCity(
                "Seoul", "South Korea", 9981619);

        assertEquals(
                "Seoul | South Korea | 9981619",
                city.toString());
    }
}
