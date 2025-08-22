package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class J extends V implements H0 {
    public J() {
        super(MutationPayload$DrawRRectCommandPayload.DEFAULT_INSTANCE);
    }

    public final J a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawRRectCommandPayload) this.instance).setRrect(mutationPayload$Rect);
        return this;
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawRRectCommandPayload) this.instance).setPaintIndex(i6);
    }
}
