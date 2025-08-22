package com.microsoft.clarity.models.display.commands;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.images.Sampling;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.protomodels.mutationpayload.B;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DrawImageCommandPayload;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Sampling;
import kotlin.jvm.internal.k;

public final class DrawImage extends DrawImageBase {
    private final Sampling sampling;
    private final DisplayCommandType type = DisplayCommandType.DrawImage;
    private final float x;

    /* renamed from: y  reason: collision with root package name */
    private final float f15200y;

    public DrawImage(float f9, float f10, Integer num, Sampling sampling2, Integer num2) {
        super(num, num2);
        this.x = f9;
        this.f15200y = f10;
        this.sampling = sampling2;
    }

    public final Sampling getSampling() {
        return this.sampling;
    }

    public DisplayCommandType getType() {
        return this.type;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.f15200y;
    }

    public MutationPayload$DisplayCommandV2 toProtobufInstance() {
        B b9 = MutationPayload$DrawImageCommandPayload.newBuilder().a(this.x).b(this.f15200y);
        Integer paintIndex = getPaintIndex();
        if (paintIndex != null) {
            b9.d(paintIndex.intValue());
        }
        Sampling sampling2 = this.sampling;
        if (sampling2 != null) {
            b9.a((MutationPayload$Sampling) sampling2.toProtobufInstance());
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
        C0656b0 build = MutationPayload$DisplayCommandV2.newBuilder().a(getType().toProtobufType()).a((MutationPayload$DrawImageCommandPayload) b9.build()).build();
        k.e(build, "newBuilder()\n           …oad)\n            .build()");
        return (MutationPayload$DisplayCommandV2) build;
    }
}
