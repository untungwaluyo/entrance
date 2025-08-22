package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.o0  reason: case insensitive filesystem */
public final class C0804o0 extends V implements H0 {
    public C0804o0() {
        super(MutationPayload$PathEffect.DEFAULT_INSTANCE);
    }

    public final C0804o0 a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$PathEffect) this.instance).addAllIntervals(iterable);
        return this;
    }

    public final C0804o0 b(float f9) {
        copyOnWrite();
        ((MutationPayload$PathEffect) this.instance).setPhase(f9);
        return this;
    }

    public final C0804o0 c(float f9) {
        copyOnWrite();
        ((MutationPayload$PathEffect) this.instance).setRadius(f9);
        return this;
    }

    public final C0804o0 a(float f9) {
        copyOnWrite();
        ((MutationPayload$PathEffect) this.instance).setAdvance(f9);
        return this;
    }

    public final C0804o0 a(long j) {
        copyOnWrite();
        ((MutationPayload$PathEffect) this.instance).setStyle(j);
        return this;
    }

    public final C0804o0 a(MutationPayload$Path mutationPayload$Path) {
        copyOnWrite();
        ((MutationPayload$PathEffect) this.instance).setPath(mutationPayload$Path);
        return this;
    }

    public final C0804o0 a(C0808q0 q0Var) {
        copyOnWrite();
        ((MutationPayload$PathEffect) this.instance).setTypeEnum(q0Var);
        return this;
    }
}
