package com.microsoft.clarity.models.ingest.mutation;

import com.microsoft.clarity.models.ingest.EventType;
import d8.s;
import kotlin.jvm.internal.k;

public final class MutationErrorEvent extends BaseMutationEvent {
    private final String reason;
    private final EventType type = EventType.MutationError;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MutationErrorEvent(long j, String str) {
        super(j);
        k.f(str, "reason");
        this.reason = str;
    }

    public final String getReason() {
        return this.reason;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        String str = this.reason;
        k.f(str, "string");
        String y8 = s.y(s.y(s.y(s.y(str, "\\", "\\\\"), "\"", "\\\""), "\r\n", " "), "\n", " ");
        return "[" + relativeTimestamp(j) + ',' + getType().getCustomOrdinal() + ",\"" + y8 + "\"]";
    }
}
