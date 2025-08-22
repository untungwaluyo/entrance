package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import d8.s;
import kotlin.jvm.internal.k;

public final class CustomEvent extends AnalyticsEvent {
    private final EventType type = EventType.Custom;
    private final String value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CustomEvent(long j, ScreenMetadata screenMetadata, String str) {
        super(j, screenMetadata);
        k.f(screenMetadata, "screenMetadata");
        k.f(str, "value");
        this.value = str;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(relativeTimestamp(j));
        sb.append(',');
        sb.append(getType().getCustomOrdinal());
        sb.append(",\"");
        String str = this.value;
        k.f(str, "string");
        sb.append(s.y(s.y(s.y(s.y(str, "\\", "\\\\"), "\"", "\\\""), "\r\n", " "), "\n", " "));
        sb.append("\"]");
        return sb.toString();
    }
}
