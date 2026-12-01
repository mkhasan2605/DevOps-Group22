package com.napier.devops;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests for LanguageReports (UC06, R32) against the world database.
 */
class LanguageReportsIT extends DatabaseIT {

    private static final double DELTA = 0.01;

    @Test
    void returnsTheFiveLanguagesMostSpeakersFirst() {
        List<LanguageReport> rows = new LanguageReports(con).getLanguageSpeakers();

        List<String> names = rows.stream().map(LanguageReport::getLanguage).toList();
        assertEquals(List.of("Chinese", "Hindi", "Spanish", "English", "Arabic"), names);
    }

    @Test
    void speakersAreInDescendingOrder() {
        List<LanguageReport> rows = new LanguageReports(con).getLanguageSpeakers();

        for (int i = 0; i < rows.size() - 1; i++) {
            assertTrue(rows.get(i).getSpeakers() >= rows.get(i + 1).getSpeakers());
        }
    }

    @Test
    void percentagesMatchTheWorldPopulation() {
        List<LanguageReport> rows = new LanguageReports(con).getLanguageSpeakers();

        assertEquals(19.61, rows.get(0).getWorldPercentage(), DELTA);
        assertEquals(6.67, rows.get(1).getWorldPercentage(), DELTA);
        assertEquals(5.84, rows.get(2).getWorldPercentage(), DELTA);
        assertEquals(5.71, rows.get(3).getWorldPercentage(), DELTA);
        assertEquals(3.85, rows.get(4).getWorldPercentage(), DELTA);
    }
}
