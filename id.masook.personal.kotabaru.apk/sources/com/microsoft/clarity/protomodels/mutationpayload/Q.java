package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class Q extends V implements H0 {
    public Q() {
        super(MutationPayload$DrawViewStartAnnotationCommandPayload.DEFAULT_INSTANCE);
    }

    public final Q a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawViewStartAnnotationCommandPayload) this.instance).setId(i6);
        return this;
    }
}
