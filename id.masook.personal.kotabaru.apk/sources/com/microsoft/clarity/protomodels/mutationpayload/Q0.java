package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class Q0 extends V implements H0 {
    public Q0() {
        super(MutationPayload$TranslateCommandPayload.DEFAULT_INSTANCE);
    }

    public final Q0 a(float f9) {
        copyOnWrite();
        ((MutationPayload$TranslateCommandPayload) this.instance).setLeft(f9);
        return this;
    }

    public final Q0 b(float f9) {
        copyOnWrite();
        ((MutationPayload$TranslateCommandPayload) this.instance).setTop(f9);
        return this;
    }
}
