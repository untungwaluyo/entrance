package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class F0 extends V implements H0 {
    public F0() {
        super(MutationPayload$SaveLayerCommandPayload.DEFAULT_INSTANCE);
    }

    public final void a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$SaveLayerCommandPayload) this.instance).setBounds(mutationPayload$Rect);
    }

    public final void b(int i6) {
        copyOnWrite();
        ((MutationPayload$SaveLayerCommandPayload) this.instance).setImageFilterPaint(i6);
    }

    public final void c(int i6) {
        copyOnWrite();
        ((MutationPayload$SaveLayerCommandPayload) this.instance).setPaintIndex(i6);
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$SaveLayerCommandPayload) this.instance).setFlags(i6);
    }
}
