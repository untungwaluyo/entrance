package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.Rect;
import com.microsoft.clarity.protomodels.mutationpayload.D0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$SaveBehindCommandPayload;
import kotlin.jvm.internal.k;

public final class SaveBehind extends DisplayCommand {
    private final int flags;
    private final Rect subset;
    private final DisplayCommandType type = DisplayCommandType.SaveBehind;

    public SaveBehind(int i6, Rect rect) {
        this.flags = i6;
        this.subset = rect;
    }

    public final int getFlags() {
        return this.flags;
    }

    public final Rect getSubset() {
        return this.subset;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        D0 a3 = MutationPayload$SaveBehindCommandPayload.newBuilder().a(this.flags);
        Rect rect = this.subset;
        if (rect != null) {
            a3.a(rect.toProtobufInstance());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$SaveBehindCommandPayload) a3.build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
