package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import d8.s;
import java.util.Map;
import kotlin.jvm.internal.k;

public final class DimensionEvent extends AnalyticsEvent {
    private final Map<Dimension, String> dimensions;
    private final EventType type = EventType.Dimension;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DimensionEvent(long j, ScreenMetadata screenMetadata, Map<Dimension, String> map) {
        super(j, screenMetadata);
        k.f(screenMetadata, "screenMetadata");
        k.f(map, "dimensions");
        this.dimensions = map;
    }

    public final Map<Dimension, String> getDimensions() {
        return this.dimensions;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("[" + relativeTimestamp(j) + ',' + getType().getCustomOrdinal());
        for (Map.Entry next : this.dimensions.entrySet()) {
            String str = (String) next.getValue();
            k.f(str, "string");
            String y8 = s.y(s.y(s.y(s.y(str, "\\", "\\\\"), "\"", "\\\""), "\r\n", " "), "\n", " ");
            sb.append("," + ((Dimension) next.getKey()).getCustomOrdinal() + ",[\"" + y8 + "\"]");
        }
        sb.append("]");
        String sb2 = sb.toString();
        k.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
