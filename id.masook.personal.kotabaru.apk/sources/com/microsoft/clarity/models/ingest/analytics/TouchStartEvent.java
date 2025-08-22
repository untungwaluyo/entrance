package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;

public final class TouchStartEvent extends AnalyticsEvent {
    private final boolean isPrimary;
    private final int pointerId;
    private final EventType type = EventType.TouchStart;
    private final float x;

    /* renamed from: y  reason: collision with root package name */
    private final float f15228y;

    public TouchStartEvent(long j, ScreenMetadata screenMetadata, int i6, float f9, float f10, boolean z9) {
        super(j, screenMetadata);
        this.pointerId = i6;
        this.x = f9;
        this.f15228y = f10;
        this.isPrimary = z9;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        return "[" + relativeTimestamp(j) + "," + getType().getCustomOrdinal() + ",0," + StrictMath.round(this.x) + "," + StrictMath.round(this.f15228y) + "," + this.pointerId + ",\"" + this.isPrimary + "\"]";
    }

    public String toString() {
        return serialize(0);
    }
}
