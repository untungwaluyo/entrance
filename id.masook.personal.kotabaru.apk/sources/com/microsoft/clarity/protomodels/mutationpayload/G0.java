package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class G0 extends V implements H0 {
    public G0() {
        super(MutationPayload$ScaleCommandPayload.DEFAULT_INSTANCE);
    }

    public final G0 a(float f9) {
        copyOnWrite();
        ((MutationPayload$ScaleCommandPayload) this.instance).setSx(f9);
        return this;
    }

    public final G0 b(float f9) {
        copyOnWrite();
        ((MutationPayload$ScaleCommandPayload) this.instance).setSy(f9);
        return this;
    }
}
