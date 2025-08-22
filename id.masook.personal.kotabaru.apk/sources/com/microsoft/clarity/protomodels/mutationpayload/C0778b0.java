package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;
import java.util.ArrayList;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.b0  reason: case insensitive filesystem */
public final class C0778b0 extends V implements H0 {
    public C0778b0() {
        super(MutationPayload$Lattice.DEFAULT_INSTANCE);
    }

    public final C0778b0 a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$Lattice) this.instance).setBounds(mutationPayload$Rect);
        return this;
    }

    public final C0778b0 b(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$Lattice) this.instance).addAllXDivs(iterable);
        return this;
    }

    public final C0778b0 c(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$Lattice) this.instance).addAllYDivs(iterable);
        return this;
    }

    public final C0778b0 a(ArrayList arrayList) {
        copyOnWrite();
        ((MutationPayload$Lattice) this.instance).addAllColors(arrayList);
        return this;
    }

    public final C0778b0 a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$Lattice) this.instance).addAllRectType(iterable);
        return this;
    }
}
