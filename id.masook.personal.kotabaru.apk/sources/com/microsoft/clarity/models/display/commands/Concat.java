package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$ConcatCommandPayload;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import java.util.List;
import kotlin.jvm.internal.k;

public final class Concat extends DisplayCommand {
    private final List<Float> matrix;
    private final DisplayCommandType type = DisplayCommandType.Concat;

    public Concat(List<Float> list) {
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
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$ConcatCommandPayload) MutationPayload$ConcatCommandPayload.newBuilder().a(this.matrix).build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
