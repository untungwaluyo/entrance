package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.Rect;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$ClipRectCommandPayload;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import kotlin.jvm.internal.k;

public final class ClipRect extends ClipCommand {
    private final Rect rect;
    private final DisplayCommandType type = DisplayCommandType.ClipRect;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClipRect(Rect rect2, int i6, boolean z9) {
        super(i6, z9);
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
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$ClipRectCommandPayload) MutationPayload$ClipRectCommandPayload.newBuilder().a(this.rect.toProtobufInstance()).a(getOp()).a(getAntiAlias()).build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
