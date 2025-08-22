package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class O extends V implements H0 {
    public O() {
        super(MutationPayload$DrawViewContentStartAnnotationCommandPayload.DEFAULT_INSTANCE);
    }

    public final O a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawViewContentStartAnnotationCommandPayload) this.instance).setId(i6);
        return this;
    }
}
