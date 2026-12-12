
package com.wellness.api;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/checkin")
public class CheckInController {

    private final MoodLogger moodLogger;

    private final List<MoodEntry> entries =
        new CopyOnWriteArrayList<>();

    private final AtomicLong counter =
        new AtomicLong();

    public CheckInController(MoodLogger moodLogger) {
        this.moodLogger = moodLogger;
    }

    @PostMapping
    public ResponseEntity<?> logMood(
            @RequestParam String mood) {

        if (!moodLogger.isValidMood(mood)) {
            return ResponseEntity.badRequest().body(
                Map.of("error", "Mood not recognized.")
            );
        }

        MoodEntry entry = new MoodEntry(
            counter.incrementAndGet(),
            mood.toLowerCase(Locale.ROOT).trim(),
            Instant.now()
        );

        entries.add(entry);

        return ResponseEntity.ok(entry);
    }

    @GetMapping
    public String health() {
        return "Mental Wellness API is running.";
    }

    @GetMapping("/history")
    public List<MoodEntry> getHistory() {
        return entries.stream()
            .sorted(Comparator.comparingLong(
                MoodEntry::id).reversed())
            .toList();
    }

    @GetMapping("/stats")
    public Map<String, Long> getStats() {

        Map<String, Long> stats = new HashMap<>();

        for (MoodEntry entry : entries) {
            stats.merge(entry.mood(), 1L, Long::sum);
        }

        return stats;
    }
}
