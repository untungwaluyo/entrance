package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.c  reason: case insensitive filesystem */
public final class C0779c extends V implements H0 {
    public C0779c() {
        super(MutationPayload$ClipRRectCommandPayload.DEFAULT_INSTANCE);
    }

    public final C0779c a(int i6) {
        copyOnWrite();
        ((MutationPayload$ClipRRectCommandPayload) this.instance).setOp(i6);
        return this;
    }

    public final C0779c a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$ClipRRectCommandPayload) this.instance).setAntiAlias(z9);
        return this;
    }

    public final C0779c a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$ClipRRectCommandPayload) this.instance).setRrect(mutationPayload$Rect);
        return this;
    }
}
