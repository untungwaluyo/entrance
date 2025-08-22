package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class B extends V implements H0 {
    public B() {
        super(MutationPayload$DrawImageCommandPayload.DEFAULT_INSTANCE);
    }

    public final B a(float f9) {
        copyOnWrite();
        ((MutationPayload$DrawImageCommandPayload) this.instance).setX(f9);
        return this;
    }

    public final B b(float f9) {
        copyOnWrite();
        ((MutationPayload$DrawImageCommandPayload) this.instance).setY(f9);
        return this;
    }

    public final void c(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageCommandPayload) this.instance).setMaskedWidth(i6);
    }

    public final void d(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageCommandPayload) this.instance).setPaintIndex(i6);
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageCommandPayload) this.instance).setImageIndex(i6);
    }

    public final void b(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageCommandPayload) this.instance).setMaskedHeight(i6);
    }

    public final void a(MutationPayload$Sampling mutationPayload$Sampling) {
        copyOnWrite();
        ((MutationPayload$DrawImageCommandPayload) this.instance).setSampling(mutationPayload$Sampling);
    }

    public final void a(MutationPayload$Color4f mutationPayload$Color4f) {
        copyOnWrite();
        ((MutationPayload$DrawImageCommandPayload) this.instance).setMaskedColor(mutationPayload$Color4f);
    }
}
