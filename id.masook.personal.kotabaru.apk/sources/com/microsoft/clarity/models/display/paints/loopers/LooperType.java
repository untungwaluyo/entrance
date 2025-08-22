package com.microsoft.clarity.models.display.paints.loopers;

import com.microsoft.clarity.protomodels.mutationpayload.C0790h0;

public enum LooperType {
    LayerDrawLooper;

    public final C0790h0 toProtobufType() {
        if (ordinal() != 0) {
            return null;
        }
        return C0790h0.LayerDrawLooper;
    }
}
