package com.wellness.api;

import java.time.Instant;

public record MoodEntry(
    long id,
    String mood,
    Instant timestamp
) {}
