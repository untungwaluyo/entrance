package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;
import java.util.ArrayList;
import java.util.List;

public final class T0 extends V implements U0 {
    public T0() {
        super(MutationPayload$Vertices.DEFAULT_INSTANCE);
    }

    public final T0 a(double d9) {
        copyOnWrite();
        ((MutationPayload$Vertices) this.instance).setMode(d9);
        return this;
    }

    public final void b(List list) {
        copyOnWrite();
        ((MutationPayload$Vertices) this.instance).addAllTexCoords(list);
    }

    public final T0 a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$Vertices) this.instance).setIsVolatile(z9);
        return this;
    }

    public final T0 b(ArrayList arrayList) {
        copyOnWrite();
        ((MutationPayload$Vertices) this.instance).addAllIndices(arrayList);
        return this;
    }

    public final T0 a(List list) {
        copyOnWrite();
        ((MutationPayload$Vertices) this.instance).addAllPositions(list);
        return this;
    }

    public final void a(ArrayList arrayList) {
        copyOnWrite();
        ((MutationPayload$Vertices) this.instance).addAllColors(arrayList);
    }

    public final void a(MutationPayload$DoubleList mutationPayload$DoubleList) {
        copyOnWrite();
        ((MutationPayload$Vertices) this.instance).addBoneIndices(mutationPayload$DoubleList);
    }

    public final void a(MutationPayload$FloatList mutationPayload$FloatList) {
        copyOnWrite();
        ((MutationPayload$Vertices) this.instance).addBoneWeights(mutationPayload$FloatList);
    }
}
