package com.microsoft.clarity.models.display.paints.maskfilters;

import com.microsoft.clarity.protomodels.mutationpayload.C0796k0;

public enum MaskFilterType {
    BlurMaskFilter;

    public final C0796k0 toProtobufType() {
        if (ordinal() != 0) {
            return null;
        }
        return C0796k0.BlurMaskFilter;
    }
}
