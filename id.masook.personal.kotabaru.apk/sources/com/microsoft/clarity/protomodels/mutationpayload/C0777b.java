package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.b  reason: case insensitive filesystem */
public final class C0777b extends V implements H0 {
    public C0777b() {
        super(MutationPayload$ClipPathCommandPayload.DEFAULT_INSTANCE);
    }

    public final C0777b a(int i6) {
        copyOnWrite();
        ((MutationPayload$ClipPathCommandPayload) this.instance).setOp(i6);
        return this;
    }

    public final C0777b b(int i6) {
        copyOnWrite();
        ((MutationPayload$ClipPathCommandPayload) this.instance).setPathIndex(i6);
        return this;
    }

    public final C0777b a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$ClipPathCommandPayload) this.instance).setAntiAlias(z9);
        return this;
    }
}
