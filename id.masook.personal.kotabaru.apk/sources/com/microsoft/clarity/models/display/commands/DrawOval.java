package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.Rect;
import com.microsoft.clarity.protomodels.mutationpayload.F;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawOvalCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawOval extends PaintableCommand {
    private final Rect rect;
    private final DisplayCommandType type = DisplayCommandType.DrawOval;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawOval(Rect rect2, Integer num) {
        super(num);
        k.f(rect2, "rect");
        this.rect = rect2;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        F a3 = MutationPayload$DrawOvalCommandPayload.newBuilder().a(this.rect.toProtobufInstance());
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            a3.a(paintIndex.intValue());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawOvalCommandPayload) a3.build()).build();
        k.e(build, "newBuilder()\n           …d())\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
