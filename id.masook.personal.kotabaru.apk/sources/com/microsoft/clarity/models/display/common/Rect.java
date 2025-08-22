package com.microsoft.clarity.models.display.common;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.j.a;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Rect;
import kotlin.jvm.internal.k;

public class Rect implements IProtoModel<MutationPayload$Rect> {
    private final float bottom;
    private final float left;
    private final float right;
    private final float top;

    public Rect(float f9, float f10, float f11, float f12) {
        this.left = f9;
        this.top = f10;
        this.right = f11;
        this.bottom = f12;
    }

    public final boolean contains(float f9, float f10) {
        float f11 = this.left;
        if (f9 <= this.right && f11 <= f9) {
            float f12 = this.top;
            if (f10 > this.bottom || f12 > f10) {
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!cls2.equals(cls)) {
            return false;
        }
        k.d(obj, "null cannot be cast to non-null type com.microsoft.clarity.models.display.common.Rect");
        Rect rect = (Rect) obj;
        if (this.left == rect.left && this.top == rect.top && this.right == rect.right && this.bottom == rect.bottom) {
            return true;
        }
        return false;
    }

    public final float getBottom() {
        return this.bottom;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getRight() {
        return this.right;
    }

    public final float getTop() {
        return this.top;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.bottom) + a.a(this.right, a.a(this.top, Float.floatToIntBits(this.left) * 31, 31), 31);
    }

    public final boolean intersects(Rect rect) {
        k.f(rect, "rect");
        if (this.right <= rect.left || this.left >= rect.right || this.bottom <= rect.top || this.top >= rect.bottom) {
            return false;
        }
        return true;
    }

    public final Rect makeSorted() {
        return new Rect(Math.min(this.left, this.right), Math.min(this.top, this.bottom), Math.max(this.left, this.right), Math.max(this.top, this.bottom));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Rect(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        k.f(rect, "rect");
    }

    public MutationPayload$Rect toProtobufInstance() {
        C0656b0 build = MutationPayload$Rect.newBuilder().a(this.bottom).b(this.left).c(this.right).d(this.top).build();
        k.e(build, "newBuilder()\n           …top)\n            .build()");
        return (MutationPayload$Rect) build;
    }
}
