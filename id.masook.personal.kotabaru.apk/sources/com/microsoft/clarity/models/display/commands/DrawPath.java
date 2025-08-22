package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.H;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawPathCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawPath extends PaintableCommand {
    private int pathIndex;
    private final DisplayCommandType type = DisplayCommandType.DrawPath;

    public DrawPath(int i6, Integer num) {
        super(num);
        this.pathIndex = i6;
    }

    public final int getPathIndex() {
        return this.pathIndex;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public final void setPathIndex(int i6) {
        this.pathIndex = i6;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        H b9 = MutationPayload$DrawPathCommandPayload.newBuilder().b(this.pathIndex);
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            b9.a(paintIndex.intValue());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawPathCommandPayload) b9.build()).build();
        k.e(build, "newBuilder()\n           …d())\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
