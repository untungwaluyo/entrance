package com.microsoft.clarity.models.display.common;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.C0823y0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$FloatList;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Rect;
import java.util.List;
import kotlin.jvm.internal.k;

public final class RRect extends Rect {
    private final List<List<Float>> radii;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RRect(float f9, float f10, float f11, float f12, List<? extends List<Float>> list) {
        super(f9, f10, f11, f12);
        k.f(list, "radii");
        this.radii = list;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!RRect.class.equals(cls) || !super.equals(obj)) {
            return false;
        }
        k.d(obj, "null cannot be cast to non-null type com.microsoft.clarity.models.display.common.RRect");
        return k.a(this.radii, ((RRect) obj).radii);
    }

    public final List<List<Float>> getRadii() {
        return this.radii;
    }

    public int hashCode() {
        int hashCode = super.hashCode();
        for (List<Float> it : this.radii) {
            for (Number floatValue : it) {
                hashCode = (hashCode * 31) + Float.floatToIntBits(floatValue.floatValue());
            }
        }
        return hashCode;
    }

    public MutationPayload$Rect toProtobufInstance() {
        C0823y0 c9 = MutationPayload$Rect.newBuilder().a(getBottom()).d(getTop()).b(getLeft()).c(getRight());
        for (List<Float> a3 : this.radii) {
            c9.a((MutationPayload$FloatList) MutationPayload$FloatList.newBuilder().a(a3).build());
        }
        C0656b0 build = c9.build();
        k.e(build, "builder.build()");
        return (MutationPayload$Rect) build;
    }
}
