package com.microsoft.clarity.models.display.typefaces;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$FontCoordinate;
import kotlin.jvm.internal.k;

public final class FontCoordinate implements IProtoModel<MutationPayload$FontCoordinate> {
    private final String axis;
    private final float value;

    public FontCoordinate(String str, float f9) {
        k.f(str, "axis");
        this.axis = str;
        this.value = f9;
    }

    public final String getAxis() {
        return this.axis;
    }

    public final float getValue() {
        return this.value;
    }

    public MutationPayload$FontCoordinate toProtobufInstance() {
        C0656b0 build = MutationPayload$FontCoordinate.newBuilder().a(this.axis).a(this.value).build();
        k.e(build, "newBuilder()\n           …lue)\n            .build()");
        return (MutationPayload$FontCoordinate) build;
    }
}
