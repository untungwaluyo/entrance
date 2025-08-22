package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class D0 extends V implements H0 {
    public D0() {
        super(MutationPayload$SaveBehindCommandPayload.DEFAULT_INSTANCE);
    }

    public final D0 a(int i6) {
        copyOnWrite();
        ((MutationPayload$SaveBehindCommandPayload) this.instance).setFlags(i6);
        return this;
    }

    public final void a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$SaveBehindCommandPayload) this.instance).setSubset(mutationPayload$Rect);
    }
}
