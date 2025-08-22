package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.k;

public final class BaselineEvent extends AnalyticsEvent {
    private final EventType type = EventType.Baseline;
    private final boolean visible;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaselineEvent(long j, ScreenMetadata screenMetadata, boolean z9) {
        super(j, screenMetadata);
        k.f(screenMetadata, "screenMetadata");
        this.visible = z9;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        boolean z9 = this.visible;
        return "[" + relativeTimestamp(j) + ',' + getType().getCustomOrdinal() + ',' + (z9 ? 1 : 0) + ",0,0,0,0,0,0,0,0,0]";
    }
}
