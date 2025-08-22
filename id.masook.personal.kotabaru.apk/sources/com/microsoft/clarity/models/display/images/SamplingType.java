package com.microsoft.clarity.models.display.images;

import com.microsoft.clarity.protomodels.mutationpayload.C0;

public enum SamplingType {
    CubicSampling,
    NonCubicSampling,
    AnisoSampling;

    public final C0 toProtobufType() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return C0.CubicSampling;
        }
        if (ordinal == 1) {
            return C0.NonCubicSampling;
        }
        if (ordinal != 2) {
            return null;
        }
        return C0.AnisoSampling;
    }
}
