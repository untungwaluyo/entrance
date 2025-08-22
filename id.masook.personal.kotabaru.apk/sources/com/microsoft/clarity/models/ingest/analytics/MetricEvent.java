package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import java.util.Map;
import kotlin.jvm.internal.k;

public final class MetricEvent extends AnalyticsEvent {
    private final Map<Metric, Long> metrics;
    private final EventType type = EventType.Metric;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MetricEvent(long j, ScreenMetadata screenMetadata, Map<Metric, Long> map) {
        super(j, screenMetadata);
        k.f(screenMetadata, "screenMetadata");
        k.f(map, "metrics");
        this.metrics = map;
    }

    public final Map<Metric, Long> getMetrics() {
        return this.metrics;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("[" + relativeTimestamp(j) + ',' + getType().getCustomOrdinal());
        for (Map.Entry next : this.metrics.entrySet()) {
            sb.append("," + ((Metric) next.getKey()).ordinal() + ',' + ((Number) next.getValue()).longValue());
        }
        sb.append("]");
        String sb2 = sb.toString();
        k.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
