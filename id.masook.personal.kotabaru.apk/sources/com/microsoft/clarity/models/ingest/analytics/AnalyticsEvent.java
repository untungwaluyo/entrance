package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.models.ingest.SessionEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.k;

public abstract class AnalyticsEvent extends SessionEvent {
    private final ScreenMetadata screenMetadata;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnalyticsEvent(long j, ScreenMetadata screenMetadata2) {
        super(j);
        k.f(screenMetadata2, "screenMetadata");
        this.screenMetadata = screenMetadata2;
    }

    public final ScreenMetadata getScreenMetadata() {
        return this.screenMetadata;
    }
}
