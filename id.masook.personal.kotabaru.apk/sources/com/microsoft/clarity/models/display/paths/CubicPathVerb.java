package com.microsoft.clarity.models.display.paths;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.j.a;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathVerb;
import kotlin.jvm.internal.k;

public final class CubicPathVerb extends PathVerb {
    private final float cpx1;
    private final float cpx2;
    private final float cpy1;
    private final float cpy2;
    private final PathVerbType type = PathVerbType.CubicPathVerb;
    private final float x;

    /* renamed from: y  reason: collision with root package name */
    private final float f15214y;

    public CubicPathVerb(float f9, float f10, float f11, float f12, float f13, float f14) {
        this.cpx1 = f9;
        this.cpy1 = f10;
        this.cpx2 = f11;
        this.cpy2 = f12;
        this.x = f13;
        this.f15214y = f14;
    }

    public static /* synthetic */ CubicPathVerb copy$default(CubicPathVerb cubicPathVerb, float f9, float f10, float f11, float f12, float f13, float f14, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f9 = cubicPathVerb.cpx1;
        }
        if ((i6 & 2) != 0) {
            f10 = cubicPathVerb.cpy1;
        }
        float f15 = f10;
        if ((i6 & 4) != 0) {
            f11 = cubicPathVerb.cpx2;
        }
        float f16 = f11;
        if ((i6 & 8) != 0) {
            f12 = cubicPathVerb.cpy2;
        }
        float f17 = f12;
        if ((i6 & 16) != 0) {
            f13 = cubicPathVerb.x;
        }
        float f18 = f13;
        if ((i6 & 32) != 0) {
            f14 = cubicPathVerb.f15214y;
        }
        return cubicPathVerb.copy(f9, f15, f16, f17, f18, f14);
    }

    public final float component1() {
        return this.cpx1;
    }

    public final float component2() {
        return this.cpy1;
    }

    public final float component3() {
        return this.cpx2;
    }

    public final float component4() {
        return this.cpy2;
    }

    public final float component5() {
        return this.x;
    }

    public final float component6() {
        return this.f15214y;
    }

    public final CubicPathVerb copy(float f9, float f10, float f11, float f12, float f13, float f14) {
        return new CubicPathVerb(f9, f10, f11, f12, f13, f14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CubicPathVerb)) {
            return false;
        }
        CubicPathVerb cubicPathVerb = (CubicPathVerb) obj;
        return Float.compare(this.cpx1, cubicPathVerb.cpx1) == 0 && Float.compare(this.cpy1, cubicPathVerb.cpy1) == 0 && Float.compare(this.cpx2, cubicPathVerb.cpx2) == 0 && Float.compare(this.cpy2, cubicPathVerb.cpy2) == 0 && Float.compare(this.x, cubicPathVerb.x) == 0 && Float.compare(this.f15214y, cubicPathVerb.f15214y) == 0;
    }

    public final float getCpx1() {
        return this.cpx1;
    }

    public final float getCpx2() {
        return this.cpx2;
    }

    public final float getCpy1() {
        return this.cpy1;
    }

    public final float getCpy2() {
        return this.cpy2;
    }

    public PathVerbType getType() {
        return this.type;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.f15214y;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f15214y) + a.a(this.x, a.a(this.cpy2, a.a(this.cpx2, a.a(this.cpy1, Float.floatToIntBits(this.cpx1) * 31, 31), 31), 31), 31);
    }

    public String toString() {
        return "CubicPathVerb(cpx1=" + this.cpx1 + ", cpy1=" + this.cpy1 + ", cpx2=" + this.cpx2 + ", cpy2=" + this.cpy2 + ", x=" + this.x + ", y=" + this.f15214y + ')';
    }

    public MutationPayload$PathVerb toProtobufInstance() {
        C0656b0 build = MutationPayload$PathVerb.newBuilder().a(getType().toProtobufType()).a(this.cpx1).c(this.cpy1).b(this.cpx2).d(this.cpy2).f(this.x).i(this.f15214y).build();
        k.e(build, "newBuilder()\n           …Y(y)\n            .build()");
        return (MutationPayload$PathVerb) build;
    }
}
