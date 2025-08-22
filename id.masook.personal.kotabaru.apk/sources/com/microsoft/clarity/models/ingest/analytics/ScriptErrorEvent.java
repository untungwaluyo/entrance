package com.microsoft.clarity.models.ingest.analytics;

import A1.c;
import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.q.q;
import kotlin.jvm.internal.k;

public final class ScriptErrorEvent extends AnalyticsEvent {
    private final String message;
    private final String stackTrace;
    private final EventType type = EventType.ScriptError;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScriptErrorEvent(long j, String str, String str2, ScreenMetadata screenMetadata) {
        super(j, screenMetadata);
        k.f(str, "message");
        k.f(str2, "stackTrace");
        k.f(screenMetadata, "screenMetadata");
        this.message = str;
        this.stackTrace = str2;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        String a3 = q.a(this.message);
        String a7 = q.a(this.stackTrace);
        StringBuilder sb = new StringBuilder("[");
        sb.append(relativeTimestamp(j));
        sb.append(',');
        sb.append(getType().getCustomOrdinal());
        c.p(sb, ",\"", a3, "\",0,0,\"", a7);
        sb.append("\",\"");
        sb.append(getScreenMetadata().getName());
        sb.append("\"]");
        return sb.toString();
    }
}
