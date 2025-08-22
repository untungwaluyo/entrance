package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class E extends V implements H0 {
    public E() {
        super(MutationPayload$DrawImageRectCommandPayload.DEFAULT_INSTANCE);
    }

    public final E a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawImageRectCommandPayload) this.instance).setDst(mutationPayload$Rect);
        return this;
    }

    public final void b(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawImageRectCommandPayload) this.instance).setSrc(mutationPayload$Rect);
    }

    public final void c(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageRectCommandPayload) this.instance).setMaskedHeight(i6);
    }

    public final void d(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageRectCommandPayload) this.instance).setMaskedWidth(i6);
    }

    public final void e(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageRectCommandPayload) this.instance).setPaintIndex(i6);
    }

    public final E a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageRectCommandPayload) this.instance).setConstraint(i6);
        return this;
    }

    public final void b(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageRectCommandPayload) this.instance).setImageIndex(i6);
    }

    public final void a(MutationPayload$Sampling mutationPayload$Sampling) {
        copyOnWrite();
        ((MutationPayload$DrawImageRectCommandPayload) this.instance).setSampling(mutationPayload$Sampling);
    }

    public final void a(MutationPayload$Color4f mutationPayload$Color4f) {
        copyOnWrite();
        ((MutationPayload$DrawImageRectCommandPayload) this.instance).setMaskedColor(mutationPayload$Color4f);
    }
}
