package com.microsoft.clarity.models.display.paints.patheffects;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathEffect;
import kotlin.jvm.internal.k;

public final class CornerPathEffect extends PathEffect {
    private final float radius;
    private final PathEffectType type = PathEffectType.CornerPathEffect;

    public CornerPathEffect(float f9) {
        this.radius = f9;
    }

    public static /* synthetic */ CornerPathEffect copy$default(CornerPathEffect cornerPathEffect, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f9 = cornerPathEffect.radius;
        }
        return cornerPathEffect.copy(f9);
    }

    public final float component1() {
        return this.radius;
    }

    public final CornerPathEffect copy(float f9) {
        return new CornerPathEffect(f9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CornerPathEffect) && Float.compare(this.radius, ((CornerPathEffect) obj).radius) == 0;
    }

    public final float getRadius() {
        return this.radius;
    }

    public PathEffectType getType() {
        return this.type;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.radius);
    }

    public String toString() {
        return "CornerPathEffect(radius=" + this.radius + ')';
    }

    public MutationPayload$PathEffect toProtobufInstance() {
        C0656b0 build = MutationPayload$PathEffect.newBuilder().a(getType().toProtobufType()).c(this.radius).build();
        k.e(build, "newBuilder()\n           …ius)\n            .build()");
        return (MutationPayload$PathEffect) build;
    }
}
