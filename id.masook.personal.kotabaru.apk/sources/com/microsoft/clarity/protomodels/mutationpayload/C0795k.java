package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.k  reason: case insensitive filesystem */
public final class C0795k extends V implements H0 {
    public C0795k() {
        super(MutationPayload$ConcatCommandPayload.DEFAULT_INSTANCE);
    }

    public final C0795k a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$ConcatCommandPayload) this.instance).addAllMatrix(iterable);
        return this;
    }
}
