package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.q.q;
import java.util.Map;
import kotlin.jvm.internal.k;

public final class VariableEvent extends AnalyticsEvent {
    private final EventType type = EventType.Variable;
    private final Map<String, String> variables;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VariableEvent(long j, ScreenMetadata screenMetadata, Map<String, String> map) {
        super(j, screenMetadata);
        k.f(screenMetadata, "screenMetadata");
        k.f(map, "variables");
        this.variables = map;
    }

    public EventType getType() {
        return this.type;
    }

    public final Map<String, String> getVariables() {
        return this.variables;
    }

    public String serialize(long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("[" + relativeTimestamp(j) + ',' + getType().getCustomOrdinal());
        for (Map.Entry next : this.variables.entrySet()) {
            String a3 = q.a((String) next.getKey());
            String a7 = q.a((String) next.getValue());
            sb.append(",\"" + a3 + "\",[\"" + a7 + "\"]");
        }
        sb.append("]");
        String sb2 = sb.toString();
        k.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
