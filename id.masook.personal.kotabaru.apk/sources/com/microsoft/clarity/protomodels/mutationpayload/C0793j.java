package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.j  reason: case insensitive filesystem */
public final class C0793j extends V implements H0 {
    public C0793j() {
        super(MutationPayload$Concat44CommandPayload.DEFAULT_INSTANCE);
    }

    public final C0793j a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$Concat44CommandPayload) this.instance).addAllMatrix(iterable);
        return this;
    }
}
