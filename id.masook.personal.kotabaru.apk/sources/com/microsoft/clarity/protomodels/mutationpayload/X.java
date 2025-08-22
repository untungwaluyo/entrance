package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class X extends V implements H0 {
    public X() {
        super(MutationPayload$FontStyle.DEFAULT_INSTANCE);
    }

    public final X a(double d9) {
        copyOnWrite();
        ((MutationPayload$FontStyle) this.instance).setSlant(d9);
        return this;
    }

    public final X b(double d9) {
        copyOnWrite();
        ((MutationPayload$FontStyle) this.instance).setWeight(d9);
        return this;
    }

    public final X c(double d9) {
        copyOnWrite();
        ((MutationPayload$FontStyle) this.instance).setWidth(d9);
        return this;
    }
}
