package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class L extends V implements H0 {
    public L() {
        super(MutationPayload$DrawTextBlobCommandPayload.DEFAULT_INSTANCE);
    }

    public final L a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawTextBlobCommandPayload) this.instance).setBlobIndex(i6);
        return this;
    }

    public final L b(float f9) {
        copyOnWrite();
        ((MutationPayload$DrawTextBlobCommandPayload) this.instance).setY(f9);
        return this;
    }

    public final L a(float f9) {
        copyOnWrite();
        ((MutationPayload$DrawTextBlobCommandPayload) this.instance).setX(f9);
        return this;
    }

    public final void b(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawTextBlobCommandPayload) this.instance).setPaintIndex(i6);
    }
}
