package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class G extends V implements H0 {
    public G() {
        super(MutationPayload$DrawPaintCommandPayload.DEFAULT_INSTANCE);
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawPaintCommandPayload) this.instance).setPaintIndex(i6);
    }
}
