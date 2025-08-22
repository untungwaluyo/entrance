package com.microsoft.clarity.models.ingest.mutation;

import com.microsoft.clarity.models.display.DisplayFrame;
import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.q.c;
import java.security.MessageDigest;
import kotlin.jvm.internal.k;

public final class MutationEvent extends BaseMutationEvent {
    private final DisplayFrame frame;
    private final EventType type = EventType.Mutation;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MutationEvent(DisplayFrame displayFrame) {
        super(displayFrame.getTimestamp());
        k.f(displayFrame, "frame");
        this.frame = displayFrame;
    }

    public final DisplayFrame getFrame() {
        return this.frame;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        byte[] byteArray = this.frame.toProtobufInstance(j).toByteArray();
        MessageDigest messageDigest = c.f15410a;
        k.e(byteArray, "data");
        String a3 = c.a(byteArray, false);
        return "[" + relativeTimestamp(j) + ',' + getType().getCustomOrdinal() + ',' + this.frame.isKeyFrame() + ",\"" + a3 + "\"]";
    }
}
