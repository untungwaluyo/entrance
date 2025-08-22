package com.microsoft.clarity.models.observers;

public abstract class ObservedEvent {
    private final long timestamp;

    public ObservedEvent(long j) {
        this.timestamp = j;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }
}
