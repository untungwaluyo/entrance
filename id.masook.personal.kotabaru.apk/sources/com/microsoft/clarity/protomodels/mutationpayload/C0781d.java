package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.d  reason: case insensitive filesystem */
public final class C0781d extends V implements H0 {
    public C0781d() {
        super(MutationPayload$ClipRectCommandPayload.DEFAULT_INSTANCE);
    }

    public final C0781d a(int i6) {
        copyOnWrite();
        ((MutationPayload$ClipRectCommandPayload) this.instance).setOp(i6);
        return this;
    }

    public final C0781d a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$ClipRectCommandPayload) this.instance).setAntiAlias(z9);
        return this;
    }

    public final C0781d a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$ClipRectCommandPayload) this.instance).setRect(mutationPayload$Rect);
        return this;
    }
}
