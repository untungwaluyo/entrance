package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.a0  reason: case insensitive filesystem */
public final class C0776a0 extends V implements H0 {
    public C0776a0() {
        super(MutationPayload$IntList.DEFAULT_INSTANCE);
    }

    public final C0776a0 a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$IntList) this.instance).addAllValue(iterable);
        return this;
    }
}
