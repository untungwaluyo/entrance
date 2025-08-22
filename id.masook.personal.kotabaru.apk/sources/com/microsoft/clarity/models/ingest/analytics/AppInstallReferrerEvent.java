package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.g.M;
import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.q.q;
import kotlin.jvm.internal.k;

public final class AppInstallReferrerEvent extends AnalyticsEvent {
    private final M referrerDetails;
    private final EventType type = EventType.AppInstallReferrer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppInstallReferrerEvent(long j, ScreenMetadata screenMetadata, M m4) {
        super(j, screenMetadata);
        k.f(screenMetadata, "screenMetadata");
        k.f(m4, "referrerDetails");
        this.referrerDetails = m4;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        return "[" + relativeTimestamp(j) + ',' + getType().getCustomOrdinal() + ",\"" + q.a(this.referrerDetails.f14764a) + "\"," + this.referrerDetails.f14765b + ',' + this.referrerDetails.f14766c + ',' + this.referrerDetails.f14767d + ',' + this.referrerDetails.f14768e + ',' + (this.referrerDetails.f14769f ? 1 : 0) + ",\"" + q.a(this.referrerDetails.f14770g) + "\"]";
    }
}
