package com.microsoft.clarity.models.display.common;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Point;
import kotlin.jvm.internal.k;

public final class Point implements IProtoModel<MutationPayload$Point> {
    private final float x;

    /* renamed from: y  reason: collision with root package name */
    private final float f15203y;

    public Point(float f9, float f10) {
        this.x = f9;
        this.f15203y = f10;
    }

    public static /* synthetic */ Point copy$default(Point point, float f9, float f10, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f9 = point.x;
        }
        if ((i6 & 2) != 0) {
            f10 = point.f15203y;
        }
        return point.copy(f9, f10);
    }

    public final Point add(float f9) {
        return add(f9, f9);
    }

    public final float component1() {
        return this.x;
    }

    public final float component2() {
        return this.f15203y;
    }

    public final Point copy(float f9, float f10) {
        return new Point(f9, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Point)) {
            return false;
        }
        Point point = (Point) obj;
        return Float.compare(this.x, point.x) == 0 && Float.compare(this.f15203y, point.f15203y) == 0;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.f15203y;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f15203y) + (Float.floatToIntBits(this.x) * 31);
    }

    public String toString() {
        return "Point(x=" + this.x + ", y=" + this.f15203y + ')';
    }

    public final Point add(float f9, float f10) {
        return new Point(this.x + f9, this.f15203y + f10);
    }

    public MutationPayload$Point toProtobufInstance() {
        C0656b0 build = MutationPayload$Point.newBuilder().a(this.x).b(this.f15203y).build();
        k.e(build, "newBuilder()\n           …Y(y)\n            .build()");
        return (MutationPayload$Point) build;
    }
}
