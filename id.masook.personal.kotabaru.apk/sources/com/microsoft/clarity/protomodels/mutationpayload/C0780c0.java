package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.c0  reason: case insensitive filesystem */
public final class C0780c0 extends V implements C0784e0 {
    public C0780c0() {
        super(MutationPayload$Layer.DEFAULT_INSTANCE);
    }

    public final C0780c0 a(MutationPayload$LayerInfo mutationPayload$LayerInfo) {
        copyOnWrite();
        ((MutationPayload$Layer) this.instance).setLayerInfo(mutationPayload$LayerInfo);
        return this;
    }

    public final C0780c0 a(MutationPayload$Paint mutationPayload$Paint) {
        copyOnWrite();
        ((MutationPayload$Layer) this.instance).setPaint(mutationPayload$Paint);
        return this;
    }
}
