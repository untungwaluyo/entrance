package com.microsoft.clarity.models.display.paints.loopers;

import I7.n;
import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.C0786f0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Looper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class LayerDrawLooper extends Looper {
    private final List<Layer> layers;
    private final LooperType type = LooperType.LayerDrawLooper;

    public LayerDrawLooper(List<Layer> list) {
        k.f(list, "layers");
        this.layers = list;
    }

    public static /* synthetic */ LayerDrawLooper copy$default(LayerDrawLooper layerDrawLooper, List<Layer> list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            list = layerDrawLooper.layers;
        }
        return layerDrawLooper.copy(list);
    }

    public final List<Layer> component1() {
        return this.layers;
    }

    public final LayerDrawLooper copy(List<Layer> list) {
        k.f(list, "layers");
        return new LayerDrawLooper(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayerDrawLooper) && k.a(this.layers, ((LayerDrawLooper) obj).layers);
    }

    public final List<Layer> getLayers() {
        return this.layers;
    }

    public LooperType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.layers.hashCode();
    }

    public String toString() {
        return "LayerDrawLooper(layers=" + this.layers + ')';
    }

    public MutationPayload$Looper toProtobufInstance() {
        C0786f0 a3 = MutationPayload$Looper.newBuilder().a(getType().toProtobufType());
        List<Layer> list = this.layers;
        ArrayList arrayList = new ArrayList(o.L(list));
        for (Layer protobufInstance : list) {
            arrayList.add(protobufInstance.toProtobufInstance());
        }
        C0656b0 build = a3.a(n.p0(arrayList)).build();
        k.e(build, "builder.build()");
        return (MutationPayload$Looper) build;
    }
}
