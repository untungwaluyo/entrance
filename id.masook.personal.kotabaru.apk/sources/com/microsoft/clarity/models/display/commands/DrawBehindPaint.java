package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.C0824z;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawBehindPaintCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawBehindPaint extends PaintableCommand {
    private final DisplayCommandType type = DisplayCommandType.DrawBehindPaint;

    public DrawBehindPaint(Integer num) {
        super(num);
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        C0824z newBuilder = MutationPayload$DrawBehindPaintCommandPayload.newBuilder();
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            newBuilder.a(paintIndex.intValue());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawBehindPaintCommandPayload) newBuilder.build()).build();
        k.e(build, "newBuilder()\n           …d())\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
