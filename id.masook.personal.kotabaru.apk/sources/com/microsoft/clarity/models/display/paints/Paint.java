package com.microsoft.clarity.models.display.paints;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.j.a;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.models.display.paints.colorfilters.ColorFilter;
import com.microsoft.clarity.models.display.paints.loopers.Looper;
import com.microsoft.clarity.models.display.paints.maskfilters.MaskFilter;
import com.microsoft.clarity.models.display.paints.patheffects.PathEffect;
import com.microsoft.clarity.models.display.paints.shaders.Shader;
import com.microsoft.clarity.protomodels.mutationpayload.C0798l0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$ColorFilter;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Looper;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$MaskFilter;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Paint;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathEffect;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Shader;
import kotlin.jvm.internal.k;

public final class Paint implements IProtoModel<MutationPayload$Paint> {
    private final boolean antiAlias;
    private final long blendMode;
    private final Color4f color;
    private final ColorFilter colorFilter;
    private final boolean dither;
    private final Looper looper;
    private final MaskFilter maskFilter;
    private final PathEffect pathEffect;
    private final Shader shader;
    private final long strokeCap;
    private final long strokeJoin;
    private final float strokeMiter;
    private final float strokeWidth;
    private final long style;

    public Paint(Color4f color4f, long j, long j5, long j9, long j10, float f9, float f10, boolean z9, boolean z10, ColorFilter colorFilter2, MaskFilter maskFilter2, Shader shader2, Looper looper2, PathEffect pathEffect2) {
        k.f(color4f, "color");
        this.color = color4f;
        this.style = j;
        this.blendMode = j5;
        this.strokeCap = j9;
        this.strokeJoin = j10;
        this.strokeWidth = f9;
        this.strokeMiter = f10;
        this.antiAlias = z9;
        this.dither = z10;
        this.colorFilter = colorFilter2;
        this.maskFilter = maskFilter2;
        this.shader = shader2;
        this.looper = looper2;
        this.pathEffect = pathEffect2;
    }

    public static /* synthetic */ Paint copy$default(Paint paint, Color4f color4f, long j, long j5, long j9, long j10, float f9, float f10, boolean z9, boolean z10, ColorFilter colorFilter2, MaskFilter maskFilter2, Shader shader2, Looper looper2, PathEffect pathEffect2, int i6, Object obj) {
        Paint paint2 = paint;
        int i9 = i6;
        return paint.copy((i9 & 1) != 0 ? paint2.color : color4f, (i9 & 2) != 0 ? paint2.style : j, (i9 & 4) != 0 ? paint2.blendMode : j5, (i9 & 8) != 0 ? paint2.strokeCap : j9, (i9 & 16) != 0 ? paint2.strokeJoin : j10, (i9 & 32) != 0 ? paint2.strokeWidth : f9, (i9 & 64) != 0 ? paint2.strokeMiter : f10, (i9 & 128) != 0 ? paint2.antiAlias : z9, (i9 & 256) != 0 ? paint2.dither : z10, (i9 & 512) != 0 ? paint2.colorFilter : colorFilter2, (i9 & 1024) != 0 ? paint2.maskFilter : maskFilter2, (i9 & 2048) != 0 ? paint2.shader : shader2, (i9 & 4096) != 0 ? paint2.looper : looper2, (i9 & 8192) != 0 ? paint2.pathEffect : pathEffect2);
    }

    public final Color4f component1() {
        return this.color;
    }

    public final ColorFilter component10() {
        return this.colorFilter;
    }

    public final MaskFilter component11() {
        return this.maskFilter;
    }

    public final Shader component12() {
        return this.shader;
    }

    public final Looper component13() {
        return this.looper;
    }

    public final PathEffect component14() {
        return this.pathEffect;
    }

    public final long component2() {
        return this.style;
    }

    public final long component3() {
        return this.blendMode;
    }

    public final long component4() {
        return this.strokeCap;
    }

    public final long component5() {
        return this.strokeJoin;
    }

    public final float component6() {
        return this.strokeWidth;
    }

    public final float component7() {
        return this.strokeMiter;
    }

    public final boolean component8() {
        return this.antiAlias;
    }

    public final boolean component9() {
        return this.dither;
    }

    public final Paint copy(Color4f color4f, long j, long j5, long j9, long j10, float f9, float f10, boolean z9, boolean z10, ColorFilter colorFilter2, MaskFilter maskFilter2, Shader shader2, Looper looper2, PathEffect pathEffect2) {
        Color4f color4f2 = color4f;
        Color4f color4f3 = color4f2;
        k.f(color4f2, "color");
        return new Paint(color4f2, j, j5, j9, j10, f9, f10, z9, z10, colorFilter2, maskFilter2, shader2, looper2, pathEffect2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Paint)) {
            return false;
        }
        Paint paint = (Paint) obj;
        return k.a(this.color, paint.color) && this.style == paint.style && this.blendMode == paint.blendMode && this.strokeCap == paint.strokeCap && this.strokeJoin == paint.strokeJoin && Float.compare(this.strokeWidth, paint.strokeWidth) == 0 && Float.compare(this.strokeMiter, paint.strokeMiter) == 0 && this.antiAlias == paint.antiAlias && this.dither == paint.dither && k.a(this.colorFilter, paint.colorFilter) && k.a(this.maskFilter, paint.maskFilter) && k.a(this.shader, paint.shader) && k.a(this.looper, paint.looper) && k.a(this.pathEffect, paint.pathEffect);
    }

    public final boolean getAntiAlias() {
        return this.antiAlias;
    }

    public final long getBlendMode() {
        return this.blendMode;
    }

    public final Color4f getColor() {
        return this.color;
    }

    public final ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    public final boolean getDither() {
        return this.dither;
    }

    public final Looper getLooper() {
        return this.looper;
    }

    public final MaskFilter getMaskFilter() {
        return this.maskFilter;
    }

    public final PathEffect getPathEffect() {
        return this.pathEffect;
    }

    public final Shader getShader() {
        return this.shader;
    }

    public final long getStrokeCap() {
        return this.strokeCap;
    }

    public final long getStrokeJoin() {
        return this.strokeJoin;
    }

    public final float getStrokeMiter() {
        return this.strokeMiter;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final long getStyle() {
        return this.style;
    }

    public int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        long j = this.style;
        int i12 = (int) (j ^ (j >>> 32));
        long j5 = this.blendMode;
        int i13 = (int) (j5 ^ (j5 >>> 32));
        long j9 = this.strokeCap;
        int i14 = (int) (j9 ^ (j9 >>> 32));
        long j10 = this.strokeJoin;
        float f9 = this.strokeWidth;
        int a3 = a.a(this.strokeMiter, a.a(f9, (((int) (j10 ^ (j10 >>> 32))) + ((i14 + ((i13 + ((i12 + (this.color.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31), 31);
        boolean z9 = this.antiAlias;
        boolean z10 = true;
        if (z9) {
            z9 = true;
        }
        int i15 = (a3 + (z9 ? 1 : 0)) * 31;
        boolean z11 = this.dither;
        if (!z11) {
            z10 = z11;
        }
        int i16 = (i15 + (z10 ? 1 : 0)) * 31;
        ColorFilter colorFilter2 = this.colorFilter;
        int i17 = 0;
        if (colorFilter2 == null) {
            i6 = 0;
        } else {
            i6 = colorFilter2.hashCode();
        }
        int i18 = (i16 + i6) * 31;
        MaskFilter maskFilter2 = this.maskFilter;
        if (maskFilter2 == null) {
            i9 = 0;
        } else {
            i9 = maskFilter2.hashCode();
        }
        int i19 = (i18 + i9) * 31;
        Shader shader2 = this.shader;
        if (shader2 == null) {
            i10 = 0;
        } else {
            i10 = shader2.hashCode();
        }
        int i20 = (i19 + i10) * 31;
        Looper looper2 = this.looper;
        if (looper2 == null) {
            i11 = 0;
        } else {
            i11 = looper2.hashCode();
        }
        int i21 = (i20 + i11) * 31;
        PathEffect pathEffect2 = this.pathEffect;
        if (pathEffect2 != null) {
            i17 = pathEffect2.hashCode();
        }
        return i21 + i17;
    }

    public String toString() {
        return "Paint(color=" + this.color + ", style=" + this.style + ", blendMode=" + this.blendMode + ", strokeCap=" + this.strokeCap + ", strokeJoin=" + this.strokeJoin + ", strokeWidth=" + this.strokeWidth + ", strokeMiter=" + this.strokeMiter + ", antiAlias=" + this.antiAlias + ", dither=" + this.dither + ", colorFilter=" + this.colorFilter + ", maskFilter=" + this.maskFilter + ", shader=" + this.shader + ", looper=" + this.looper + ", pathEffect=" + this.pathEffect + ')';
    }

    public MutationPayload$Paint toProtobufInstance() {
        C0798l0 b9 = MutationPayload$Paint.newBuilder().a(this.color.toProtobufInstance()).d((double) this.style).a((double) this.blendMode).b((double) this.strokeCap).c((double) this.strokeJoin).b(this.strokeWidth).a(this.strokeMiter).a(this.antiAlias).b(this.dither);
        ColorFilter colorFilter2 = this.colorFilter;
        if (colorFilter2 != null) {
            b9.a((MutationPayload$ColorFilter) colorFilter2.toProtobufInstance());
        }
        MaskFilter maskFilter2 = this.maskFilter;
        if (maskFilter2 != null) {
            b9.a((MutationPayload$MaskFilter) maskFilter2.toProtobufInstance());
        }
        Shader shader2 = this.shader;
        if (shader2 != null) {
            b9.a((MutationPayload$Shader) shader2.toProtobufInstance());
        }
        Looper looper2 = this.looper;
        if (looper2 != null) {
            b9.a((MutationPayload$Looper) looper2.toProtobufInstance());
        }
        PathEffect pathEffect2 = this.pathEffect;
        if (pathEffect2 != null) {
            b9.a((MutationPayload$PathEffect) pathEffect2.toProtobufInstance());
        }
        C0656b0 build = b9.build();
        k.e(build, "builder.build()");
        return (MutationPayload$Paint) build;
    }
}
