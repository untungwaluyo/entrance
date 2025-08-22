package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.i0  reason: case insensitive filesystem */
public final class C0792i0 extends V implements H0 {
    public C0792i0() {
        super(MutationPayload$MaskFilter.DEFAULT_INSTANCE);
    }

    public final C0792i0 a(float f9) {
        copyOnWrite();
        ((MutationPayload$MaskFilter) this.instance).setSigma(f9);
        return this;
    }

    public final C0792i0 a(int i6) {
        copyOnWrite();
        ((MutationPayload$MaskFilter) this.instance).setStyle(i6);
        return this;
    }

    public final C0792i0 a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$MaskFilter) this.instance).setRespectCTM(z9);
        return this;
    }

    public final C0792i0 a(C0796k0 k0Var) {
        copyOnWrite();
        ((MutationPayload$MaskFilter) this.instance).setTypeEnum(k0Var);
        return this;
    }
}
