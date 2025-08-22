package com.microsoft.clarity.models.ingest;

import V7.a;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.s;
import l1.C1393f;

public final class SerializedSessionPayload$duration$2 extends l implements a {
    final /* synthetic */ SerializedSessionPayload this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SerializedSessionPayload$duration$2(SerializedSessionPayload serializedSessionPayload) {
        super(0);
        this.this$0 = serializedSessionPayload;
    }

    private static final void invoke$updateTimestamps(s sVar, List<String> list) {
        for (String next : list) {
            k.f(next, "event");
            sVar.f20329a = Math.max(sVar.f20329a, Long.parseLong(d8.l.Z(next, C1393f.x(d8.l.K(next, '[', 0, 6) + 1, d8.l.K(next, ',', 0, 6)))));
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [kotlin.jvm.internal.s, java.lang.Object] */
    public final Long invoke() {
        ? obj = new Object();
        invoke$updateTimestamps(obj, this.this$0.getFrames());
        invoke$updateTimestamps(obj, this.this$0.getEvents());
        return Long.valueOf(obj.f20329a - this.this$0.getStart());
    }
}
