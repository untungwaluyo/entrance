package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.RRect;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$ClipRRectCommandPayload;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import kotlin.jvm.internal.k;

public final class ClipRRect extends ClipCommand {
    private final RRect rrect;
    private final DisplayCommandType type = DisplayCommandType.ClipRRect;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClipRRect(RRect rRect, int i6, boolean z9) {
        super(i6, z9);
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
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$ClipRRectCommandPayload) MutationPayload$ClipRRectCommandPayload.newBuilder().a(this.rrect.toProtobufInstance()).a(getOp()).a(getAntiAlias()).build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
