package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class A extends V implements H0 {
    public A() {
        super(MutationPayload$DrawDRRectCommandPayload.DEFAULT_INSTANCE);
    }

    public final A a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawDRRectCommandPayload) this.instance).setInner(mutationPayload$Rect);
        return this;
    }

    public final A b(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawDRRectCommandPayload) this.instance).setOuter(mutationPayload$Rect);
        return this;
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawDRRectCommandPayload) this.instance).setPaintIndex(i6);
    }
}
