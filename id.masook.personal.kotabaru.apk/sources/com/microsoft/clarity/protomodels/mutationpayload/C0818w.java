package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;
import java.util.ArrayList;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.w  reason: case insensitive filesystem */
public final class C0818w extends V implements C0820x {
    public C0818w() {
        super(MutationPayload$DoubleList.DEFAULT_INSTANCE);
    }

    public final C0818w a(ArrayList arrayList) {
        copyOnWrite();
        ((MutationPayload$DoubleList) this.instance).addAllValue(arrayList);
        return this;
    }
}
