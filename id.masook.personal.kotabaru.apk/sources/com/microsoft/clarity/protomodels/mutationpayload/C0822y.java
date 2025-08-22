package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

/* renamed from: com.microsoft.clarity.protomodels.mutationpayload.y  reason: case insensitive filesystem */
public final class C0822y extends V implements H0 {
    public C0822y() {
        super(MutationPayload$DrawArcCommandPayload.DEFAULT_INSTANCE);
    }

    public final C0822y a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$DrawArcCommandPayload) this.instance).setRect(mutationPayload$Rect);
        return this;
    }

    public final C0822y b(float f9) {
        copyOnWrite();
        ((MutationPayload$DrawArcCommandPayload) this.instance).setSweepAngle(f9);
        return this;
    }

    public final C0822y a(float f9) {
        copyOnWrite();
        ((MutationPayload$DrawArcCommandPayload) this.instance).setStartAngle(f9);
        return this;
    }

    public final C0822y a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$DrawArcCommandPayload) this.instance).setUseCenter(z9);
        return this;
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawArcCommandPayload) this.instance).setPaintIndex(i6);
    }
}
