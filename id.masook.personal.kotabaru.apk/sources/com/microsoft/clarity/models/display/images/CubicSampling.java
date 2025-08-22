package com.microsoft.clarity.models.display.images;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Sampling;
import kotlin.jvm.internal.k;

public final class CubicSampling extends Sampling {

    /* renamed from: B  reason: collision with root package name */
    private final float f15204B;

    /* renamed from: C  reason: collision with root package name */
    private final float f15205C;
    private final SamplingType type = SamplingType.CubicSampling;

    public CubicSampling(float f9, float f10) {
        this.f15204B = f9;
        this.f15205C = f10;
    }

    public static /* synthetic */ CubicSampling copy$default(CubicSampling cubicSampling, float f9, float f10, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f9 = cubicSampling.f15204B;
        }
        if ((i6 & 2) != 0) {
            f10 = cubicSampling.f15205C;
        }
        return cubicSampling.copy(f9, f10);
    }

    public final float component1() {
        return this.f15204B;
    }

    public final float component2() {
        return this.f15205C;
    }

    public final CubicSampling copy(float f9, float f10) {
        return new CubicSampling(f9, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CubicSampling)) {
            return false;
        }
        CubicSampling cubicSampling = (CubicSampling) obj;
        return Float.compare(this.f15204B, cubicSampling.f15204B) == 0 && Float.compare(this.f15205C, cubicSampling.f15205C) == 0;
    }

    public final float getB() {
        return this.f15204B;
    }

    public final float getC() {
        return this.f15205C;
    }

    public SamplingType getType() {
        return this.type;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f15205C) + (Float.floatToIntBits(this.f15204B) * 31);
    }

    public String toString() {
        return "CubicSampling(B=" + this.f15204B + ", C=" + this.f15205C + ')';
    }

    public MutationPayload$Sampling toProtobufInstance() {
        C0656b0 build = MutationPayload$Sampling.newBuilder().a(getType().toProtobufType()).a(this.f15204B).b(this.f15205C).build();
        k.e(build, "newBuilder()\n           …C(C)\n            .build()");
        return (MutationPayload$Sampling) build;
    }
}
