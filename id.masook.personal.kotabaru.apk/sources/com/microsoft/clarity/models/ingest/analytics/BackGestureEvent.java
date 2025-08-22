package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.k;

public final class BackGestureEvent extends AnalyticsEvent {
    private final EventType type = EventType.BackGesture;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackGestureEvent(long j, ScreenMetadata screenMetadata) {
        super(j, screenMetadata);
        k.f(screenMetadata, "screenMetadata");
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        return "[" + relativeTimestamp(j) + ',' + getType().getCustomOrdinal() + ']';
    }
}
