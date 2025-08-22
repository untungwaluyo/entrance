package com.microsoft.clarity.models.display.images;

import android.support.v4.media.session.h;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Sampling;
import kotlin.jvm.internal.k;

public final class NonCubicSampling extends Sampling {
    private final int filter;
    private final int mipmap;
    private final SamplingType type = SamplingType.NonCubicSampling;

    public NonCubicSampling(int i6, int i9) {
        this.filter = i6;
        this.mipmap = i9;
    }

    public static /* synthetic */ NonCubicSampling copy$default(NonCubicSampling nonCubicSampling, int i6, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i6 = nonCubicSampling.filter;
        }
        if ((i10 & 2) != 0) {
            i9 = nonCubicSampling.mipmap;
        }
        return nonCubicSampling.copy(i6, i9);
    }

    public final int component1() {
        return this.filter;
    }

    public final int component2() {
        return this.mipmap;
    }

    public final NonCubicSampling copy(int i6, int i9) {
        return new NonCubicSampling(i6, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NonCubicSampling)) {
            return false;
        }
        NonCubicSampling nonCubicSampling = (NonCubicSampling) obj;
        return this.filter == nonCubicSampling.filter && this.mipmap == nonCubicSampling.mipmap;
    }

    public final int getFilter() {
        return this.filter;
    }

    public final int getMipmap() {
        return this.mipmap;
    }

    public SamplingType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.mipmap + (this.filter * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NonCubicSampling(filter=");
        sb.append(this.filter);
        sb.append(", mipmap=");
        return h.o(sb, this.mipmap, ')');
    }

    public MutationPayload$Sampling toProtobufInstance() {
        C0656b0 build = MutationPayload$Sampling.newBuilder().a(getType().toProtobufType()).a(this.filter).c(this.mipmap).build();
        k.e(build, "newBuilder()\n           …map)\n            .build()");
        return (MutationPayload$Sampling) build;
    }
}
