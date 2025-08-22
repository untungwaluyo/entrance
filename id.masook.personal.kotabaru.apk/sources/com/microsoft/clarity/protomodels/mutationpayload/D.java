package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class D extends V implements H0 {
    public D() {
        super(MutationPayload$DrawImageNineCommandPayload.DEFAULT_INSTANCE);
    }

    public final D a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawImageNineCommandPayload) this.instance).setCenter(mutationPayload$Rect);
        return this;
    }

    public final D b(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawImageNineCommandPayload) this.instance).setDst(mutationPayload$Rect);
        return this;
    }

    public final void c(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageNineCommandPayload) this.instance).setMaskedWidth(i6);
    }

    public final void d(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageNineCommandPayload) this.instance).setPaintIndex(i6);
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageNineCommandPayload) this.instance).setImageIndex(i6);
    }

    public final void b(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageNineCommandPayload) this.instance).setMaskedHeight(i6);
    }

    public final void a(MutationPayload$Color4f mutationPayload$Color4f) {
        copyOnWrite();
        ((MutationPayload$DrawImageNineCommandPayload) this.instance).setMaskedColor(mutationPayload$Color4f);
    }
}
