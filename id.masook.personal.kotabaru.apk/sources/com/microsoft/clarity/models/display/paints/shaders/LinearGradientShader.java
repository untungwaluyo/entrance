package com.microsoft.clarity.models.display.paints.shaders;

import A1.c;
import I7.n;
import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.Point;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.protomodels.mutationpayload.J0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Shader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class LinearGradientShader extends Shader {
    private final List<Color4f> colors;
    private final Point end;
    private final long gradFlags;
    private final List<Float> localMatrix;
    private final List<Float> pos;
    private final Point start;
    private final long tileMode;
    private final ShaderType type = ShaderType.LinearGradientShader;

    public LinearGradientShader(Point point, Point point2, long j, long j5, List<Color4f> list, List<Float> list2, List<Float> list3) {
        k.f(point, "start");
        k.f(point2, "end");
        k.f(list, "colors");
        this.start = point;
        this.end = point2;
        this.tileMode = j;
        this.gradFlags = j5;
        this.colors = list;
        this.pos = list2;
        this.localMatrix = list3;
    }

    public static /* synthetic */ LinearGradientShader copy$default(LinearGradientShader linearGradientShader, Point point, Point point2, long j, long j5, List list, List list2, List list3, int i6, Object obj) {
        LinearGradientShader linearGradientShader2 = linearGradientShader;
        return linearGradientShader.copy((i6 & 1) != 0 ? linearGradientShader2.start : point, (i6 & 2) != 0 ? linearGradientShader2.end : point2, (i6 & 4) != 0 ? linearGradientShader2.tileMode : j, (i6 & 8) != 0 ? linearGradientShader2.gradFlags : j5, (i6 & 16) != 0 ? linearGradientShader2.colors : list, (i6 & 32) != 0 ? linearGradientShader2.pos : list2, (i6 & 64) != 0 ? linearGradientShader2.localMatrix : list3);
    }

    public final Point component1() {
        return this.start;
    }

    public final Point component2() {
        return this.end;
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

    public final LinearGradientShader copy(Point point, Point point2, long j, long j5, List<Color4f> list, List<Float> list2, List<Float> list3) {
        k.f(point, "start");
        k.f(point2, "end");
        List<Color4f> list4 = list;
        k.f(list4, "colors");
        return new LinearGradientShader(point, point2, j, j5, list4, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinearGradientShader)) {
            return false;
        }
        LinearGradientShader linearGradientShader = (LinearGradientShader) obj;
        return k.a(this.start, linearGradientShader.start) && k.a(this.end, linearGradientShader.end) && this.tileMode == linearGradientShader.tileMode && this.gradFlags == linearGradientShader.gradFlags && k.a(this.colors, linearGradientShader.colors) && k.a(this.pos, linearGradientShader.pos) && k.a(this.localMatrix, linearGradientShader.localMatrix);
    }

    public final List<Color4f> getColors() {
        return this.colors;
    }

    public final Point getEnd() {
        return this.end;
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

    public final Point getStart() {
        return this.start;
    }

    public final long getTileMode() {
        return this.tileMode;
    }

    public ShaderType getType() {
        return this.type;
    }

    public int hashCode() {
        int i6;
        int hashCode = this.end.hashCode();
        long j = this.tileMode;
        long j5 = this.gradFlags;
        int i9 = (int) (j5 ^ (j5 >>> 32));
        List<Color4f> list = this.colors;
        int e9 = c.e(list, (i9 + ((((int) (j ^ (j >>> 32))) + ((hashCode + (this.start.hashCode() * 31)) * 31)) * 31)) * 31, 31);
        List<Float> list2 = this.pos;
        int i10 = 0;
        if (list2 == null) {
            i6 = 0;
        } else {
            i6 = list2.hashCode();
        }
        int i11 = (e9 + i6) * 31;
        List<Float> list3 = this.localMatrix;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return i11 + i10;
    }

    public String toString() {
        return "LinearGradientShader(start=" + this.start + ", end=" + this.end + ", tileMode=" + this.tileMode + ", gradFlags=" + this.gradFlags + ", colors=" + this.colors + ", pos=" + this.pos + ", localMatrix=" + this.localMatrix + ')';
    }

    public MutationPayload$Shader toProtobufInstance() {
        J0 a3 = MutationPayload$Shader.newBuilder().a(getType().toProtobufType()).c(this.start.toProtobufInstance()).b(this.end.toProtobufInstance()).d((double) this.tileMode).a((double) this.gradFlags);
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
