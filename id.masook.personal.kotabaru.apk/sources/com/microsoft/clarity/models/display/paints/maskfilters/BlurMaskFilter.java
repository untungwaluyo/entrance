package com.microsoft.clarity.models.display.paints.maskfilters;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$MaskFilter;
import kotlin.jvm.internal.k;

public final class BlurMaskFilter extends MaskFilter {
    private final boolean respectCTM;
    private final float sigma;
    private final int style;
    private final MaskFilterType type = MaskFilterType.BlurMaskFilter;

    public BlurMaskFilter(float f9, int i6, boolean z9) {
        this.sigma = f9;
        this.style = i6;
        this.respectCTM = z9;
    }

    public static /* synthetic */ BlurMaskFilter copy$default(BlurMaskFilter blurMaskFilter, float f9, int i6, boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            f9 = blurMaskFilter.sigma;
        }
        if ((i9 & 2) != 0) {
            i6 = blurMaskFilter.style;
        }
        if ((i9 & 4) != 0) {
            z9 = blurMaskFilter.respectCTM;
        }
        return blurMaskFilter.copy(f9, i6, z9);
    }

    public final float component1() {
        return this.sigma;
    }

    public final int component2() {
        return this.style;
    }

    public final boolean component3() {
        return this.respectCTM;
    }

    public final BlurMaskFilter copy(float f9, int i6, boolean z9) {
        return new BlurMaskFilter(f9, i6, z9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlurMaskFilter)) {
            return false;
        }
        BlurMaskFilter blurMaskFilter = (BlurMaskFilter) obj;
        return Float.compare(this.sigma, blurMaskFilter.sigma) == 0 && this.style == blurMaskFilter.style && this.respectCTM == blurMaskFilter.respectCTM;
    }

    public final boolean getRespectCTM() {
        return this.respectCTM;
    }

    public final float getSigma() {
        return this.sigma;
    }

    public final int getStyle() {
        return this.style;
    }

    public MaskFilterType getType() {
        return this.type;
    }

    public int hashCode() {
        int floatToIntBits = (this.style + (Float.floatToIntBits(this.sigma) * 31)) * 31;
        boolean z9 = this.respectCTM;
        if (z9) {
            z9 = true;
        }
        return floatToIntBits + (z9 ? 1 : 0);
    }

    public String toString() {
        return "BlurMaskFilter(sigma=" + this.sigma + ", style=" + this.style + ", respectCTM=" + this.respectCTM + ')';
    }

    public MutationPayload$MaskFilter toProtobufInstance() {
        C0656b0 build = MutationPayload$MaskFilter.newBuilder().a(getType().toProtobufType()).a(this.sigma).a(this.style).a(this.respectCTM).build();
        k.e(build, "newBuilder()\n           …CTM)\n            .build()");
        return (MutationPayload$MaskFilter) build;
    }
}
