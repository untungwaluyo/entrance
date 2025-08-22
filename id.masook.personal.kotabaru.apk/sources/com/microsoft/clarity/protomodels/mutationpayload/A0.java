package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class A0 extends V implements H0 {
    public A0() {
        super(MutationPayload$Sampling.DEFAULT_INSTANCE);
    }

    public final A0 a(float f9) {
        copyOnWrite();
        ((MutationPayload$Sampling) this.instance).setB(f9);
        return this;
    }

    public final A0 b(float f9) {
        copyOnWrite();
        ((MutationPayload$Sampling) this.instance).setC(f9);
        return this;
    }

    public final A0 c(int i6) {
        copyOnWrite();
        ((MutationPayload$Sampling) this.instance).setMipmap(i6);
        return this;
    }

    public final A0 a(int i6) {
        copyOnWrite();
        ((MutationPayload$Sampling) this.instance).setFilter(i6);
        return this;
    }

    public final A0 b(int i6) {
        copyOnWrite();
        ((MutationPayload$Sampling) this.instance).setMaxAniso(i6);
        return this;
    }

    public final A0 a(C0 c02) {
        copyOnWrite();
        ((MutationPayload$Sampling) this.instance).setTypeEnum(c02);
        return this;
    }
}
