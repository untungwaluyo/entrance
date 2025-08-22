package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;
import java.util.List;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.f0  reason: case insensitive filesystem */
public final class C0786f0 extends V implements H0 {
    public C0786f0() {
        super(MutationPayload$Looper.DEFAULT_INSTANCE);
    }

    public final C0786f0 a(List list) {
        copyOnWrite();
        ((MutationPayload$Looper) this.instance).addAllLayers(list);
        return this;
    }

    public final C0786f0 a(C0790h0 h0Var) {
        copyOnWrite();
        ((MutationPayload$Looper) this.instance).setTypeEnum(h0Var);
        return this;
    }
}
