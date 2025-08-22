package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.s0  reason: case insensitive filesystem */
public final class C0811s0 extends V implements C0815u0 {
    public C0811s0() {
        super(MutationPayload$PathVerb.DEFAULT_INSTANCE);
    }

    public final C0811s0 a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setRRect(mutationPayload$Rect);
        return this;
    }

    public final C0811s0 b(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setCpx2(f9);
        return this;
    }

    public final C0811s0 c(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setCpy1(f9);
        return this;
    }

    public final C0811s0 d(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setCpy2(f9);
        return this;
    }

    public final C0811s0 e(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setWeight(f9);
        return this;
    }

    public final C0811s0 f(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setX(f9);
        return this;
    }

    public final C0811s0 g(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setX1(f9);
        return this;
    }

    public final C0811s0 h(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setX2(f9);
        return this;
    }

    public final C0811s0 i(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setY(f9);
        return this;
    }

    public final C0811s0 j(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setY1(f9);
        return this;
    }

    public final C0811s0 k(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setY2(f9);
        return this;
    }

    public final C0811s0 a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setIsCCW(z9);
        return this;
    }

    public final C0811s0 a(float f9) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setCpx1(f9);
        return this;
    }

    public final C0811s0 a(C0817v0 v0Var) {
        copyOnWrite();
        ((MutationPayload$PathVerb) this.instance).setTypeEnum(v0Var);
        return this;
    }
}
