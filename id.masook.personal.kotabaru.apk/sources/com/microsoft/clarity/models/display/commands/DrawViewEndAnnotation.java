package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawViewEndAnnotationCommandPayload;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DrawViewEndAnnotation extends DrawViewAnnotation {
    private final DisplayCommandType type;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DrawViewEndAnnotation(int i6, boolean z9, int i9, e eVar) {
        this(i6, (i9 & 2) != 0 ? true : z9);
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public DrawViewEndAnnotation(int i6, boolean z9) {
        super(i6, z9);
        this.type = DisplayCommandType.DrawViewEndAnnotation;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawViewEndAnnotationCommandPayload) MutationPayload$DrawViewEndAnnotationCommandPayload.newBuilder().a(getId()).build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
