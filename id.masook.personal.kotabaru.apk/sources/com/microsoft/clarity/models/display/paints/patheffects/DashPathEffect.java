package com.microsoft.clarity.models.display.paints.patheffects;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathEffect;
import java.util.List;
import kotlin.jvm.internal.k;

public final class DashPathEffect extends PathEffect {
    private final List<Float> intervals;
    private final float phase;
    private final PathEffectType type = PathEffectType.DashPathEffect;

    public DashPathEffect(float f9, List<Float> list) {
        k.f(list, "intervals");
        this.phase = f9;
        this.intervals = list;
    }

    public static /* synthetic */ DashPathEffect copy$default(DashPathEffect dashPathEffect, float f9, List<Float> list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f9 = dashPathEffect.phase;
        }
        if ((i6 & 2) != 0) {
            list = dashPathEffect.intervals;
        }
        return dashPathEffect.copy(f9, list);
    }

    public final float component1() {
        return this.phase;
    }

    public final List<Float> component2() {
        return this.intervals;
    }

    public final DashPathEffect copy(float f9, List<Float> list) {
        k.f(list, "intervals");
        return new DashPathEffect(f9, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashPathEffect)) {
            return false;
        }
        DashPathEffect dashPathEffect = (DashPathEffect) obj;
        return Float.compare(this.phase, dashPathEffect.phase) == 0 && k.a(this.intervals, dashPathEffect.intervals);
    }

    public final List<Float> getIntervals() {
        return this.intervals;
    }

    public final float getPhase() {
        return this.phase;
    }

    public PathEffectType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.intervals.hashCode() + (Float.floatToIntBits(this.phase) * 31);
    }

    public String toString() {
        return "DashPathEffect(phase=" + this.phase + ", intervals=" + this.intervals + ')';
    }

    public MutationPayload$PathEffect toProtobufInstance() {
        C0656b0 build = MutationPayload$PathEffect.newBuilder().a(getType().toProtobufType()).b(this.phase).a((Iterable) this.intervals).build();
        k.e(build, "newBuilder()\n           …als)\n            .build()");
        return (MutationPayload$PathEffect) build;
    }
}
