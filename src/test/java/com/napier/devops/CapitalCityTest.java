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
}
