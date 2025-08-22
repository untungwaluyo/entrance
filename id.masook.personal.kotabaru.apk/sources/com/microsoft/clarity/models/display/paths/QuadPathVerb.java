package com.microsoft.clarity.models.display.paths;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.j.a;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathVerb;
import kotlin.jvm.internal.k;

public final class QuadPathVerb extends PathVerb {
    private final PathVerbType type = PathVerbType.QuadPathVerb;

    /* renamed from: x1  reason: collision with root package name */
    private final float f15217x1;

    /* renamed from: x2  reason: collision with root package name */
    private final float f15218x2;

    /* renamed from: y1  reason: collision with root package name */
    private final float f15219y1;

    /* renamed from: y2  reason: collision with root package name */
    private final float f15220y2;

    public QuadPathVerb(float f9, float f10, float f11, float f12) {
        this.f15217x1 = f9;
        this.f15219y1 = f10;
        this.f15218x2 = f11;
        this.f15220y2 = f12;
    }

    public static /* synthetic */ QuadPathVerb copy$default(QuadPathVerb quadPathVerb, float f9, float f10, float f11, float f12, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f9 = quadPathVerb.f15217x1;
        }
        if ((i6 & 2) != 0) {
            f10 = quadPathVerb.f15219y1;
        }
        if ((i6 & 4) != 0) {
            f11 = quadPathVerb.f15218x2;
        }
        if ((i6 & 8) != 0) {
            f12 = quadPathVerb.f15220y2;
        }
        return quadPathVerb.copy(f9, f10, f11, f12);
    }

    public final float component1() {
        return this.f15217x1;
    }

    public final float component2() {
        return this.f15219y1;
    }

    public final float component3() {
        return this.f15218x2;
    }

    public final float component4() {
        return this.f15220y2;
    }

    public final QuadPathVerb copy(float f9, float f10, float f11, float f12) {
        return new QuadPathVerb(f9, f10, f11, f12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuadPathVerb)) {
            return false;
        }
        QuadPathVerb quadPathVerb = (QuadPathVerb) obj;
        return Float.compare(this.f15217x1, quadPathVerb.f15217x1) == 0 && Float.compare(this.f15219y1, quadPathVerb.f15219y1) == 0 && Float.compare(this.f15218x2, quadPathVerb.f15218x2) == 0 && Float.compare(this.f15220y2, quadPathVerb.f15220y2) == 0;
    }

    public PathVerbType getType() {
        return this.type;
    }

    public final float getX1() {
        return this.f15217x1;
    }

    public final float getX2() {
        return this.f15218x2;
    }

    public final float getY1() {
        return this.f15219y1;
    }

    public final float getY2() {
        return this.f15220y2;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f15220y2) + a.a(this.f15218x2, a.a(this.f15219y1, Float.floatToIntBits(this.f15217x1) * 31, 31), 31);
    }

    public String toString() {
        return "QuadPathVerb(x1=" + this.f15217x1 + ", y1=" + this.f15219y1 + ", x2=" + this.f15218x2 + ", y2=" + this.f15220y2 + ')';
    }

    public MutationPayload$PathVerb toProtobufInstance() {
        C0656b0 build = MutationPayload$PathVerb.newBuilder().a(getType().toProtobufType()).g(this.f15217x1).j(this.f15219y1).h(this.f15218x2).k(this.f15220y2).build();
        k.e(build, "newBuilder()\n           …(y2)\n            .build()");
        return (MutationPayload$PathVerb) build;
    }
}
