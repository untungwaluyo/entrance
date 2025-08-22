package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.Rect;
import com.microsoft.clarity.protomodels.mutationpayload.K;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawRectCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawRect extends PaintableCommand {
    private final Rect rect;
    private final DisplayCommandType type = DisplayCommandType.DrawRect;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawRect(Rect rect2, Integer num) {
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
        K a3 = MutationPayload$DrawRectCommandPayload.newBuilder().a(this.rect.toProtobufInstance());
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            a3.a(paintIndex.intValue());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawRectCommandPayload) a3.build()).build();
        k.e(build, "newBuilder()\n           …d())\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
