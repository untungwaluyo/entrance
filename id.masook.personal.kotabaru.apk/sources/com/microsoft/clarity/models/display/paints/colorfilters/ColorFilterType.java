package com.microsoft.clarity.models.display.paints.colorfilters;

import com.microsoft.clarity.protomodels.mutationpayload.C0791i;

public enum ColorFilterType {
    ModeColorFilter,
    MatrixColorFilter;

    public final C0791i toProtobufType() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return C0791i.ModeColorFilter;
        }
        if (ordinal != 1) {
            return null;
        }
        return C0791i.MatrixColorFilter;
    }
}
