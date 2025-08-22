package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.d0  reason: case insensitive filesystem */
public final class C0782d0 extends V implements H0 {
    public C0782d0() {
        super(MutationPayload$LayerInfo.DEFAULT_INSTANCE);
    }

    public final C0782d0 a(int i6) {
        copyOnWrite();
        ((MutationPayload$LayerInfo) this.instance).setColorMode(i6);
        return this;
    }

    public final C0782d0 b(int i6) {
        copyOnWrite();
        ((MutationPayload$LayerInfo) this.instance).setPaintBits(i6);
        return this;
    }

    public final C0782d0 a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$LayerInfo) this.instance).addAllOffset(iterable);
        return this;
    }

    public final C0782d0 a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$LayerInfo) this.instance).setPostTranslate(z9);
        return this;
    }
}
