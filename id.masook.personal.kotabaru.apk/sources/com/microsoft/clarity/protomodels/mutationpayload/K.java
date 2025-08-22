package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class K extends V implements H0 {
    public K() {
        super(MutationPayload$DrawRectCommandPayload.DEFAULT_INSTANCE);
    }

    public final K a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawRectCommandPayload) this.instance).setRect(mutationPayload$Rect);
        return this;
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawRectCommandPayload) this.instance).setPaintIndex(i6);
    }
}
