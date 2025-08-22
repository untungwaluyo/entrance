package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.e  reason: case insensitive filesystem */
public final class C0783e extends V implements C0785f {
    public C0783e() {
        super(MutationPayload$Color4f.DEFAULT_INSTANCE);
    }

    public final C0783e a(float f9) {
        copyOnWrite();
        ((MutationPayload$Color4f) this.instance).setA(f9);
        return this;
    }

    public final C0783e b(float f9) {
        copyOnWrite();
        ((MutationPayload$Color4f) this.instance).setB(f9);
        return this;
    }

    public final C0783e c(float f9) {
        copyOnWrite();
        ((MutationPayload$Color4f) this.instance).setG(f9);
        return this;
    }

    public final C0783e d(float f9) {
        copyOnWrite();
        ((MutationPayload$Color4f) this.instance).setR(f9);
        return this;
    }
}
