package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.w0  reason: case insensitive filesystem */
public final class C0819w0 extends V implements C0821x0 {
    public C0819w0() {
        super(MutationPayload$Point.DEFAULT_INSTANCE);
    }

    public final C0819w0 a(float f9) {
        copyOnWrite();
        ((MutationPayload$Point) this.instance).setX(f9);
        return this;
    }

    public final C0819w0 b(float f9) {
        copyOnWrite();
        ((MutationPayload$Point) this.instance).setY(f9);
        return this;
    }
}
