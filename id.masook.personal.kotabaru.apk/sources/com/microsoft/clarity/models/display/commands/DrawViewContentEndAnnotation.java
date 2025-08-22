package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawViewContentEndAnnotationCommandPayload;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DrawViewContentEndAnnotation extends DrawViewAnnotation {
    private final DisplayCommandType type = DisplayCommandType.DrawViewContentEndAnnotation;

    public DrawViewContentEndAnnotation(int i6) {
        super(i6, false, 2, (e) null);
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawViewContentEndAnnotationCommandPayload) MutationPayload$DrawViewContentEndAnnotationCommandPayload.newBuilder().a(getId()).build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
