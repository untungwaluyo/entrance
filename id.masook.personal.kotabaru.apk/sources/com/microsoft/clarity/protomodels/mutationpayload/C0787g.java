package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.g  reason: case insensitive filesystem */
public final class C0787g extends V implements H0 {
    public C0787g() {
        super(MutationPayload$ColorFilter.DEFAULT_INSTANCE);
    }

    public final void a(double d9) {
        copyOnWrite();
        ((MutationPayload$ColorFilter) this.instance).setColor(d9);
    }

    public final C0787g b(double d9) {
        copyOnWrite();
        ((MutationPayload$ColorFilter) this.instance).setMode(d9);
        return this;
    }

    public final void a(MutationPayload$Color4f mutationPayload$Color4f) {
        copyOnWrite();
        ((MutationPayload$ColorFilter) this.instance).setColor4F(mutationPayload$Color4f);
    }

    public final void b(boolean z9) {
        copyOnWrite();
        ((MutationPayload$ColorFilter) this.instance).setIsRowMajor(z9);
    }

    public final C0787g a(MutationPayload$FloatList mutationPayload$FloatList) {
        copyOnWrite();
        ((MutationPayload$ColorFilter) this.instance).setMatrix(mutationPayload$FloatList);
        return this;
    }

    public final void a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$ColorFilter) this.instance).setIsRgba(z9);
    }

    public final C0787g a(C0791i iVar) {
        copyOnWrite();
        ((MutationPayload$ColorFilter) this.instance).setTypeEnum(iVar);
        return this;
    }
}
