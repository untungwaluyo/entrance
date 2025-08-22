package com.microsoft.clarity.models.display.paints;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.j.a;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Color4f;
import kotlin.jvm.internal.k;

public final class Color4f implements IProtoModel<MutationPayload$Color4f> {

    /* renamed from: a  reason: collision with root package name */
    private final float f15206a;

    /* renamed from: b  reason: collision with root package name */
    private final float f15207b;

    /* renamed from: g  reason: collision with root package name */
    private final float f15208g;

    /* renamed from: r  reason: collision with root package name */
    private final float f15209r;

    public Color4f(float f9, float f10, float f11, float f12) {
        this.f15209r = f9;
        this.f15208g = f10;
        this.f15207b = f11;
        this.f15206a = f12;
    }

    public static /* synthetic */ Color4f copy$default(Color4f color4f, float f9, float f10, float f11, float f12, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f9 = color4f.f15209r;
        }
        if ((i6 & 2) != 0) {
            f10 = color4f.f15208g;
        }
        if ((i6 & 4) != 0) {
            f11 = color4f.f15207b;
        }
        if ((i6 & 8) != 0) {
            f12 = color4f.f15206a;
        }
        return color4f.copy(f9, f10, f11, f12);
    }

    public final float component1() {
        return this.f15209r;
    }

    public final float component2() {
        return this.f15208g;
    }

    public final float component3() {
        return this.f15207b;
    }

    public final float component4() {
        return this.f15206a;
    }

    public final Color4f copy(float f9, float f10, float f11, float f12) {
        return new Color4f(f9, f10, f11, f12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Color4f)) {
            return false;
        }
        Color4f color4f = (Color4f) obj;
        return Float.compare(this.f15209r, color4f.f15209r) == 0 && Float.compare(this.f15208g, color4f.f15208g) == 0 && Float.compare(this.f15207b, color4f.f15207b) == 0 && Float.compare(this.f15206a, color4f.f15206a) == 0;
    }

    public final float getA() {
        return this.f15206a;
    }

    public final float getB() {
        return this.f15207b;
    }

    public final float getG() {
        return this.f15208g;
    }

    public final float getR() {
        return this.f15209r;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f15206a) + a.a(this.f15207b, a.a(this.f15208g, Float.floatToIntBits(this.f15209r) * 31, 31), 31);
    }

    public String toString() {
        return "Color4f(r=" + this.f15209r + ", g=" + this.f15208g + ", b=" + this.f15207b + ", a=" + this.f15206a + ')';
    }

    public MutationPayload$Color4f toProtobufInstance() {
        C0656b0 build = MutationPayload$Color4f.newBuilder().a(this.f15206a).b(this.f15207b).c(this.f15208g).d(this.f15209r).build();
        k.e(build, "newBuilder()\n           …R(r)\n            .build()");
        return (MutationPayload$Color4f) build;
    }
}
