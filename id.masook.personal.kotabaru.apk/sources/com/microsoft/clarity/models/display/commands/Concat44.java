package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Concat44CommandPayload;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import java.util.List;
import kotlin.jvm.internal.k;

public final class Concat44 extends DisplayCommand {
    private final List<Float> matrix;
    private final DisplayCommandType type = DisplayCommandType.Concat44;

    public Concat44(List<Float> list) {
        k.f(list, "matrix");
        this.matrix = list;
    }

    public final List<Float> getMatrix() {
        return this.matrix;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$Concat44CommandPayload) MutationPayload$Concat44CommandPayload.newBuilder().a(this.matrix).build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
