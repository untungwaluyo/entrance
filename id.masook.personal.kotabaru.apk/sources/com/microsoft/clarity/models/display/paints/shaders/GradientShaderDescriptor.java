package com.microsoft.clarity.models.display.paints.shaders;

import A1.c;
import com.microsoft.clarity.models.display.paints.Color4f;
import java.util.List;
import kotlin.jvm.internal.k;

public final class GradientShaderDescriptor {
    private final List<Color4f> colors;
    private final long gradFlags;
    private final List<Float> localMatrix;
    private final List<Float> pos;
    private final long tileMode;

    public GradientShaderDescriptor(long j, long j5, List<Color4f> list, List<Float> list2, List<Float> list3) {
        k.f(list, "colors");
        this.tileMode = j;
        this.gradFlags = j5;
        this.colors = list;
        this.pos = list2;
        this.localMatrix = list3;
    }

    public static /* synthetic */ GradientShaderDescriptor copy$default(GradientShaderDescriptor gradientShaderDescriptor, long j, long j5, List list, List list2, List list3, int i6, Object obj) {
        GradientShaderDescriptor gradientShaderDescriptor2 = gradientShaderDescriptor;
        return gradientShaderDescriptor.copy((i6 & 1) != 0 ? gradientShaderDescriptor2.tileMode : j, (i6 & 2) != 0 ? gradientShaderDescriptor2.gradFlags : j5, (i6 & 4) != 0 ? gradientShaderDescriptor2.colors : list, (i6 & 8) != 0 ? gradientShaderDescriptor2.pos : list2, (i6 & 16) != 0 ? gradientShaderDescriptor2.localMatrix : list3);
    }

    public final long component1() {
        return this.tileMode;
    }

    public final long component2() {
        return this.gradFlags;
    }

    public final List<Color4f> component3() {
        return this.colors;
    }

    public final List<Float> component4() {
        return this.pos;
    }

    public final List<Float> component5() {
        return this.localMatrix;
    }

    public final GradientShaderDescriptor copy(long j, long j5, List<Color4f> list, List<Float> list2, List<Float> list3) {
        k.f(list, "colors");
        return new GradientShaderDescriptor(j, j5, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GradientShaderDescriptor)) {
            return false;
        }
        GradientShaderDescriptor gradientShaderDescriptor = (GradientShaderDescriptor) obj;
        return this.tileMode == gradientShaderDescriptor.tileMode && this.gradFlags == gradientShaderDescriptor.gradFlags && k.a(this.colors, gradientShaderDescriptor.colors) && k.a(this.pos, gradientShaderDescriptor.pos) && k.a(this.localMatrix, gradientShaderDescriptor.localMatrix);
    }

    public final List<Color4f> getColors() {
        return this.colors;
    }

    public final long getGradFlags() {
        return this.gradFlags;
    }

    public final List<Float> getLocalMatrix() {
        return this.localMatrix;
    }

    public final List<Float> getPos() {
        return this.pos;
    }

    public final long getTileMode() {
        return this.tileMode;
    }

    public int hashCode() {
        int i6;
        long j = this.tileMode;
        long j5 = this.gradFlags;
        List<Color4f> list = this.colors;
        int e9 = c.e(list, (((int) (j5 ^ (j5 >>> 32))) + (((int) (j ^ (j >>> 32))) * 31)) * 31, 31);
        List<Float> list2 = this.pos;
        int i9 = 0;
        if (list2 == null) {
            i6 = 0;
        } else {
            i6 = list2.hashCode();
        }
        int i10 = (e9 + i6) * 31;
        List<Float> list3 = this.localMatrix;
        if (list3 != null) {
            i9 = list3.hashCode();
        }
        return i10 + i9;
    }

    public String toString() {
        return "GradientShaderDescriptor(tileMode=" + this.tileMode + ", gradFlags=" + this.gradFlags + ", colors=" + this.colors + ", pos=" + this.pos + ", localMatrix=" + this.localMatrix + ')';
    }
}
