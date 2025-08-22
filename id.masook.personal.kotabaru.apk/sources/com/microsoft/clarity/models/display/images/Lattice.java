package com.microsoft.clarity.models.display.images;

import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.models.display.common.IRect;
import com.microsoft.clarity.protomodels.mutationpayload.C0778b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Lattice;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class Lattice implements IProtoModel<MutationPayload$Lattice> {
    private final IRect bounds;
    private final List<Long> colors;
    private final List<Integer> rectType;
    private final List<Integer> xDivs;
    private final List<Integer> yDivs;

    public Lattice(List<Integer> list, List<Integer> list2, List<Integer> list3, IRect iRect, List<Long> list4) {
        k.f(list, "xDivs");
        k.f(list2, "yDivs");
        k.f(list3, "rectType");
        k.f(iRect, "bounds");
        k.f(list4, "colors");
        this.xDivs = list;
        this.yDivs = list2;
        this.rectType = list3;
        this.bounds = iRect;
        this.colors = list4;
    }

    public final IRect getBounds() {
        return this.bounds;
    }

    public final List<Long> getColors() {
        return this.colors;
    }

    public final List<Integer> getRectType() {
        return this.rectType;
    }

    public MutationPayload$Lattice toProtobufInstance() {
        C0778b0 a3 = MutationPayload$Lattice.newBuilder().a(this.bounds.toProtobufInstance());
        List<Long> list = this.colors;
        ArrayList arrayList = new ArrayList(o.L(list));
        for (Number longValue : list) {
            arrayList.add(Double.valueOf((double) longValue.longValue()));
        }
        C0656b0 build = a3.a(arrayList).a((Iterable) this.rectType).c(this.yDivs).b(this.xDivs).build();
        k.e(build, "newBuilder()\n           …ivs)\n            .build()");
        return (MutationPayload$Lattice) build;
    }
}
