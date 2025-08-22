package com.microsoft.clarity.models.ingest.analytics;

import A1.c;
import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;

public final class DocumentEvent extends AnalyticsEvent {
    private final int height;
    private final EventType type = EventType.Document;
    private final int width;

    public DocumentEvent(long j, ScreenMetadata screenMetadata, int i6, int i9) {
        super(j, screenMetadata);
        this.width = i6;
        this.height = i9;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(relativeTimestamp(j));
        sb.append(",");
        sb.append(getType().getCustomOrdinal());
        sb.append(",");
        sb.append(this.width);
        sb.append(",");
        return c.l(sb, this.height, "]");
    }
}
