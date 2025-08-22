package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$ScaleCommandPayload;
import kotlin.jvm.internal.k;

public final class Scale extends DisplayCommand {
    private final float sx;
    private final float sy;
    private final DisplayCommandType type = DisplayCommandType.Scale;

    public Scale(float f9, float f10) {
        this.sx = f9;
        this.sy = f10;
    }

    public final float getSx() {
        return this.sx;
    }

    public final float getSy() {
        return this.sy;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$ScaleCommandPayload) MutationPayload$ScaleCommandPayload.newBuilder().a(this.sx).b(this.sy).build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
