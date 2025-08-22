package com.microsoft.clarity.models.display.paths;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.j.a;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathVerb;
import kotlin.jvm.internal.k;

public final class ConicPathVerb extends PathVerb {
    private final PathVerbType type = PathVerbType.ConicPathVerb;
    private final float weight;

    /* renamed from: x1  reason: collision with root package name */
    private final float f15210x1;

    /* renamed from: x2  reason: collision with root package name */
    private final float f15211x2;

    /* renamed from: y1  reason: collision with root package name */
    private final float f15212y1;

    /* renamed from: y2  reason: collision with root package name */
    private final float f15213y2;

    public ConicPathVerb(float f9, float f10, float f11, float f12, float f13) {
        this.f15210x1 = f9;
        this.f15212y1 = f10;
        this.f15211x2 = f11;
        this.f15213y2 = f12;
        this.weight = f13;
    }

    public static /* synthetic */ ConicPathVerb copy$default(ConicPathVerb conicPathVerb, float f9, float f10, float f11, float f12, float f13, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f9 = conicPathVerb.f15210x1;
        }
        if ((i6 & 2) != 0) {
            f10 = conicPathVerb.f15212y1;
        }
        float f14 = f10;
        if ((i6 & 4) != 0) {
            f11 = conicPathVerb.f15211x2;
        }
        float f15 = f11;
        if ((i6 & 8) != 0) {
            f12 = conicPathVerb.f15213y2;
        }
        float f16 = f12;
        if ((i6 & 16) != 0) {
            f13 = conicPathVerb.weight;
        }
        return conicPathVerb.copy(f9, f14, f15, f16, f13);
    }

    public final float component1() {
        return this.f15210x1;
    }

    public final float component2() {
        return this.f15212y1;
    }

    public final float component3() {
        return this.f15211x2;
    }

    public final float component4() {
        return this.f15213y2;
    }

    public final float component5() {
        return this.weight;
    }

    public final ConicPathVerb copy(float f9, float f10, float f11, float f12, float f13) {
        return new ConicPathVerb(f9, f10, f11, f12, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConicPathVerb)) {
            return false;
        }
        ConicPathVerb conicPathVerb = (ConicPathVerb) obj;
        return Float.compare(this.f15210x1, conicPathVerb.f15210x1) == 0 && Float.compare(this.f15212y1, conicPathVerb.f15212y1) == 0 && Float.compare(this.f15211x2, conicPathVerb.f15211x2) == 0 && Float.compare(this.f15213y2, conicPathVerb.f15213y2) == 0 && Float.compare(this.weight, conicPathVerb.weight) == 0;
    }

    public PathVerbType getType() {
        return this.type;
    }

    public final float getWeight() {
        return this.weight;
    }

    public final float getX1() {
        return this.f15210x1;
    }

    public final float getX2() {
        return this.f15211x2;
    }

    public final float getY1() {
        return this.f15212y1;
    }

    public final float getY2() {
        return this.f15213y2;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.weight) + a.a(this.f15213y2, a.a(this.f15211x2, a.a(this.f15212y1, Float.floatToIntBits(this.f15210x1) * 31, 31), 31), 31);
    }

    public String toString() {
        return "ConicPathVerb(x1=" + this.f15210x1 + ", y1=" + this.f15212y1 + ", x2=" + this.f15211x2 + ", y2=" + this.f15213y2 + ", weight=" + this.weight + ')';
    }

    public MutationPayload$PathVerb toProtobufInstance() {
        C0656b0 build = MutationPayload$PathVerb.newBuilder().a(getType().toProtobufType()).g(this.f15210x1).j(this.f15212y1).h(this.f15211x2).k(this.f15213y2).e(this.weight).build();
        k.e(build, "newBuilder()\n           …ght)\n            .build()");
        return (MutationPayload$PathVerb) build;
    }
}
