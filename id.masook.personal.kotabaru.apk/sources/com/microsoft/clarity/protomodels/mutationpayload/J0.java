package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;
import java.util.List;

public final class J0 extends V implements H0 {
    public J0() {
        super(MutationPayload$Shader.DEFAULT_INSTANCE);
    }

    public final J0 a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setRaw(z9);
        return this;
    }

    public final J0 b(double d9) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setTX(d9);
        return this;
    }

    public final J0 c(double d9) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setTY(d9);
        return this;
    }

    public final J0 d(double d9) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setTileMode(d9);
        return this;
    }

    public final void a(MutationPayload$Sampling mutationPayload$Sampling) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setSampling(mutationPayload$Sampling);
    }

    public final J0 b(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).addAllMatrix(iterable);
        return this;
    }

    public final void c(int i6) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setMaskedWidth(i6);
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setImageIndex(i6);
    }

    public final void b(int i6) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setMaskedHeight(i6);
    }

    public final J0 c(MutationPayload$Point mutationPayload$Point) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setStart(mutationPayload$Point);
        return this;
    }

    public final J0 a(double d9) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setGradFlags(d9);
        return this;
    }

    public final void b(MutationPayload$Color4f mutationPayload$Color4f) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setMaskedColor(mutationPayload$Color4f);
    }

    public final void c(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).addAllPos(iterable);
    }

    public final J0 a(List list) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).addAllColors(list);
        return this;
    }

    public final J0 b(MutationPayload$Point mutationPayload$Point) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setEnd(mutationPayload$Point);
        return this;
    }

    public final J0 c(float f9) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setStartAngle(f9);
        return this;
    }

    public final void a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).addAllLocalMatrix(iterable);
    }

    public final J0 b(float f9) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setRadius(f9);
        return this;
    }

    public final J0 a(MutationPayload$Point mutationPayload$Point) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setCenter(mutationPayload$Point);
        return this;
    }

    public final J0 a(float f9) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setEndAngle(f9);
        return this;
    }

    public final void a(MutationPayload$Shader mutationPayload$Shader) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setShader(mutationPayload$Shader);
    }

    public final J0 a(MutationPayload$Color4f mutationPayload$Color4f) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setColor4F(mutationPayload$Color4f);
        return this;
    }

    public final void a(MutationPayload$IntList mutationPayload$IntList) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setColor4FSpaceData(mutationPayload$IntList);
    }

    public final J0 a(L0 l02) {
        copyOnWrite();
        ((MutationPayload$Shader) this.instance).setTypeEnum(l02);
        return this;
    }
}
