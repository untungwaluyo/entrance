package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.Rect;
import com.microsoft.clarity.protomodels.mutationpayload.C0822y;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawArcCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawArc extends PaintableCommand {
    private final Rect rect;
    private final float startAngle;
    private final float sweepAngle;
    private final DisplayCommandType type = DisplayCommandType.DrawArc;
    private final boolean useCenter;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawArc(Rect rect2, float f9, float f10, boolean z9, Integer num) {
        super(num);
        k.f(rect2, "rect");
        this.rect = rect2;
        this.startAngle = f9;
        this.sweepAngle = f10;
        this.useCenter = z9;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public final float getStartAngle() {
        return this.startAngle;
    }

    public final float getSweepAngle() {
        return this.sweepAngle;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public final boolean getUseCenter() {
        return this.useCenter;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        C0822y a3 = MutationPayload$DrawArcCommandPayload.newBuilder().a(this.rect.toProtobufInstance()).a(this.startAngle).b(this.sweepAngle).a(this.useCenter);
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            a3.a(paintIndex.intValue());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawArcCommandPayload) a3.build()).build();
        k.e(build, "newBuilder()\n           …d())\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
