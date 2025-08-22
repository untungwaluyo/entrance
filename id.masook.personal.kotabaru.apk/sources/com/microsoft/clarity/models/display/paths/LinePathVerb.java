package com.microsoft.clarity.models.display.paths;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathVerb;
import kotlin.jvm.internal.k;

public final class LinePathVerb extends PathVerb {
    private final PathVerbType type = PathVerbType.LinePathVerb;
    private final float x;

    /* renamed from: y  reason: collision with root package name */
    private final float f15215y;

    public LinePathVerb(float f9, float f10) {
        this.x = f9;
        this.f15215y = f10;
    }

    public static /* synthetic */ LinePathVerb copy$default(LinePathVerb linePathVerb, float f9, float f10, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f9 = linePathVerb.x;
        }
        if ((i6 & 2) != 0) {
            f10 = linePathVerb.f15215y;
        }
        return linePathVerb.copy(f9, f10);
    }

    public final float component1() {
        return this.x;
    }

    public final float component2() {
        return this.f15215y;
    }

    public final LinePathVerb copy(float f9, float f10) {
        return new LinePathVerb(f9, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinePathVerb)) {
            return false;
        }
        LinePathVerb linePathVerb = (LinePathVerb) obj;
        return Float.compare(this.x, linePathVerb.x) == 0 && Float.compare(this.f15215y, linePathVerb.f15215y) == 0;
    }

    public PathVerbType getType() {
        return this.type;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.f15215y;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f15215y) + (Float.floatToIntBits(this.x) * 31);
    }

    public String toString() {
        return "LinePathVerb(x=" + this.x + ", y=" + this.f15215y + ')';
    }

    public MutationPayload$PathVerb toProtobufInstance() {
        C0656b0 build = MutationPayload$PathVerb.newBuilder().a(getType().toProtobufType()).f(this.x).i(this.f15215y).build();
        k.e(build, "newBuilder()\n           …Y(y)\n            .build()");
        return (MutationPayload$PathVerb) build;
    }
}
