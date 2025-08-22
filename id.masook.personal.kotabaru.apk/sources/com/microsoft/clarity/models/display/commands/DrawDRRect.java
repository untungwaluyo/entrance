package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.RRect;
import com.microsoft.clarity.protomodels.mutationpayload.A;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawDRRectCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawDRRect extends PaintableCommand {
    private final RRect inner;
    private final RRect outer;
    private final DisplayCommandType type = DisplayCommandType.DrawDRRect;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawDRRect(RRect rRect, RRect rRect2, Integer num) {
        super(num);
        k.f(rRect, "outer");
        k.f(rRect2, "inner");
        this.outer = rRect;
        this.inner = rRect2;
    }

    public final RRect getInner() {
        return this.inner;
    }

    public final RRect getOuter() {
        return this.outer;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        A a3 = MutationPayload$DrawDRRectCommandPayload.newBuilder().b(this.outer.toProtobufInstance()).a(this.inner.toProtobufInstance());
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            a3.a(paintIndex.intValue());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawDRRectCommandPayload) a3.build()).build();
        k.e(build, "newBuilder()\n           …d())\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
