
package com.wellness.api;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Locale;

@Service
public class MoodLogger {

    private static final List<String> KNOWN_MOODS = List.of(
        "happy", "sad", "anxious", "tired",
        "stressed", "excited", "calm"
    );

    public boolean isValidMood(String mood) {
        return mood != null &&
            KNOWN_MOODS.contains(
                mood.toLowerCase(Locale.ROOT).trim()
            );
    }

    public String logMood(String mood) {
        if (!isValidMood(mood)) {
            return "Mood not recognized.";
        }

        return "Mood '" +
            mood.toLowerCase(Locale.ROOT).trim() +
            "' logged successfully";
    }
}
