package com.microsoft.clarity.models.display.paints.patheffects;

import com.microsoft.clarity.protomodels.mutationpayload.C0808q0;

public enum PathEffectType {
    DashPathEffect,
    CornerPathEffect,
    Path1DPathEffect;

    public final C0808q0 toProtobufType() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return C0808q0.DashPathEffect;
        }
        if (ordinal == 1) {
            return C0808q0.CornerPathEffect;
        }
        if (ordinal != 2) {
            return null;
        }
        return C0808q0.Path1DPathEffect;
    }
}
