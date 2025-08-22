package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.Rect;
import com.microsoft.clarity.models.display.images.Sampling;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.protomodels.mutationpayload.E;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawImageRectCommandPayload;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Sampling;
import kotlin.jvm.internal.k;

public final class DrawImageRect extends DrawImageBase {
    private final int constraint;
    private final Rect dst;
    private final Sampling sampling;
    private final Rect src;
    private final DisplayCommandType type = DisplayCommandType.DrawImageRect;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawImageRect(Rect rect, Rect rect2, Integer num, int i6, Sampling sampling2, Integer num2) {
        super(num, num2);
        k.f(rect2, "dst");
        this.src = rect;
        this.dst = rect2;
        this.constraint = i6;
        this.sampling = sampling2;
    }

    public final int getConstraint() {
        return this.constraint;
    }

    public final Rect getDst() {
        return this.dst;
    }

    public final Sampling getSampling() {
        return this.sampling;
    }

    public final Rect getSrc() {
        return this.src;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        E a3 = MutationPayload$DrawImageRectCommandPayload.newBuilder().a(this.dst.toProtobufInstance()).a(this.constraint);
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            a3.e(paintIndex.intValue());
        }
        Rect rect = this.src;
        if (rect != null) {
            a3.b(rect.toProtobufInstance());
        }
        int i6 = 0;
        if (getImageIndex() != null) {
            Integer imageIndex = getImageIndex();
            a3.b(imageIndex != null ? imageIndex.intValue() : 0);
        }
        Sampling sampling2 = this.sampling;
        if (sampling2 != null) {
            a3.a((MutationPayload$Sampling) sampling2.toProtobufInstance());
        }
        if (getMaskedWidth() != null) {
            Integer maskedWidth = getMaskedWidth();
            a3.d(maskedWidth != null ? maskedWidth.intValue() : 0);
        }
        if (getMaskedHeight() != null) {
            Integer maskedWidth2 = getMaskedWidth();
            if (maskedWidth2 != null) {
                i6 = maskedWidth2.intValue();
            }
            a3.c(i6);
        }
        if (getMaskedColor() != null) {
            Color4f maskedColor = getMaskedColor();
            a3.a(maskedColor != null ? maskedColor.toProtobufInstance() : null);
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawImageRectCommandPayload) a3.build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
