package com.microsoft.clarity.models.ingest;

import H7.d;
import H7.j;
import java.util.List;
import kotlin.jvm.internal.k;

public final class SerializedSessionPayload {
    private final d duration$delegate = new j(new SerializedSessionPayload$duration$2(this));
    private final List<String> events;
    private final List<String> frames;
    private final int pageNum;
    private final int sequence;
    private final long start;

    public SerializedSessionPayload(List<String> list, List<String> list2, int i6, int i9, long j) {
        k.f(list, "frames");
        k.f(list2, "events");
        this.frames = list;
        this.events = list2;
        this.pageNum = i6;
        this.sequence = i9;
        this.start = j;
    }

    public final long getDuration() {
        return ((Number) this.duration$delegate.getValue()).longValue();
    }

    public final List<String> getEvents() {
        return this.events;
    }

    public final List<String> getFrames() {
        return this.frames;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final long getStart() {
        return this.start;
    }
}
