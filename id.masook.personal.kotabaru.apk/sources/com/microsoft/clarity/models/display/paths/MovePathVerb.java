package com.microsoft.clarity.models.display.paths;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathVerb;
import kotlin.jvm.internal.k;

public final class MovePathVerb extends PathVerb {
    private final PathVerbType type = PathVerbType.MovePathVerb;
    private final float x;

    /* renamed from: y  reason: collision with root package name */
    private final float f15216y;

    public MovePathVerb(float f9, float f10) {
        this.x = f9;
        this.f15216y = f10;
    }

    public static /* synthetic */ MovePathVerb copy$default(MovePathVerb movePathVerb, float f9, float f10, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f9 = movePathVerb.x;
        }
        if ((i6 & 2) != 0) {
            f10 = movePathVerb.f15216y;
        }
        return movePathVerb.copy(f9, f10);
    }

    public final float component1() {
        return this.x;
    }

    public final float component2() {
        return this.f15216y;
    }

    public final MovePathVerb copy(float f9, float f10) {
        return new MovePathVerb(f9, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MovePathVerb)) {
            return false;
        }
        MovePathVerb movePathVerb = (MovePathVerb) obj;
        return Float.compare(this.x, movePathVerb.x) == 0 && Float.compare(this.f15216y, movePathVerb.f15216y) == 0;
    }

    public PathVerbType getType() {
        return this.type;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.f15216y;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f15216y) + (Float.floatToIntBits(this.x) * 31);
    }

    public String toString() {
        return "MovePathVerb(x=" + this.x + ", y=" + this.f15216y + ')';
    }

    public MutationPayload$PathVerb toProtobufInstance() {
        C0656b0 build = MutationPayload$PathVerb.newBuilder().a(getType().toProtobufType()).f(this.x).i(this.f15216y).build();
        k.e(build, "newBuilder()\n           …Y(y)\n            .build()");
        return (MutationPayload$PathVerb) build;
    }
}
