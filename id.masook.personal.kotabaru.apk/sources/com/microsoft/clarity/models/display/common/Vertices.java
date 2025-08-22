package com.microsoft.clarity.models.display.common;

import A1.c;
import I7.n;
import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.protomodels.mutationpayload.C0818w;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DoubleList;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$FloatList;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Vertices;
import com.microsoft.clarity.protomodels.mutationpayload.T0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class Vertices implements IProtoModel<MutationPayload$Vertices> {
    private final List<List<Long>> boneIndices;
    private final List<List<Float>> boneWeights;
    private final List<Long> colors;
    private final List<Long> indices;
    private final boolean isVolatile;
    private final long mode;
    private final List<Point> positions;
    private final List<Point> texCoords;

    public Vertices(long j, boolean z9, List<Point> list, List<Point> list2, List<Long> list3, List<? extends List<Long>> list4, List<? extends List<Float>> list5, List<Long> list6) {
        k.f(list, "positions");
        k.f(list6, "indices");
        this.mode = j;
        this.isVolatile = z9;
        this.positions = list;
        this.texCoords = list2;
        this.colors = list3;
        this.boneIndices = list4;
        this.boneWeights = list5;
        this.indices = list6;
    }

    public static /* synthetic */ Vertices copy$default(Vertices vertices, long j, boolean z9, List list, List list2, List list3, List list4, List list5, List list6, int i6, Object obj) {
        Vertices vertices2 = vertices;
        int i9 = i6;
        return vertices.copy((i9 & 1) != 0 ? vertices2.mode : j, (i9 & 2) != 0 ? vertices2.isVolatile : z9, (i9 & 4) != 0 ? vertices2.positions : list, (i9 & 8) != 0 ? vertices2.texCoords : list2, (i9 & 16) != 0 ? vertices2.colors : list3, (i9 & 32) != 0 ? vertices2.boneIndices : list4, (i9 & 64) != 0 ? vertices2.boneWeights : list5, (i9 & 128) != 0 ? vertices2.indices : list6);
    }

    public final long component1() {
        return this.mode;
    }

    public final boolean component2() {
        return this.isVolatile;
    }

    public final List<Point> component3() {
        return this.positions;
    }

    public final List<Point> component4() {
        return this.texCoords;
    }

    public final List<Long> component5() {
        return this.colors;
    }

    public final List<List<Long>> component6() {
        return this.boneIndices;
    }

    public final List<List<Float>> component7() {
        return this.boneWeights;
    }

    public final List<Long> component8() {
        return this.indices;
    }

    public final Vertices copy(long j, boolean z9, List<Point> list, List<Point> list2, List<Long> list3, List<? extends List<Long>> list4, List<? extends List<Float>> list5, List<Long> list6) {
        k.f(list, "positions");
        List<Long> list7 = list6;
        k.f(list7, "indices");
        return new Vertices(j, z9, list, list2, list3, list4, list5, list7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vertices)) {
            return false;
        }
        Vertices vertices = (Vertices) obj;
        return this.mode == vertices.mode && this.isVolatile == vertices.isVolatile && k.a(this.positions, vertices.positions) && k.a(this.texCoords, vertices.texCoords) && k.a(this.colors, vertices.colors) && k.a(this.boneIndices, vertices.boneIndices) && k.a(this.boneWeights, vertices.boneWeights) && k.a(this.indices, vertices.indices);
    }

    public final List<List<Long>> getBoneIndices() {
        return this.boneIndices;
    }

    public final List<List<Float>> getBoneWeights() {
        return this.boneWeights;
    }

    public final List<Long> getColors() {
        return this.colors;
    }

    public final List<Long> getIndices() {
        return this.indices;
    }

    public final long getMode() {
        return this.mode;
    }

    public final List<Point> getPositions() {
        return this.positions;
    }

    public final List<Point> getTexCoords() {
        return this.texCoords;
    }

    public int hashCode() {
        int i6;
        int i9;
        int i10;
        long j = this.mode;
        int i11 = ((int) (j ^ (j >>> 32))) * 31;
        boolean z9 = this.isVolatile;
        if (z9) {
            z9 = true;
        }
        int e9 = c.e(this.positions, (i11 + (z9 ? 1 : 0)) * 31, 31);
        List<Point> list = this.texCoords;
        int i12 = 0;
        if (list == null) {
            i6 = 0;
        } else {
            i6 = list.hashCode();
        }
        int i13 = (e9 + i6) * 31;
        List<Long> list2 = this.colors;
        if (list2 == null) {
            i9 = 0;
        } else {
            i9 = list2.hashCode();
        }
        int i14 = (i13 + i9) * 31;
        List<List<Long>> list3 = this.boneIndices;
        if (list3 == null) {
            i10 = 0;
        } else {
            i10 = list3.hashCode();
        }
        int i15 = (i14 + i10) * 31;
        List<List<Float>> list4 = this.boneWeights;
        if (list4 != null) {
            i12 = list4.hashCode();
        }
        return this.indices.hashCode() + ((i15 + i12) * 31);
    }

    public final boolean isVolatile() {
        return this.isVolatile;
    }

    public String toString() {
        return "Vertices(mode=" + this.mode + ", isVolatile=" + this.isVolatile + ", positions=" + this.positions + ", texCoords=" + this.texCoords + ", colors=" + this.colors + ", boneIndices=" + this.boneIndices + ", boneWeights=" + this.boneWeights + ", indices=" + this.indices + ')';
    }

    public MutationPayload$Vertices toProtobufInstance() {
        T0 a3 = MutationPayload$Vertices.newBuilder().a((double) this.mode).a(this.isVolatile);
        List<Point> list = this.positions;
        ArrayList arrayList = new ArrayList(o.L(list));
        for (Point protobufInstance : list) {
            arrayList.add(protobufInstance.toProtobufInstance());
        }
        T0 a7 = a3.a(n.p0(arrayList));
        List<Long> list2 = this.indices;
        ArrayList arrayList2 = new ArrayList(o.L(list2));
        for (Number longValue : list2) {
            arrayList2.add(Double.valueOf((double) longValue.longValue()));
        }
        T0 b9 = a7.b(arrayList2);
        List<Point> list3 = this.texCoords;
        if (list3 != null) {
            ArrayList arrayList3 = new ArrayList(o.L(list3));
            for (Point protobufInstance2 : list3) {
                arrayList3.add(protobufInstance2.toProtobufInstance());
            }
            b9.b(n.p0(arrayList3));
        }
        List<Long> list4 = this.colors;
        if (list4 != null) {
            ArrayList arrayList4 = new ArrayList(o.L(list4));
            for (Number longValue2 : list4) {
                arrayList4.add(Double.valueOf((double) longValue2.longValue()));
            }
            b9.a(arrayList4);
        }
        List<List> list5 = this.boneIndices;
        if (list5 == null) {
            list5 = new ArrayList<>();
        }
        for (List<Number> list6 : list5) {
            C0818w newBuilder = MutationPayload$DoubleList.newBuilder();
            ArrayList arrayList5 = new ArrayList(o.L(list6));
            for (Number longValue3 : list6) {
                arrayList5.add(Double.valueOf((double) longValue3.longValue()));
            }
            b9.a((MutationPayload$DoubleList) newBuilder.a(arrayList5).build());
        }
        List<List> list7 = this.boneWeights;
        if (list7 == null) {
            list7 = new ArrayList<>();
        }
        for (List a9 : list7) {
            b9.a((MutationPayload$FloatList) MutationPayload$FloatList.newBuilder().a(a9).build());
        }
        C0656b0 build = b9.build();
        k.e(build, "builder.build()");
        return (MutationPayload$Vertices) build;
    }
}
