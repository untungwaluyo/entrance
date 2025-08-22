package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;

public final class DoubleClickEvent extends AnalyticsEvent {
    private final int pointerId;
    private final EventType type = EventType.DoubleClick;
    private final float x;

    /* renamed from: y  reason: collision with root package name */
    private final float f15224y;

    public DoubleClickEvent(long j, ScreenMetadata screenMetadata, int i6, float f9, float f10) {
        super(j, screenMetadata);
        this.pointerId = i6;
        this.x = f9;
        this.f15224y = f10;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        return "[" + relativeTimestamp(j) + "," + getType().getCustomOrdinal() + "," + this.pointerId + "," + StrictMath.round(this.x) + "," + StrictMath.round(this.f15224y) + "]";
    }

    public String toString() {
        return serialize(0);
    }
}
