package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class F extends V implements H0 {
    public F() {
        super(MutationPayload$DrawOvalCommandPayload.DEFAULT_INSTANCE);
    }

    public final F a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawOvalCommandPayload) this.instance).setRect(mutationPayload$Rect);
        return this;
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawOvalCommandPayload) this.instance).setPaintIndex(i6);
    }
}
