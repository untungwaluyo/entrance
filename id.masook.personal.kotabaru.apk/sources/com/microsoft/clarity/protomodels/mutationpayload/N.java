package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class N extends V implements H0 {
    public N() {
        super(MutationPayload$DrawViewContentEndAnnotationCommandPayload.DEFAULT_INSTANCE);
    }

    public final N a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawViewContentEndAnnotationCommandPayload) this.instance).setId(i6);
        return this;
    }
}
