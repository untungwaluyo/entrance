package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$TranslateCommandPayload;
import kotlin.jvm.internal.k;

public final class Translate extends DisplayCommand {
    private final float left;
    private final float top;
    private final DisplayCommandType type = DisplayCommandType.Translate;

    public Translate(float f9, float f10) {
        this.left = f9;
        this.top = f10;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getTop() {
        return this.top;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$TranslateCommandPayload) MutationPayload$TranslateCommandPayload.newBuilder().a(this.left).b(this.top).build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
