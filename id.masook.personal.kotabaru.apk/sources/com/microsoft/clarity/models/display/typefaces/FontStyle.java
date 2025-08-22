package com.microsoft.clarity.models.display.typefaces;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$FontStyle;
import kotlin.jvm.internal.k;

public final class FontStyle implements IProtoModel<MutationPayload$FontStyle> {
    private final long slant;
    private final long weight;
    private final long width;

    public FontStyle(long j, long j5, long j9) {
        this.weight = j;
        this.width = j5;
        this.slant = j9;
    }

    public final long getSlant() {
        return this.slant;
    }

    public final long getWeight() {
        return this.weight;
    }

    public final long getWidth() {
        return this.width;
    }

    public MutationPayload$FontStyle toProtobufInstance() {
        C0656b0 build = MutationPayload$FontStyle.newBuilder().a((double) this.slant).b((double) this.weight).c((double) this.width).build();
        k.e(build, "newBuilder()\n           …e())\n            .build()");
        return (MutationPayload$FontStyle) build;
    }
}
