package com.microsoft.clarity.protomodels.mutationpayload;

public final class V extends com.google.protobuf.V implements W {
    public V() {
        super(MutationPayload$FontCoordinate.DEFAULT_INSTANCE);
    }

    public final V a(String str) {
        copyOnWrite();
        ((MutationPayload$FontCoordinate) this.instance).setAxis(str);
        return this;
    }

    public final V a(float f9) {
        copyOnWrite();
        ((MutationPayload$FontCoordinate) this.instance).setValue(f9);
        return this;
    }
}
