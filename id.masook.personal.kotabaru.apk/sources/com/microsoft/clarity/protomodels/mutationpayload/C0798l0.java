package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.l0  reason: case insensitive filesystem */
public final class C0798l0 extends V implements C0800m0 {
    public C0798l0() {
        super(MutationPayload$Paint.DEFAULT_INSTANCE);
    }

    public final C0798l0 a(MutationPayload$Color4f mutationPayload$Color4f) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setColor(mutationPayload$Color4f);
        return this;
    }

    public final C0798l0 b(double d9) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setStrokeCap(d9);
        return this;
    }

    public final C0798l0 c(double d9) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setStrokeJoin(d9);
        return this;
    }

    public final C0798l0 d(double d9) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setStyle(d9);
        return this;
    }

    public final C0798l0 a(double d9) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setBlendMode(d9);
        return this;
    }

    public final C0798l0 b(float f9) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setStrokeWidth(f9);
        return this;
    }

    public final C0798l0 a(float f9) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setStrokeMiter(f9);
        return this;
    }

    public final C0798l0 b(boolean z9) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setDither(z9);
        return this;
    }

    public final C0798l0 a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setAntiAlias(z9);
        return this;
    }

    public final void a(MutationPayload$ColorFilter mutationPayload$ColorFilter) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setColorFilter(mutationPayload$ColorFilter);
    }

    public final void a(MutationPayload$MaskFilter mutationPayload$MaskFilter) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setMaskFilter(mutationPayload$MaskFilter);
    }

    public final void a(MutationPayload$Shader mutationPayload$Shader) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setShader(mutationPayload$Shader);
    }

    public final void a(MutationPayload$Looper mutationPayload$Looper) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setLooper(mutationPayload$Looper);
    }

    public final void a(MutationPayload$PathEffect mutationPayload$PathEffect) {
        copyOnWrite();
        ((MutationPayload$Paint) this.instance).setPathEffect(mutationPayload$PathEffect);
    }
}
