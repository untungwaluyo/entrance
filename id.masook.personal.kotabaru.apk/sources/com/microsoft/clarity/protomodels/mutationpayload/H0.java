package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;

public final class H0 extends V implements com.google.protobuf.H0 {
    public H0() {
        super(MutationPayload$SetMatrix44CommandPayload.DEFAULT_INSTANCE);
    }

    public final H0 a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$SetMatrix44CommandPayload) this.instance).addAllMatrix(iterable);
        return this;
    }
}
