package com.microsoft.clarity.models.display.paints.loopers;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.models.display.paints.Paint;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Layer;
import kotlin.jvm.internal.k;

public final class Layer implements IProtoModel<MutationPayload$Layer> {
    private final LayerInfo layerInfo;
    private final Paint paint;

    public Layer(LayerInfo layerInfo2, Paint paint2) {
        k.f(layerInfo2, "layerInfo");
        k.f(paint2, "paint");
        this.layerInfo = layerInfo2;
        this.paint = paint2;
    }

    public static /* synthetic */ Layer copy$default(Layer layer, LayerInfo layerInfo2, Paint paint2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            layerInfo2 = layer.layerInfo;
        }
        if ((i6 & 2) != 0) {
            paint2 = layer.paint;
        }
        return layer.copy(layerInfo2, paint2);
    }

    public final LayerInfo component1() {
        return this.layerInfo;
    }

    public final Paint component2() {
        return this.paint;
    }

    public final Layer copy(LayerInfo layerInfo2, Paint paint2) {
        k.f(layerInfo2, "layerInfo");
        k.f(paint2, "paint");
        return new Layer(layerInfo2, paint2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Layer)) {
            return false;
        }
        Layer layer = (Layer) obj;
        return k.a(this.layerInfo, layer.layerInfo) && k.a(this.paint, layer.paint);
    }

    public final LayerInfo getLayerInfo() {
        return this.layerInfo;
    }

    public final Paint getPaint() {
        return this.paint;
    }

    public int hashCode() {
        return this.paint.hashCode() + (this.layerInfo.hashCode() * 31);
    }

    public String toString() {
        return "Layer(layerInfo=" + this.layerInfo + ", paint=" + this.paint + ')';
    }

    public MutationPayload$Layer toProtobufInstance() {
        C0656b0 build = MutationPayload$Layer.newBuilder().a(this.layerInfo.toProtobufInstance()).a(this.paint.toProtobufInstance()).build();
        k.e(build, "newBuilder()\n           …e())\n            .build()");
        return (MutationPayload$Layer) build;
    }
}
