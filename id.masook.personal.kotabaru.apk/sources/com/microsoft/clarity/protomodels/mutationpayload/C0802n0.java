package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;
import java.util.List;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.n0  reason: case insensitive filesystem */
public final class C0802n0 extends V implements C0809r0 {
    public C0802n0() {
        super(MutationPayload$Path.DEFAULT_INSTANCE);
    }

    public final C0802n0 a(int i6) {
        copyOnWrite();
        ((MutationPayload$Path) this.instance).setFillType(i6);
        return this;
    }

    public final C0802n0 a(List list) {
        copyOnWrite();
        ((MutationPayload$Path) this.instance).addAllVerbs(list);
        return this;
    }
}
