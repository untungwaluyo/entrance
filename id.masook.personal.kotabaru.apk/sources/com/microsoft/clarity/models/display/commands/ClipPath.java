package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$ClipPathCommandPayload;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import kotlin.jvm.internal.k;

public final class ClipPath extends ClipCommand {
    private final int pathIndex;
    private final DisplayCommandType type = DisplayCommandType.ClipPath;

    public ClipPath(int i6, int i9, boolean z9) {
        super(i9, z9);
        this.pathIndex = i6;
    }

    public final int getPathIndex() {
        return this.pathIndex;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$ClipPathCommandPayload) MutationPayload$ClipPathCommandPayload.newBuilder().b(this.pathIndex).a(getOp()).a(getAntiAlias()).build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
