package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.G;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawPaintCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawPaint extends PaintableCommand {
    private final DisplayCommandType type = DisplayCommandType.DrawPaint;

    public DrawPaint(Integer num) {
        super(num);
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        G newBuilder = MutationPayload$DrawPaintCommandPayload.newBuilder();
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            newBuilder.a(paintIndex.intValue());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawPaintCommandPayload) newBuilder.build()).build();
        k.e(build, "newBuilder()\n           …d())\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
