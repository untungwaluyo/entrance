package com.microsoft.clarity.models.display.images;

import android.support.v4.media.session.h;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Sampling;
import kotlin.jvm.internal.k;

public final class AnisoSampling extends Sampling {
    private final int maxAniso;
    private final SamplingType type = SamplingType.AnisoSampling;

    public AnisoSampling(int i6) {
        this.maxAniso = i6;
    }

    public static /* synthetic */ AnisoSampling copy$default(AnisoSampling anisoSampling, int i6, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i6 = anisoSampling.maxAniso;
        }
        return anisoSampling.copy(i6);
    }

    public final int component1() {
        return this.maxAniso;
    }

    public final AnisoSampling copy(int i6) {
        return new AnisoSampling(i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnisoSampling) && this.maxAniso == ((AnisoSampling) obj).maxAniso;
    }

    public final int getMaxAniso() {
        return this.maxAniso;
    }

    public SamplingType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.maxAniso;
    }

    public String toString() {
        return h.o(new StringBuilder("AnisoSampling(maxAniso="), this.maxAniso, ')');
    }

    public MutationPayload$Sampling toProtobufInstance() {
        C0656b0 build = MutationPayload$Sampling.newBuilder().a(getType().toProtobufType()).b(this.maxAniso).build();
        k.e(build, "newBuilder()\n           …iso)\n            .build()");
        return (MutationPayload$Sampling) build;
    }
}
