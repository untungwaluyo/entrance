package com.microsoft.clarity.models.observers;

import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import kotlin.jvm.internal.k;

public final class UserInteraction extends ObservedEvent {
    private final AnalyticsEvent analyticsEvent;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UserInteraction(AnalyticsEvent analyticsEvent2) {
        super(analyticsEvent2.getTimestamp());
        k.f(analyticsEvent2, "analyticsEvent");
        this.analyticsEvent = analyticsEvent2;
    }

    public final AnalyticsEvent getAnalyticsEvent() {
        return this.analyticsEvent;
    }
}
