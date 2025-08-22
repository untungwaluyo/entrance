package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.y0  reason: case insensitive filesystem */
public final class C0823y0 extends V implements H0 {
    public C0823y0() {
        super(MutationPayload$Rect.DEFAULT_INSTANCE);
    }

    public final C0823y0 a(float f9) {
        copyOnWrite();
        ((MutationPayload$Rect) this.instance).setBottom(f9);
        return this;
    }

    public final C0823y0 b(float f9) {
        copyOnWrite();
        ((MutationPayload$Rect) this.instance).setLeft(f9);
        return this;
    }

    public final C0823y0 c(float f9) {
        copyOnWrite();
        ((MutationPayload$Rect) this.instance).setRight(f9);
        return this;
    }

    public final C0823y0 d(float f9) {
        copyOnWrite();
        ((MutationPayload$Rect) this.instance).setTop(f9);
        return this;
    }

    public final void a(MutationPayload$FloatList mutationPayload$FloatList) {
        copyOnWrite();
        ((MutationPayload$Rect) this.instance).addRadii(mutationPayload$FloatList);
    }
}
