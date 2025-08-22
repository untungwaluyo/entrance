package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class P extends V implements H0 {
    public P() {
        super(MutationPayload$DrawViewEndAnnotationCommandPayload.DEFAULT_INSTANCE);
    }

    public final P a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawViewEndAnnotationCommandPayload) this.instance).setId(i6);
        return this;
    }
}
