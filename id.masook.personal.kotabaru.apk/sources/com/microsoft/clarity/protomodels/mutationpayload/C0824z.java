package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.z  reason: case insensitive filesystem */
public final class C0824z extends V implements H0 {
    public C0824z() {
        super(MutationPayload$DrawBehindPaintCommandPayload.DEFAULT_INSTANCE);
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawBehindPaintCommandPayload) this.instance).setPaintIndex(i6);
    }
}
