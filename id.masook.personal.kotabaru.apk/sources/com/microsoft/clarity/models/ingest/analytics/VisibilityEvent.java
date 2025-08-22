package com.microsoft.clarity.models.ingest.analytics;

import A1.c;
import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;

public class VisibilityEvent extends AnalyticsEvent {
    private final String state;
    private final EventType type = EventType.Visibility;

    public VisibilityEvent(long j, ScreenMetadata screenMetadata, String str) {
        super(j, screenMetadata);
        this.state = str;
    }

    public String getState() {
        return this.state;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(relativeTimestamp(j));
        sb.append(",");
        sb.append(getType().getCustomOrdinal());
        sb.append(",\"");
        return c.n(sb, this.state, "\"]");
    }
}
