package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.Rect;
import com.microsoft.clarity.models.display.images.Lattice;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.protomodels.mutationpayload.C;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawImageLatticeCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawImageLattice extends DrawImageBase {
    private final Rect dst;
    private final Long filterMode;
    private final Lattice lattice;
    private final DisplayCommandType type = DisplayCommandType.DrawImageLattice;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawImageLattice(Lattice lattice2, Rect rect, Integer num, Long l5, Integer num2) {
        super(num, num2);
        k.f(lattice2, "lattice");
        k.f(rect, "dst");
        this.lattice = lattice2;
        this.dst = rect;
        this.filterMode = l5;
    }

    public final Rect getDst() {
        return this.dst;
    }

    public final Long getFilterMode() {
        return this.filterMode;
    }

    public final Lattice getLattice() {
        return this.lattice;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        C a3 = MutationPayload$DrawImageLatticeCommandPayload.newBuilder().a(this.lattice.toProtobufInstance()).a(this.dst.toProtobufInstance());
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            a3.d(paintIndex.intValue());
        }
        int i6 = 0;
        if (getImageIndex() != null) {
            Integer imageIndex = getImageIndex();
            a3.a(imageIndex != null ? imageIndex.intValue() : 0);
        }
        Long l5 = this.filterMode;
        if (l5 != null) {
            a3.a((double) l5.longValue());
        }
        if (getMaskedWidth() != null) {
            Integer maskedWidth = getMaskedWidth();
            a3.c(maskedWidth != null ? maskedWidth.intValue() : 0);
        }
        if (getMaskedHeight() != null) {
            Integer maskedWidth2 = getMaskedWidth();
            if (maskedWidth2 != null) {
                i6 = maskedWidth2.intValue();
            }
            a3.b(i6);
        }
        if (getMaskedColor() != null) {
            Color4f maskedColor = getMaskedColor();
            a3.a(maskedColor != null ? maskedColor.toProtobufInstance() : null);
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawImageLatticeCommandPayload) a3.build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
