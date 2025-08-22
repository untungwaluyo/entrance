package com.microsoft.clarity.models.display.paints.loopers;

import A1.c;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$LayerInfo;
import java.util.List;
import kotlin.jvm.internal.k;

public final class LayerInfo implements IProtoModel<MutationPayload$LayerInfo> {
    private final int colorMode;
    private final List<Float> offset;
    private final int paintBits;
    private final boolean postTranslate;

    public LayerInfo(int i6, int i9, List<Float> list, boolean z9) {
        k.f(list, "offset");
        this.paintBits = i6;
        this.colorMode = i9;
        this.offset = list;
        this.postTranslate = z9;
    }

    public static /* synthetic */ LayerInfo copy$default(LayerInfo layerInfo, int i6, int i9, List<Float> list, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i6 = layerInfo.paintBits;
        }
        if ((i10 & 2) != 0) {
            i9 = layerInfo.colorMode;
        }
        if ((i10 & 4) != 0) {
            list = layerInfo.offset;
        }
        if ((i10 & 8) != 0) {
            z9 = layerInfo.postTranslate;
        }
        return layerInfo.copy(i6, i9, list, z9);
    }

    public final int component1() {
        return this.paintBits;
    }

    public final int component2() {
        return this.colorMode;
    }

    public final List<Float> component3() {
        return this.offset;
    }

    public final boolean component4() {
        return this.postTranslate;
    }

    public final LayerInfo copy(int i6, int i9, List<Float> list, boolean z9) {
        k.f(list, "offset");
        return new LayerInfo(i6, i9, list, z9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayerInfo)) {
            return false;
        }
        LayerInfo layerInfo = (LayerInfo) obj;
        return this.paintBits == layerInfo.paintBits && this.colorMode == layerInfo.colorMode && k.a(this.offset, layerInfo.offset) && this.postTranslate == layerInfo.postTranslate;
    }

    public final int getColorMode() {
        return this.colorMode;
    }

    public final List<Float> getOffset() {
        return this.offset;
    }

    public final int getPaintBits() {
        return this.paintBits;
    }

    public final boolean getPostTranslate() {
        return this.postTranslate;
    }

    public int hashCode() {
        int i6 = this.colorMode;
        int e9 = c.e(this.offset, (i6 + (this.paintBits * 31)) * 31, 31);
        boolean z9 = this.postTranslate;
        if (z9) {
            z9 = true;
        }
        return e9 + (z9 ? 1 : 0);
    }

    public String toString() {
        return "LayerInfo(paintBits=" + this.paintBits + ", colorMode=" + this.colorMode + ", offset=" + this.offset + ", postTranslate=" + this.postTranslate + ')';
    }

    public MutationPayload$LayerInfo toProtobufInstance() {
        C0656b0 build = MutationPayload$LayerInfo.newBuilder().b(this.paintBits).a(this.colorMode).a((Iterable) this.offset).a(this.postTranslate).build();
        k.e(build, "newBuilder()\n           …ate)\n            .build()");
        return (MutationPayload$LayerInfo) build;
    }
}
