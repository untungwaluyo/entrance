package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.IRect;
import com.microsoft.clarity.models.display.common.Rect;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.protomodels.mutationpayload.D;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawImageNineCommandPayload;
import kotlin.jvm.internal.k;

public final class DrawImageNine extends DrawImageBase {
    private final IRect center;
    private final Rect dst;
    private final DisplayCommandType type = DisplayCommandType.DrawImageNine;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawImageNine(IRect iRect, Rect rect, Integer num, Integer num2) {
        super(num, num2);
        k.f(iRect, "center");
        k.f(rect, "dst");
        this.center = iRect;
        this.dst = rect;
    }

    public final IRect getCenter() {
        return this.center;
    }

    public final Rect getDst() {
        return this.dst;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        D b9 = MutationPayload$DrawImageNineCommandPayload.newBuilder().a(this.center.toProtobufInstance()).b(this.dst.toProtobufInstance());
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            b9.d(paintIndex.intValue());
        }
        int i6 = 0;
        if (getImageIndex() != null) {
            Integer imageIndex = getImageIndex();
            b9.a(imageIndex != null ? imageIndex.intValue() : 0);
        }
        if (getMaskedWidth() != null) {
            Integer maskedWidth = getMaskedWidth();
            b9.c(maskedWidth != null ? maskedWidth.intValue() : 0);
        }
        if (getMaskedHeight() != null) {
            Integer maskedWidth2 = getMaskedWidth();
            if (maskedWidth2 != null) {
                i6 = maskedWidth2.intValue();
            }
            b9.b(i6);
        }
        if (getMaskedColor() != null) {
            Color4f maskedColor = getMaskedColor();
            b9.a(maskedColor != null ? maskedColor.toProtobufInstance() : null);
        }
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawImageNineCommandPayload) b9.build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
