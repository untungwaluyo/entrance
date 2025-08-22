package com.microsoft.clarity.models.display.commands;

import I7.n;
import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.Point;
import com.microsoft.clarity.protomodels.mutationpayload.I;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawPointsCommandPayload;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class DrawPoints extends PaintableCommand {
    private final int pointMode;
    private final List<Point> points;
    private final DisplayCommandType type = DisplayCommandType.DrawPoints;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawPoints(int i6, List<Point> list, Integer num) {
        super(num);
        k.f(list, "points");
        this.pointMode = i6;
        this.points = list;
    }

    public final int getPointMode() {
        return this.pointMode;
    }

    public final List<Point> getPoints() {
        return this.points;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        I b9 = MutationPayload$DrawPointsCommandPayload.newBuilder().b(this.pointMode);
        List<Point> list = this.points;
        ArrayList arrayList = new ArrayList(o.L(list));
        for (Point protobufInstance : list) {
            arrayList.add(protobufInstance.toProtobufInstance());
        }
        I a3 = b9.a(n.p0(arrayList));
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            a3.a(paintIndex.intValue());
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawPointsCommandPayload) a3.build()).build();
        k.e(build, "newBuilder()\n           …d())\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
