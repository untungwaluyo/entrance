package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class I0 extends V implements H0 {
    public I0() {
        super(MutationPayload$SetMatrixCommandPayload.DEFAULT_INSTANCE);
    }

    public final I0 a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$SetMatrixCommandPayload) this.instance).addAllMatrix(iterable);
        return this;
    }
}
