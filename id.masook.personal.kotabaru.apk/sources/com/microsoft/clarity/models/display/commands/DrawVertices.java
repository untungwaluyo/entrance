package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.M;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawVerticesCommandPayload;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$FloatList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class DrawVertices extends PaintableCommand {
    private final List<List<Float>> bones;
    private final long mode;
    private final DisplayCommandType type = DisplayCommandType.DrawVertices;
    private int verticesIndex;

    public DrawVertices(int i6, long j, Integer num, List<? extends List<Float>> list) {
        super(num);
        this.verticesIndex = i6;
        this.mode = j;
        this.bones = list;
    }

    public final List<List<Float>> getBones() {
        return this.bones;
    }

    public final long getMode() {
        return this.mode;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public final int getVerticesIndex() {
        return this.verticesIndex;
    }

    public final void setVerticesIndex(int i6) {
        this.verticesIndex = i6;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        M a3 = MutationPayload$DrawVerticesCommandPayload.newBuilder().b(this.verticesIndex).a((double) this.mode);
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            a3.a(paintIndex.intValue());
        }
        List<List> list = this.bones;
        if (list == null) {
            list = new ArrayList<>();
        }
        for (List a7 : list) {
            a3.a((MutationPayload$FloatList) MutationPayload$FloatList.newBuilder().a(a7).build());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawVerticesCommandPayload) a3.build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
