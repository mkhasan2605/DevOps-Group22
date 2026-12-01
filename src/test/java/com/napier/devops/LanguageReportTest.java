package com.napier.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the LanguageReport row used by R32.
 */
class LanguageReportTest {

    private static final double DELTA = 0.0001;

    @Test
    void gettersReturnConstructorValues() {
        LanguageReport row = new LanguageReport("Chinese", 250, 1000);

        assertEquals("Chinese", row.getLanguage());
        assertEquals(250, row.getSpeakers());
    }

    @Test
    void worldPercentageIsSpeakersOverWorldPopulation() {
        LanguageReport row = new LanguageReport("Chinese", 250, 1000);

        assertEquals(25.0, row.getWorldPercentage(), DELTA);
    }

    @Test
    void zeroWorldPopulationGivesZeroPercent() {
        LanguageReport row = new LanguageReport("Chinese", 250, 0);

        assertEquals(0.0, row.getWorldPercentage(), DELTA);
    }

    @Test
    void toStringShowsLanguageSpeakersAndPercentage() {
        LanguageReport row = new LanguageReport("Chinese", 250, 1000);

        assertEquals("Chinese | 250 | 25.00%", row.toString());
    }
}
