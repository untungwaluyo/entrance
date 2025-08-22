package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class C extends V implements H0 {
    public C() {
        super(MutationPayload$DrawImageLatticeCommandPayload.DEFAULT_INSTANCE);
    }

    public final C a(MutationPayload$Lattice mutationPayload$Lattice) {
        copyOnWrite();
        ((MutationPayload$DrawImageLatticeCommandPayload) this.instance).setLattice(mutationPayload$Lattice);
        return this;
    }

    public final void b(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageLatticeCommandPayload) this.instance).setMaskedHeight(i6);
    }

    public final void c(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageLatticeCommandPayload) this.instance).setMaskedWidth(i6);
    }

    public final void d(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageLatticeCommandPayload) this.instance).setPaintIndex(i6);
    }

    public final C a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawImageLatticeCommandPayload) this.instance).setDst(mutationPayload$Rect);
        return this;
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawImageLatticeCommandPayload) this.instance).setImageIndex(i6);
    }

    public final void a(double d9) {
        copyOnWrite();
        ((MutationPayload$DrawImageLatticeCommandPayload) this.instance).setFilterMode(d9);
    }

    public final void a(MutationPayload$Color4f mutationPayload$Color4f) {
        copyOnWrite();
        ((MutationPayload$DrawImageLatticeCommandPayload) this.instance).setMaskedColor(mutationPayload$Color4f);
    }
}
