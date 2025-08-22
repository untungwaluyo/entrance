package com.microsoft.clarity.models.display.paths;

import I7.n;
import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.protomodels.mutationpayload.C0802n0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Path;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathVerb;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class Path implements IProtoModel<MutationPayload$Path> {
    private final int fillType;
    private final List<PathVerb> verbs;

    public Path(int i6, List<? extends PathVerb> list) {
        k.f(list, "verbs");
        this.fillType = i6;
        this.verbs = list;
    }

    public static /* synthetic */ Path copy$default(Path path, int i6, List<PathVerb> list, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i6 = path.fillType;
        }
        if ((i9 & 2) != 0) {
            list = path.verbs;
        }
        return path.copy(i6, list);
    }

    public final int component1() {
        return this.fillType;
    }

    public final List<PathVerb> component2() {
        return this.verbs;
    }

    public final Path copy(int i6, List<? extends PathVerb> list) {
        k.f(list, "verbs");
        return new Path(i6, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Path)) {
            return false;
        }
        Path path = (Path) obj;
        return this.fillType == path.fillType && k.a(this.verbs, path.verbs);
    }

    public final int getFillType() {
        return this.fillType;
    }

    public final List<PathVerb> getVerbs() {
        return this.verbs;
    }

    public int hashCode() {
        return this.verbs.hashCode() + (this.fillType * 31);
    }

    public String toString() {
        return "Path(fillType=" + this.fillType + ", verbs=" + this.verbs + ')';
    }

    public MutationPayload$Path toProtobufInstance() {
        C0802n0 a3 = MutationPayload$Path.newBuilder().a(this.fillType);
        List<PathVerb> list = this.verbs;
        ArrayList arrayList = new ArrayList(o.L(list));
        for (PathVerb protobufInstance : list) {
            arrayList.add((MutationPayload$PathVerb) protobufInstance.toProtobufInstance());
        }
        C0656b0 build = a3.a(n.p0(arrayList)).build();
        k.e(build, "newBuilder()\n           …t())\n            .build()");
        return (MutationPayload$Path) build;
    }
}
