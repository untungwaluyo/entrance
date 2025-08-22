package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.L;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawTextBlobCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawTextBlob extends PaintableCommand {
    private int blobIndex;
    private final DisplayCommandType type = DisplayCommandType.DrawTextBlob;
    private final float x;

    /* renamed from: y  reason: collision with root package name */
    private final float f15201y;

    public DrawTextBlob(Integer num, int i6, float f9, float f10) {
        super(num);
        this.blobIndex = i6;
        this.x = f9;
        this.f15201y = f10;
    }

    public final int getBlobIndex() {
        return this.blobIndex;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.f15201y;
    }

    public final void setBlobIndex(int i6) {
        this.blobIndex = i6;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        L b9 = MutationPayload$DrawTextBlobCommandPayload.newBuilder().a(this.blobIndex).a(this.x).b(this.f15201y);
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            b9.b(paintIndex.intValue());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawTextBlobCommandPayload) b9.build()).build();
        k.e(build, "newBuilder()\n           …d())\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
