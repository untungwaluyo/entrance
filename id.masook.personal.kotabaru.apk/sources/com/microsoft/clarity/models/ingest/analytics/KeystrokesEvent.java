package com.microsoft.clarity.models.ingest.analytics;

import android.support.v4.media.session.h;
import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.k;

public final class KeystrokesEvent extends AnalyticsEvent {
    private final int count;
    private final EventType type = EventType.Keystrokes;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public KeystrokesEvent(long j, ScreenMetadata screenMetadata, int i6) {
        super(j, screenMetadata);
        k.f(screenMetadata, "screenMetadata");
        this.count = i6;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(relativeTimestamp(j));
        sb.append(',');
        sb.append(getType().getCustomOrdinal());
        sb.append(',');
        return h.o(sb, this.count, ']');
    }
}
