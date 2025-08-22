package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class M extends V implements H0 {
    public M() {
        super(MutationPayload$DrawVerticesCommandPayload.DEFAULT_INSTANCE);
    }

    public final M a(double d9) {
        copyOnWrite();
        ((MutationPayload$DrawVerticesCommandPayload) this.instance).setMode(d9);
        return this;
    }

    public final M b(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawVerticesCommandPayload) this.instance).setVerticesIndex(i6);
        return this;
    }

    public final void a(MutationPayload$FloatList mutationPayload$FloatList) {
        copyOnWrite();
        ((MutationPayload$DrawVerticesCommandPayload) this.instance).addBones(mutationPayload$FloatList);
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawVerticesCommandPayload) this.instance).setPaintIndex(i6);
    }
}
