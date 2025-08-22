package com.microsoft.clarity.models.display.paints.shaders;

import A1.c;
import I7.n;
import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.j.a;
import com.microsoft.clarity.models.display.common.Point;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.protomodels.mutationpayload.J0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Shader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class RadialGradientShader extends Shader {
    private final Point center;
    private final List<Color4f> colors;
    private final long gradFlags;
    private final List<Float> localMatrix;
    private final List<Float> pos;
    private final float radius;
    private final long tileMode;
    private final ShaderType type = ShaderType.RadialGradientShader;

    public RadialGradientShader(Point point, float f9, long j, long j5, List<Color4f> list, List<Float> list2, List<Float> list3) {
        k.f(point, "center");
        k.f(list, "colors");
        this.center = point;
        this.radius = f9;
        this.tileMode = j;
        this.gradFlags = j5;
        this.colors = list;
        this.pos = list2;
        this.localMatrix = list3;
    }

    public static /* synthetic */ RadialGradientShader copy$default(RadialGradientShader radialGradientShader, Point point, float f9, long j, long j5, List list, List list2, List list3, int i6, Object obj) {
        RadialGradientShader radialGradientShader2 = radialGradientShader;
        return radialGradientShader.copy((i6 & 1) != 0 ? radialGradientShader2.center : point, (i6 & 2) != 0 ? radialGradientShader2.radius : f9, (i6 & 4) != 0 ? radialGradientShader2.tileMode : j, (i6 & 8) != 0 ? radialGradientShader2.gradFlags : j5, (i6 & 16) != 0 ? radialGradientShader2.colors : list, (i6 & 32) != 0 ? radialGradientShader2.pos : list2, (i6 & 64) != 0 ? radialGradientShader2.localMatrix : list3);
    }

    public final Point component1() {
        return this.center;
    }

    public final float component2() {
        return this.radius;
    }

    public final long component3() {
        return this.tileMode;
    }

    public final long component4() {
        return this.gradFlags;
    }

    public final List<Color4f> component5() {
        return this.colors;
    }

    public final List<Float> component6() {
        return this.pos;
    }

    public final List<Float> component7() {
        return this.localMatrix;
    }

    public final RadialGradientShader copy(Point point, float f9, long j, long j5, List<Color4f> list, List<Float> list2, List<Float> list3) {
        k.f(point, "center");
        List<Color4f> list4 = list;
        k.f(list4, "colors");
        return new RadialGradientShader(point, f9, j, j5, list4, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadialGradientShader)) {
            return false;
        }
        RadialGradientShader radialGradientShader = (RadialGradientShader) obj;
        return k.a(this.center, radialGradientShader.center) && Float.compare(this.radius, radialGradientShader.radius) == 0 && this.tileMode == radialGradientShader.tileMode && this.gradFlags == radialGradientShader.gradFlags && k.a(this.colors, radialGradientShader.colors) && k.a(this.pos, radialGradientShader.pos) && k.a(this.localMatrix, radialGradientShader.localMatrix);
    }

    public final Point getCenter() {
        return this.center;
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

    public final float getRadius() {
        return this.radius;
    }

    public final long getTileMode() {
        return this.tileMode;
    }

    public ShaderType getType() {
        return this.type;
    }

    public int hashCode() {
        int i6;
        int a3 = a.a(this.radius, this.center.hashCode() * 31, 31);
        long j = this.tileMode;
        long j5 = this.gradFlags;
        List<Color4f> list = this.colors;
        int e9 = c.e(list, (((int) (j5 ^ (j5 >>> 32))) + ((((int) (j ^ (j >>> 32))) + a3) * 31)) * 31, 31);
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
        return "RadialGradientShader(center=" + this.center + ", radius=" + this.radius + ", tileMode=" + this.tileMode + ", gradFlags=" + this.gradFlags + ", colors=" + this.colors + ", pos=" + this.pos + ", localMatrix=" + this.localMatrix + ')';
    }

    public MutationPayload$Shader toProtobufInstance() {
        J0 a3 = MutationPayload$Shader.newBuilder().a(getType().toProtobufType()).a(this.center.toProtobufInstance()).b(this.radius).d((double) this.tileMode).a((double) this.gradFlags);
        List<Color4f> list = this.colors;
        ArrayList arrayList = new ArrayList(o.L(list));
        for (Color4f protobufInstance : list) {
            arrayList.add(protobufInstance.toProtobufInstance());
        }
        J0 a7 = a3.a(n.p0(arrayList));
        List<Float> list2 = this.pos;
        if (list2 != null) {
            a7.c((Iterable) list2);
        }
        List<Float> list3 = this.localMatrix;
        if (list3 != null) {
            a7.a((Iterable) list3);
        }
        C0656b0 build = a7.build();
        k.e(build, "builder.build()");
        return (MutationPayload$Shader) build;
    }
}
