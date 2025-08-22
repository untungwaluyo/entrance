package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MutationPayload$Paint extends C0656b0 implements C0800m0 {
    public static final int ANTI_ALIAS_FIELD_NUMBER = 8;
    public static final int BLEND_MODE_FIELD_NUMBER = 3;
    public static final int COLOR_FIELD_NUMBER = 1;
    public static final int COLOR_FILTER_FIELD_NUMBER = 10;
    /* access modifiers changed from: private */
    public static final MutationPayload$Paint DEFAULT_INSTANCE;
    public static final int DITHER_FIELD_NUMBER = 9;
    public static final int LOOPER_FIELD_NUMBER = 13;
    public static final int MASK_FILTER_FIELD_NUMBER = 11;
    private static volatile U0 PARSER = null;
    public static final int PATH_EFFECT_FIELD_NUMBER = 14;
    public static final int SHADER_FIELD_NUMBER = 12;
    public static final int STROKE_CAP_FIELD_NUMBER = 4;
    public static final int STROKE_JOIN_FIELD_NUMBER = 5;
    public static final int STROKE_MITER_FIELD_NUMBER = 7;
    public static final int STROKE_WIDTH_FIELD_NUMBER = 6;
    public static final int STYLE_FIELD_NUMBER = 2;
    private boolean antiAlias_;
    private int bitField0_;
    private double blendMode_;
    private MutationPayload$ColorFilter colorFilter_;
    private MutationPayload$Color4f color_;
    private boolean dither_;
    private MutationPayload$Looper looper_;
    private MutationPayload$MaskFilter maskFilter_;
    private MutationPayload$PathEffect pathEffect_;
    private MutationPayload$Shader shader_;
    private double strokeCap_;
    private double strokeJoin_;
    private float strokeMiter_;
    private float strokeWidth_;
    private double style_;

    static {
        MutationPayload$Paint mutationPayload$Paint = new MutationPayload$Paint();
        DEFAULT_INSTANCE = mutationPayload$Paint;
        C0656b0.registerDefaultInstance(MutationPayload$Paint.class, mutationPayload$Paint);
    }

    private MutationPayload$Paint() {
    }

    private void clearAntiAlias() {
        this.bitField0_ &= -129;
        this.antiAlias_ = false;
    }

    private void clearBlendMode() {
        this.bitField0_ &= -5;
        this.blendMode_ = 0.0d;
    }

    private void clearColor() {
        this.color_ = null;
        this.bitField0_ &= -2;
    }

    private void clearColorFilter() {
        this.colorFilter_ = null;
        this.bitField0_ &= -513;
    }

    private void clearDither() {
        this.bitField0_ &= -257;
        this.dither_ = false;
    }

    private void clearLooper() {
        this.looper_ = null;
        this.bitField0_ &= -4097;
    }

    private void clearMaskFilter() {
        this.maskFilter_ = null;
        this.bitField0_ &= -1025;
    }

    private void clearPathEffect() {
        this.pathEffect_ = null;
        this.bitField0_ &= -8193;
    }

    private void clearShader() {
        this.shader_ = null;
        this.bitField0_ &= -2049;
    }

    private void clearStrokeCap() {
        this.bitField0_ &= -9;
        this.strokeCap_ = 0.0d;
    }

    private void clearStrokeJoin() {
        this.bitField0_ &= -17;
        this.strokeJoin_ = 0.0d;
    }

    private void clearStrokeMiter() {
        this.bitField0_ &= -65;
        this.strokeMiter_ = 0.0f;
    }

    private void clearStrokeWidth() {
        this.bitField0_ &= -33;
        this.strokeWidth_ = 0.0f;
    }

    private void clearStyle() {
        this.bitField0_ &= -3;
        this.style_ = 0.0d;
    }

    public static MutationPayload$Paint getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeColor(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        MutationPayload$Color4f mutationPayload$Color4f2 = this.color_;
        if (mutationPayload$Color4f2 == null || mutationPayload$Color4f2 == MutationPayload$Color4f.getDefaultInstance()) {
            this.color_ = mutationPayload$Color4f;
        } else {
            this.color_ = (MutationPayload$Color4f) ((C0783e) MutationPayload$Color4f.newBuilder(this.color_).mergeFrom(mutationPayload$Color4f)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    private void mergeColorFilter(MutationPayload$ColorFilter mutationPayload$ColorFilter) {
        mutationPayload$ColorFilter.getClass();
        MutationPayload$ColorFilter mutationPayload$ColorFilter2 = this.colorFilter_;
        if (mutationPayload$ColorFilter2 == null || mutationPayload$ColorFilter2 == MutationPayload$ColorFilter.getDefaultInstance()) {
            this.colorFilter_ = mutationPayload$ColorFilter;
        } else {
            this.colorFilter_ = (MutationPayload$ColorFilter) ((C0787g) MutationPayload$ColorFilter.newBuilder(this.colorFilter_).mergeFrom(mutationPayload$ColorFilter)).buildPartial();
        }
        this.bitField0_ |= 512;
    }

    private void mergeLooper(MutationPayload$Looper mutationPayload$Looper) {
        mutationPayload$Looper.getClass();
        MutationPayload$Looper mutationPayload$Looper2 = this.looper_;
        if (mutationPayload$Looper2 == null || mutationPayload$Looper2 == MutationPayload$Looper.getDefaultInstance()) {
            this.looper_ = mutationPayload$Looper;
        } else {
            this.looper_ = (MutationPayload$Looper) ((C0786f0) MutationPayload$Looper.newBuilder(this.looper_).mergeFrom(mutationPayload$Looper)).buildPartial();
        }
        this.bitField0_ |= 4096;
    }

    private void mergeMaskFilter(MutationPayload$MaskFilter mutationPayload$MaskFilter) {
        mutationPayload$MaskFilter.getClass();
        MutationPayload$MaskFilter mutationPayload$MaskFilter2 = this.maskFilter_;
        if (mutationPayload$MaskFilter2 == null || mutationPayload$MaskFilter2 == MutationPayload$MaskFilter.getDefaultInstance()) {
            this.maskFilter_ = mutationPayload$MaskFilter;
        } else {
            this.maskFilter_ = (MutationPayload$MaskFilter) ((C0792i0) MutationPayload$MaskFilter.newBuilder(this.maskFilter_).mergeFrom(mutationPayload$MaskFilter)).buildPartial();
        }
        this.bitField0_ |= 1024;
    }

    private void mergePathEffect(MutationPayload$PathEffect mutationPayload$PathEffect) {
        mutationPayload$PathEffect.getClass();
        MutationPayload$PathEffect mutationPayload$PathEffect2 = this.pathEffect_;
        if (mutationPayload$PathEffect2 == null || mutationPayload$PathEffect2 == MutationPayload$PathEffect.getDefaultInstance()) {
            this.pathEffect_ = mutationPayload$PathEffect;
        } else {
            this.pathEffect_ = (MutationPayload$PathEffect) ((C0804o0) MutationPayload$PathEffect.newBuilder(this.pathEffect_).mergeFrom(mutationPayload$PathEffect)).buildPartial();
        }
        this.bitField0_ |= 8192;
    }

    private void mergeShader(MutationPayload$Shader mutationPayload$Shader) {
        mutationPayload$Shader.getClass();
        MutationPayload$Shader mutationPayload$Shader2 = this.shader_;
        if (mutationPayload$Shader2 == null || mutationPayload$Shader2 == MutationPayload$Shader.getDefaultInstance()) {
            this.shader_ = mutationPayload$Shader;
        } else {
            this.shader_ = (MutationPayload$Shader) ((J0) MutationPayload$Shader.newBuilder(this.shader_).mergeFrom(mutationPayload$Shader)).buildPartial();
        }
        this.bitField0_ |= 2048;
    }

    public static C0798l0 newBuilder() {
        return (C0798l0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$Paint parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$Paint) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Paint parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$Paint) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAntiAlias(boolean z9) {
        this.bitField0_ |= 128;
        this.antiAlias_ = z9;
    }

    /* access modifiers changed from: private */
    public void setBlendMode(double d9) {
        this.bitField0_ |= 4;
        this.blendMode_ = d9;
    }

    /* access modifiers changed from: private */
    public void setColor(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        this.color_ = mutationPayload$Color4f;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setColorFilter(MutationPayload$ColorFilter mutationPayload$ColorFilter) {
        mutationPayload$ColorFilter.getClass();
        this.colorFilter_ = mutationPayload$ColorFilter;
        this.bitField0_ |= 512;
    }

    /* access modifiers changed from: private */
    public void setDither(boolean z9) {
        this.bitField0_ |= 256;
        this.dither_ = z9;
    }

    /* access modifiers changed from: private */
    public void setLooper(MutationPayload$Looper mutationPayload$Looper) {
        mutationPayload$Looper.getClass();
        this.looper_ = mutationPayload$Looper;
        this.bitField0_ |= 4096;
    }

    /* access modifiers changed from: private */
    public void setMaskFilter(MutationPayload$MaskFilter mutationPayload$MaskFilter) {
        mutationPayload$MaskFilter.getClass();
        this.maskFilter_ = mutationPayload$MaskFilter;
        this.bitField0_ |= 1024;
    }

    /* access modifiers changed from: private */
    public void setPathEffect(MutationPayload$PathEffect mutationPayload$PathEffect) {
        mutationPayload$PathEffect.getClass();
        this.pathEffect_ = mutationPayload$PathEffect;
        this.bitField0_ |= 8192;
    }

    /* access modifiers changed from: private */
    public void setShader(MutationPayload$Shader mutationPayload$Shader) {
        mutationPayload$Shader.getClass();
        this.shader_ = mutationPayload$Shader;
        this.bitField0_ |= 2048;
    }

    /* access modifiers changed from: private */
    public void setStrokeCap(double d9) {
        this.bitField0_ |= 8;
        this.strokeCap_ = d9;
    }

    /* access modifiers changed from: private */
    public void setStrokeJoin(double d9) {
        this.bitField0_ |= 16;
        this.strokeJoin_ = d9;
    }

    /* access modifiers changed from: private */
    public void setStrokeMiter(float f9) {
        this.bitField0_ |= 64;
        this.strokeMiter_ = f9;
    }

    /* access modifiers changed from: private */
    public void setStrokeWidth(float f9) {
        this.bitField0_ |= 32;
        this.strokeWidth_ = f9;
    }

    /* access modifiers changed from: private */
    public void setStyle(double d9) {
        this.bitField0_ |= 2;
        this.style_ = d9;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$Paint();
            case 2:
                return new C0798l0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဉ\u0000\u0002က\u0001\u0003က\u0002\u0004က\u0003\u0005က\u0004\u0006ခ\u0005\u0007ခ\u0006\bဇ\u0007\tဇ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r", new Object[]{"bitField0_", "color_", "style_", "blendMode_", "strokeCap_", "strokeJoin_", "strokeWidth_", "strokeMiter_", "antiAlias_", "dither_", "colorFilter_", "maskFilter_", "shader_", "looper_", "pathEffect_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$Paint.class) {
                        try {
                            U0 u05 = PARSER;
                            u02 = u05;
                            if (u05 == null) {
                                ? obj3 = new Object();
                                PARSER = obj3;
                                u02 = obj3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    u04 = u02;
                }
                return u04;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public boolean getAntiAlias() {
        return this.antiAlias_;
    }

    public double getBlendMode() {
        return this.blendMode_;
    }

    public MutationPayload$Color4f getColor() {
        MutationPayload$Color4f mutationPayload$Color4f = this.color_;
        if (mutationPayload$Color4f == null) {
            return MutationPayload$Color4f.getDefaultInstance();
        }
        return mutationPayload$Color4f;
    }

    public MutationPayload$ColorFilter getColorFilter() {
        MutationPayload$ColorFilter mutationPayload$ColorFilter = this.colorFilter_;
        if (mutationPayload$ColorFilter == null) {
            return MutationPayload$ColorFilter.getDefaultInstance();
        }
        return mutationPayload$ColorFilter;
    }

    public boolean getDither() {
        return this.dither_;
    }

    public MutationPayload$Looper getLooper() {
        MutationPayload$Looper mutationPayload$Looper = this.looper_;
        if (mutationPayload$Looper == null) {
            return MutationPayload$Looper.getDefaultInstance();
        }
        return mutationPayload$Looper;
    }

    public MutationPayload$MaskFilter getMaskFilter() {
        MutationPayload$MaskFilter mutationPayload$MaskFilter = this.maskFilter_;
        if (mutationPayload$MaskFilter == null) {
            return MutationPayload$MaskFilter.getDefaultInstance();
        }
        return mutationPayload$MaskFilter;
    }

    public MutationPayload$PathEffect getPathEffect() {
        MutationPayload$PathEffect mutationPayload$PathEffect = this.pathEffect_;
        if (mutationPayload$PathEffect == null) {
            return MutationPayload$PathEffect.getDefaultInstance();
        }
        return mutationPayload$PathEffect;
    }

    public MutationPayload$Shader getShader() {
        MutationPayload$Shader mutationPayload$Shader = this.shader_;
        if (mutationPayload$Shader == null) {
            return MutationPayload$Shader.getDefaultInstance();
        }
        return mutationPayload$Shader;
    }

    public double getStrokeCap() {
        return this.strokeCap_;
    }

    public double getStrokeJoin() {
        return this.strokeJoin_;
    }

    public float getStrokeMiter() {
        return this.strokeMiter_;
    }

    public float getStrokeWidth() {
        return this.strokeWidth_;
    }

    public double getStyle() {
        return this.style_;
    }

    public boolean hasAntiAlias() {
        if ((this.bitField0_ & 128) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasBlendMode() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasColor() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasColorFilter() {
        if ((this.bitField0_ & 512) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasDither() {
        if ((this.bitField0_ & 256) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasLooper() {
        if ((this.bitField0_ & 4096) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMaskFilter() {
        if ((this.bitField0_ & 1024) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPathEffect() {
        if ((this.bitField0_ & 8192) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasShader() {
        if ((this.bitField0_ & 2048) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasStrokeCap() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasStrokeJoin() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasStrokeMiter() {
        if ((this.bitField0_ & 64) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasStrokeWidth() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasStyle() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public static C0798l0 newBuilder(MutationPayload$Paint mutationPayload$Paint) {
        return (C0798l0) DEFAULT_INSTANCE.createBuilder(mutationPayload$Paint);
    }

    public static MutationPayload$Paint parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Paint) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Paint parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$Paint) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$Paint parseFrom(C0691o oVar) {
        return (MutationPayload$Paint) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$Paint parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$Paint) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$Paint parseFrom(byte[] bArr) {
        return (MutationPayload$Paint) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$Paint parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$Paint) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$Paint parseFrom(InputStream inputStream) {
        return (MutationPayload$Paint) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Paint parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Paint) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Paint parseFrom(C0700t tVar) {
        return (MutationPayload$Paint) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$Paint parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$Paint) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
