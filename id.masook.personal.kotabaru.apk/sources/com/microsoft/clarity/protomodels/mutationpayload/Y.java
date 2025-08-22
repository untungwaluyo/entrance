package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0691o;
import com.google.protobuf.V;

public final class Y extends V implements Z {
    public Y() {
        super(MutationPayload$Image.DEFAULT_INSTANCE);
    }

    public final void a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$Image) this.instance).setSubset(mutationPayload$Rect);
    }

    public final void a(String str) {
        copyOnWrite();
        ((MutationPayload$Image) this.instance).setDataHash(str);
    }

    public final void a(C0691o oVar) {
        copyOnWrite();
        ((MutationPayload$Image) this.instance).setMipmap(oVar);
    }
}
