package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class H extends V implements H0 {
    public H() {
        super(MutationPayload$DrawPathCommandPayload.DEFAULT_INSTANCE);
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawPathCommandPayload) this.instance).setPaintIndex(i6);
    }

    public final H b(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawPathCommandPayload) this.instance).setPathIndex(i6);
        return this;
    }
}
