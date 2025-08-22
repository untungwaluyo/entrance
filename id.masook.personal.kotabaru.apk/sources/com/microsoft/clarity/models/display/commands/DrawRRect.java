package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.RRect;
import com.microsoft.clarity.protomodels.mutationpayload.J;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawRRectCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawRRect extends PaintableCommand {
    private final RRect rrect;
    private final DisplayCommandType type = DisplayCommandType.DrawRRect;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawRRect(RRect rRect, Integer num) {
        super(num);
        k.f(rRect, "rrect");
        this.rrect = rRect;
    }

    public final RRect getRrect() {
        return this.rrect;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        J a3 = MutationPayload$DrawRRectCommandPayload.newBuilder().a(this.rrect.toProtobufInstance());
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            a3.a(paintIndex.intValue());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawRRectCommandPayload) a3.build()).build();
        k.e(build, "newBuilder()\n           …d())\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
