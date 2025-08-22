package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0661d;
import com.google.protobuf.C0680j0;
import com.google.protobuf.C0688m0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.H0;
import com.google.protobuf.S;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$Shader extends C0656b0 implements H0 {
    public static final int CENTER_FIELD_NUMBER = 18;
    public static final int COLOR4F_FIELD_NUMBER = 24;
    public static final int COLOR4F_SPACE_DATA_FIELD_NUMBER = 25;
    public static final int COLORS_FIELD_NUMBER = 15;
    /* access modifiers changed from: private */
    public static final MutationPayload$Shader DEFAULT_INSTANCE;
    public static final int END_ANGLE_FIELD_NUMBER = 21;
    public static final int END_FIELD_NUMBER = 12;
    public static final int GRAD_FLAGS_FIELD_NUMBER = 14;
    public static final int IMAGE_INDEX_FIELD_NUMBER = 7;
    public static final int LOCAL_MATRIX_FIELD_NUMBER = 17;
    public static final int MASKED_COLOR_FIELD_NUMBER = 10;
    public static final int MASKED_HEIGHT_FIELD_NUMBER = 9;
    public static final int MASKED_WIDTH_FIELD_NUMBER = 8;
    public static final int MATRIX_FIELD_NUMBER = 4;
    private static volatile U0 PARSER = null;
    public static final int POS_FIELD_NUMBER = 16;
    public static final int RADIUS_FIELD_NUMBER = 19;
    public static final int RAW_FIELD_NUMBER = 5;
    public static final int SAMPLING_FIELD_NUMBER = 6;
    public static final int SHADER_FIELD_NUMBER = 22;
    public static final int START_ANGLE_FIELD_NUMBER = 20;
    public static final int START_FIELD_NUMBER = 11;
    public static final int TILE_MODE_FIELD_NUMBER = 13;
    public static final int TYPEENUM_FIELD_NUMBER = 23;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int T_X_FIELD_NUMBER = 2;
    public static final int T_Y_FIELD_NUMBER = 3;
    private int bitField0_;
    private MutationPayload$Point center_;
    private MutationPayload$IntList color4FSpaceData_;
    private MutationPayload$Color4f color4F_;
    private C0688m0 colors_ = C0656b0.emptyProtobufList();
    private float endAngle_;
    private MutationPayload$Point end_;
    private double gradFlags_;
    private int imageIndex_;
    private int localMatrixMemoizedSerializedSize = -1;
    private C0680j0 localMatrix_ = C0656b0.emptyFloatList();
    private MutationPayload$Color4f maskedColor_;
    private int maskedHeight_;
    private int maskedWidth_;
    private int matrixMemoizedSerializedSize = -1;
    private C0680j0 matrix_ = C0656b0.emptyFloatList();
    private int posMemoizedSerializedSize = -1;
    private C0680j0 pos_ = C0656b0.emptyFloatList();
    private float radius_;
    private boolean raw_;
    private MutationPayload$Sampling sampling_;
    private MutationPayload$Shader shader_;
    private float startAngle_;
    private MutationPayload$Point start_;
    private double tX_;
    private double tY_;
    private double tileMode_;
    private int typeOneOfCase_ = 0;
    private Object typeOneOf_;

    static {
        MutationPayload$Shader mutationPayload$Shader = new MutationPayload$Shader();
        DEFAULT_INSTANCE = mutationPayload$Shader;
        C0656b0.registerDefaultInstance(MutationPayload$Shader.class, mutationPayload$Shader);
    }

    private MutationPayload$Shader() {
    }

    /* access modifiers changed from: private */
    public void addAllColors(Iterable<? extends MutationPayload$Color4f> iterable) {
        ensureColorsIsMutable();
        C0658c.addAll(iterable, this.colors_);
    }

    /* access modifiers changed from: private */
    public void addAllLocalMatrix(Iterable<? extends Float> iterable) {
        ensureLocalMatrixIsMutable();
        C0658c.addAll(iterable, this.localMatrix_);
    }

    /* access modifiers changed from: private */
    public void addAllMatrix(Iterable<? extends Float> iterable) {
        ensureMatrixIsMutable();
        C0658c.addAll(iterable, this.matrix_);
    }

    /* access modifiers changed from: private */
    public void addAllPos(Iterable<? extends Float> iterable) {
        ensurePosIsMutable();
        C0658c.addAll(iterable, this.pos_);
    }

    private void addColors(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        ensureColorsIsMutable();
        this.colors_.add(mutationPayload$Color4f);
    }

    private void addLocalMatrix(float f9) {
        ensureLocalMatrixIsMutable();
        ((S) this.localMatrix_).c(f9);
    }

    private void addMatrix(float f9) {
        ensureMatrixIsMutable();
        ((S) this.matrix_).c(f9);
    }

    private void addPos(float f9) {
        ensurePosIsMutable();
        ((S) this.pos_).c(f9);
    }

    private void clearCenter() {
        this.center_ = null;
        this.bitField0_ &= -4097;
    }

    private void clearColor4F() {
        this.color4F_ = null;
        this.bitField0_ &= -131073;
    }

    private void clearColor4FSpaceData() {
        this.color4FSpaceData_ = null;
        this.bitField0_ &= -262145;
    }

    private void clearColors() {
        this.colors_ = C0656b0.emptyProtobufList();
    }

    private void clearEnd() {
        this.end_ = null;
        this.bitField0_ &= -513;
    }

    private void clearEndAngle() {
        this.bitField0_ &= -32769;
        this.endAngle_ = 0.0f;
    }

    private void clearGradFlags() {
        this.bitField0_ &= -2049;
        this.gradFlags_ = 0.0d;
    }

    private void clearImageIndex() {
        this.bitField0_ &= -17;
        this.imageIndex_ = 0;
    }

    private void clearLocalMatrix() {
        this.localMatrix_ = C0656b0.emptyFloatList();
    }

    private void clearMaskedColor() {
        this.maskedColor_ = null;
        this.bitField0_ &= -129;
    }

    private void clearMaskedHeight() {
        this.bitField0_ &= -65;
        this.maskedHeight_ = 0;
    }

    private void clearMaskedWidth() {
        this.bitField0_ &= -33;
        this.maskedWidth_ = 0;
    }

    private void clearMatrix() {
        this.matrix_ = C0656b0.emptyFloatList();
    }

    private void clearPos() {
        this.pos_ = C0656b0.emptyFloatList();
    }

    private void clearRadius() {
        this.bitField0_ &= -8193;
        this.radius_ = 0.0f;
    }

    private void clearRaw() {
        this.bitField0_ &= -5;
        this.raw_ = false;
    }

    private void clearSampling() {
        this.sampling_ = null;
        this.bitField0_ &= -9;
    }

    private void clearShader() {
        this.shader_ = null;
        this.bitField0_ &= -65537;
    }

    private void clearStart() {
        this.start_ = null;
        this.bitField0_ &= -257;
    }

    private void clearStartAngle() {
        this.bitField0_ &= -16385;
        this.startAngle_ = 0.0f;
    }

    private void clearTX() {
        this.bitField0_ &= -2;
        this.tX_ = 0.0d;
    }

    private void clearTY() {
        this.bitField0_ &= -3;
        this.tY_ = 0.0d;
    }

    private void clearTileMode() {
        this.bitField0_ &= -1025;
        this.tileMode_ = 0.0d;
    }

    private void clearType() {
        if (this.typeOneOfCase_ == 1) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeEnum() {
        if (this.typeOneOfCase_ == 23) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeOneOf() {
        this.typeOneOfCase_ = 0;
        this.typeOneOf_ = null;
    }

    private void ensureColorsIsMutable() {
        C0688m0 m0Var = this.colors_;
        if (!((C0661d) m0Var).f14488a) {
            this.colors_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureLocalMatrixIsMutable() {
        C0680j0 j0Var = this.localMatrix_;
        if (!((C0661d) j0Var).f14488a) {
            this.localMatrix_ = C0656b0.mutableCopy(j0Var);
        }
    }

    private void ensureMatrixIsMutable() {
        C0680j0 j0Var = this.matrix_;
        if (!((C0661d) j0Var).f14488a) {
            this.matrix_ = C0656b0.mutableCopy(j0Var);
        }
    }

    private void ensurePosIsMutable() {
        C0680j0 j0Var = this.pos_;
        if (!((C0661d) j0Var).f14488a) {
            this.pos_ = C0656b0.mutableCopy(j0Var);
        }
    }

    public static MutationPayload$Shader getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeCenter(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        MutationPayload$Point mutationPayload$Point2 = this.center_;
        if (mutationPayload$Point2 == null || mutationPayload$Point2 == MutationPayload$Point.getDefaultInstance()) {
            this.center_ = mutationPayload$Point;
        } else {
            this.center_ = (MutationPayload$Point) ((C0819w0) MutationPayload$Point.newBuilder(this.center_).mergeFrom(mutationPayload$Point)).buildPartial();
        }
        this.bitField0_ |= 4096;
    }

    private void mergeColor4F(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        MutationPayload$Color4f mutationPayload$Color4f2 = this.color4F_;
        if (mutationPayload$Color4f2 == null || mutationPayload$Color4f2 == MutationPayload$Color4f.getDefaultInstance()) {
            this.color4F_ = mutationPayload$Color4f;
        } else {
            this.color4F_ = (MutationPayload$Color4f) ((C0783e) MutationPayload$Color4f.newBuilder(this.color4F_).mergeFrom(mutationPayload$Color4f)).buildPartial();
        }
        this.bitField0_ |= 131072;
    }

    private void mergeColor4FSpaceData(MutationPayload$IntList mutationPayload$IntList) {
        mutationPayload$IntList.getClass();
        MutationPayload$IntList mutationPayload$IntList2 = this.color4FSpaceData_;
        if (mutationPayload$IntList2 == null || mutationPayload$IntList2 == MutationPayload$IntList.getDefaultInstance()) {
            this.color4FSpaceData_ = mutationPayload$IntList;
        } else {
            this.color4FSpaceData_ = (MutationPayload$IntList) ((C0776a0) MutationPayload$IntList.newBuilder(this.color4FSpaceData_).mergeFrom(mutationPayload$IntList)).buildPartial();
        }
        this.bitField0_ |= 262144;
    }

    private void mergeEnd(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        MutationPayload$Point mutationPayload$Point2 = this.end_;
        if (mutationPayload$Point2 == null || mutationPayload$Point2 == MutationPayload$Point.getDefaultInstance()) {
            this.end_ = mutationPayload$Point;
        } else {
            this.end_ = (MutationPayload$Point) ((C0819w0) MutationPayload$Point.newBuilder(this.end_).mergeFrom(mutationPayload$Point)).buildPartial();
        }
        this.bitField0_ |= 512;
    }

    private void mergeMaskedColor(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        MutationPayload$Color4f mutationPayload$Color4f2 = this.maskedColor_;
        if (mutationPayload$Color4f2 == null || mutationPayload$Color4f2 == MutationPayload$Color4f.getDefaultInstance()) {
            this.maskedColor_ = mutationPayload$Color4f;
        } else {
            this.maskedColor_ = (MutationPayload$Color4f) ((C0783e) MutationPayload$Color4f.newBuilder(this.maskedColor_).mergeFrom(mutationPayload$Color4f)).buildPartial();
        }
        this.bitField0_ |= 128;
    }

    private void mergeSampling(MutationPayload$Sampling mutationPayload$Sampling) {
        mutationPayload$Sampling.getClass();
        MutationPayload$Sampling mutationPayload$Sampling2 = this.sampling_;
        if (mutationPayload$Sampling2 == null || mutationPayload$Sampling2 == MutationPayload$Sampling.getDefaultInstance()) {
            this.sampling_ = mutationPayload$Sampling;
        } else {
            this.sampling_ = (MutationPayload$Sampling) ((A0) MutationPayload$Sampling.newBuilder(this.sampling_).mergeFrom(mutationPayload$Sampling)).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    private void mergeShader(MutationPayload$Shader mutationPayload$Shader) {
        mutationPayload$Shader.getClass();
        MutationPayload$Shader mutationPayload$Shader2 = this.shader_;
        if (mutationPayload$Shader2 == null || mutationPayload$Shader2 == getDefaultInstance()) {
            this.shader_ = mutationPayload$Shader;
        } else {
            this.shader_ = (MutationPayload$Shader) ((J0) newBuilder(this.shader_).mergeFrom(mutationPayload$Shader)).buildPartial();
        }
        this.bitField0_ |= 65536;
    }

    private void mergeStart(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        MutationPayload$Point mutationPayload$Point2 = this.start_;
        if (mutationPayload$Point2 == null || mutationPayload$Point2 == MutationPayload$Point.getDefaultInstance()) {
            this.start_ = mutationPayload$Point;
        } else {
            this.start_ = (MutationPayload$Point) ((C0819w0) MutationPayload$Point.newBuilder(this.start_).mergeFrom(mutationPayload$Point)).buildPartial();
        }
        this.bitField0_ |= 256;
    }

    public static J0 newBuilder() {
        return (J0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$Shader parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$Shader) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Shader parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$Shader) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeColors(int i6) {
        ensureColorsIsMutable();
        this.colors_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void setCenter(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        this.center_ = mutationPayload$Point;
        this.bitField0_ |= 4096;
    }

    /* access modifiers changed from: private */
    public void setColor4F(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        this.color4F_ = mutationPayload$Color4f;
        this.bitField0_ |= 131072;
    }

    /* access modifiers changed from: private */
    public void setColor4FSpaceData(MutationPayload$IntList mutationPayload$IntList) {
        mutationPayload$IntList.getClass();
        this.color4FSpaceData_ = mutationPayload$IntList;
        this.bitField0_ |= 262144;
    }

    private void setColors(int i6, MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        ensureColorsIsMutable();
        this.colors_.set(i6, mutationPayload$Color4f);
    }

    /* access modifiers changed from: private */
    public void setEnd(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        this.end_ = mutationPayload$Point;
        this.bitField0_ |= 512;
    }

    /* access modifiers changed from: private */
    public void setEndAngle(float f9) {
        this.bitField0_ |= 32768;
        this.endAngle_ = f9;
    }

    /* access modifiers changed from: private */
    public void setGradFlags(double d9) {
        this.bitField0_ |= 2048;
        this.gradFlags_ = d9;
    }

    /* access modifiers changed from: private */
    public void setImageIndex(int i6) {
        this.bitField0_ |= 16;
        this.imageIndex_ = i6;
    }

    private void setLocalMatrix(int i6, float f9) {
        ensureLocalMatrixIsMutable();
        ((S) this.localMatrix_).h(i6, f9);
    }

    /* access modifiers changed from: private */
    public void setMaskedColor(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        this.maskedColor_ = mutationPayload$Color4f;
        this.bitField0_ |= 128;
    }

    /* access modifiers changed from: private */
    public void setMaskedHeight(int i6) {
        this.bitField0_ |= 64;
        this.maskedHeight_ = i6;
    }

    /* access modifiers changed from: private */
    public void setMaskedWidth(int i6) {
        this.bitField0_ |= 32;
        this.maskedWidth_ = i6;
    }

    private void setMatrix(int i6, float f9) {
        ensureMatrixIsMutable();
        ((S) this.matrix_).h(i6, f9);
    }

    private void setPos(int i6, float f9) {
        ensurePosIsMutable();
        ((S) this.pos_).h(i6, f9);
    }

    /* access modifiers changed from: private */
    public void setRadius(float f9) {
        this.bitField0_ |= 8192;
        this.radius_ = f9;
    }

    /* access modifiers changed from: private */
    public void setRaw(boolean z9) {
        this.bitField0_ |= 4;
        this.raw_ = z9;
    }

    /* access modifiers changed from: private */
    public void setSampling(MutationPayload$Sampling mutationPayload$Sampling) {
        mutationPayload$Sampling.getClass();
        this.sampling_ = mutationPayload$Sampling;
        this.bitField0_ |= 8;
    }

    /* access modifiers changed from: private */
    public void setShader(MutationPayload$Shader mutationPayload$Shader) {
        mutationPayload$Shader.getClass();
        this.shader_ = mutationPayload$Shader;
        this.bitField0_ |= 65536;
    }

    /* access modifiers changed from: private */
    public void setStart(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        this.start_ = mutationPayload$Point;
        this.bitField0_ |= 256;
    }

    /* access modifiers changed from: private */
    public void setStartAngle(float f9) {
        this.bitField0_ |= 16384;
        this.startAngle_ = f9;
    }

    /* access modifiers changed from: private */
    public void setTX(double d9) {
        this.bitField0_ |= 1;
        this.tX_ = d9;
    }

    /* access modifiers changed from: private */
    public void setTY(double d9) {
        this.bitField0_ |= 2;
        this.tY_ = d9;
    }

    /* access modifiers changed from: private */
    public void setTileMode(double d9) {
        this.bitField0_ |= 1024;
        this.tileMode_ = d9;
    }

    private void setType(String str) {
        str.getClass();
        this.typeOneOfCase_ = 1;
        this.typeOneOf_ = str;
    }

    private void setTypeBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.typeOneOf_ = oVar.m();
        this.typeOneOfCase_ = 1;
    }

    /* access modifiers changed from: private */
    public void setTypeEnum(L0 l02) {
        this.typeOneOf_ = Integer.valueOf(l02.getNumber());
        this.typeOneOfCase_ = 23;
    }

    private void setTypeEnumValue(int i6) {
        this.typeOneOfCase_ = 23;
        this.typeOneOf_ = Integer.valueOf(i6);
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$Shader();
            case 2:
                return new J0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0019\u0001\u0001\u0001\u0019\u0019\u0000\u0004\u0000\u0001Ȼ\u0000\u0002က\u0000\u0003က\u0001\u0004$\u0005ဇ\u0002\u0006ဉ\u0003\u0007င\u0004\bင\u0005\tင\u0006\nဉ\u0007\u000bဉ\b\fဉ\t\rက\n\u000eက\u000b\u000f\u001b\u0010$\u0011$\u0012ဉ\f\u0013ခ\r\u0014ခ\u000e\u0015ခ\u000f\u0016ဉ\u0010\u0017?\u0000\u0018ဉ\u0011\u0019ဉ\u0012", new Object[]{"typeOneOf_", "typeOneOfCase_", "bitField0_", "tX_", "tY_", "matrix_", "raw_", "sampling_", "imageIndex_", "maskedWidth_", "maskedHeight_", "maskedColor_", "start_", "end_", "tileMode_", "gradFlags_", "colors_", MutationPayload$Color4f.class, "pos_", "localMatrix_", "center_", "radius_", "startAngle_", "endAngle_", "shader_", "color4F_", "color4FSpaceData_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$Shader.class) {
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

    public MutationPayload$Point getCenter() {
        MutationPayload$Point mutationPayload$Point = this.center_;
        if (mutationPayload$Point == null) {
            return MutationPayload$Point.getDefaultInstance();
        }
        return mutationPayload$Point;
    }

    public MutationPayload$Color4f getColor4F() {
        MutationPayload$Color4f mutationPayload$Color4f = this.color4F_;
        if (mutationPayload$Color4f == null) {
            return MutationPayload$Color4f.getDefaultInstance();
        }
        return mutationPayload$Color4f;
    }

    public MutationPayload$IntList getColor4FSpaceData() {
        MutationPayload$IntList mutationPayload$IntList = this.color4FSpaceData_;
        if (mutationPayload$IntList == null) {
            return MutationPayload$IntList.getDefaultInstance();
        }
        return mutationPayload$IntList;
    }

    public MutationPayload$Color4f getColors(int i6) {
        return (MutationPayload$Color4f) this.colors_.get(i6);
    }

    public int getColorsCount() {
        return this.colors_.size();
    }

    public List<MutationPayload$Color4f> getColorsList() {
        return this.colors_;
    }

    public C0785f getColorsOrBuilder(int i6) {
        return (C0785f) this.colors_.get(i6);
    }

    public List<? extends C0785f> getColorsOrBuilderList() {
        return this.colors_;
    }

    public MutationPayload$Point getEnd() {
        MutationPayload$Point mutationPayload$Point = this.end_;
        if (mutationPayload$Point == null) {
            return MutationPayload$Point.getDefaultInstance();
        }
        return mutationPayload$Point;
    }

    public float getEndAngle() {
        return this.endAngle_;
    }

    public double getGradFlags() {
        return this.gradFlags_;
    }

    public int getImageIndex() {
        return this.imageIndex_;
    }

    public float getLocalMatrix(int i6) {
        return ((S) this.localMatrix_).g(i6);
    }

    public int getLocalMatrixCount() {
        return ((S) this.localMatrix_).size();
    }

    public List<Float> getLocalMatrixList() {
        return this.localMatrix_;
    }

    public MutationPayload$Color4f getMaskedColor() {
        MutationPayload$Color4f mutationPayload$Color4f = this.maskedColor_;
        if (mutationPayload$Color4f == null) {
            return MutationPayload$Color4f.getDefaultInstance();
        }
        return mutationPayload$Color4f;
    }

    public int getMaskedHeight() {
        return this.maskedHeight_;
    }

    public int getMaskedWidth() {
        return this.maskedWidth_;
    }

    public float getMatrix(int i6) {
        return ((S) this.matrix_).g(i6);
    }

    public int getMatrixCount() {
        return ((S) this.matrix_).size();
    }

    public List<Float> getMatrixList() {
        return this.matrix_;
    }

    public float getPos(int i6) {
        return ((S) this.pos_).g(i6);
    }

    public int getPosCount() {
        return ((S) this.pos_).size();
    }

    public List<Float> getPosList() {
        return this.pos_;
    }

    public float getRadius() {
        return this.radius_;
    }

    public boolean getRaw() {
        return this.raw_;
    }

    public MutationPayload$Sampling getSampling() {
        MutationPayload$Sampling mutationPayload$Sampling = this.sampling_;
        if (mutationPayload$Sampling == null) {
            return MutationPayload$Sampling.getDefaultInstance();
        }
        return mutationPayload$Sampling;
    }

    public MutationPayload$Shader getShader() {
        MutationPayload$Shader mutationPayload$Shader = this.shader_;
        if (mutationPayload$Shader == null) {
            return getDefaultInstance();
        }
        return mutationPayload$Shader;
    }

    public MutationPayload$Point getStart() {
        MutationPayload$Point mutationPayload$Point = this.start_;
        if (mutationPayload$Point == null) {
            return MutationPayload$Point.getDefaultInstance();
        }
        return mutationPayload$Point;
    }

    public float getStartAngle() {
        return this.startAngle_;
    }

    public double getTX() {
        return this.tX_;
    }

    public double getTY() {
        return this.tY_;
    }

    public double getTileMode() {
        return this.tileMode_;
    }

    @Deprecated
    public String getType() {
        if (this.typeOneOfCase_ == 1) {
            return (String) this.typeOneOf_;
        }
        return "";
    }

    @Deprecated
    public C0691o getTypeBytes() {
        String str;
        if (this.typeOneOfCase_ == 1) {
            str = (String) this.typeOneOf_;
        } else {
            str = "";
        }
        return C0691o.f(str);
    }

    public L0 getTypeEnum() {
        L0 l02;
        if (this.typeOneOfCase_ != 23) {
            return L0.ImageShader;
        }
        int intValue = ((Integer) this.typeOneOf_).intValue();
        if (intValue == 0) {
            l02 = L0.ImageShader;
        } else if (intValue == 1) {
            l02 = L0.LinearGradientShader;
        } else if (intValue == 2) {
            l02 = L0.RadialGradientShader;
        } else if (intValue == 3) {
            l02 = L0.SweepGradientShader;
        } else if (intValue == 4) {
            l02 = L0.LocalMatrixShader;
        } else if (intValue != 5) {
            l02 = null;
        } else {
            l02 = L0.Color4Shader;
        }
        if (l02 == null) {
            return L0.UNRECOGNIZED;
        }
        return l02;
    }

    public int getTypeEnumValue() {
        if (this.typeOneOfCase_ == 23) {
            return ((Integer) this.typeOneOf_).intValue();
        }
        return 0;
    }

    public K0 getTypeOneOfCase() {
        int i6 = this.typeOneOfCase_;
        if (i6 == 0) {
            return K0.TYPEONEOF_NOT_SET;
        }
        if (i6 == 1) {
            return K0.TYPE;
        }
        if (i6 != 23) {
            return null;
        }
        return K0.TYPEENUM;
    }

    public boolean hasCenter() {
        if ((this.bitField0_ & 4096) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasColor4F() {
        if ((this.bitField0_ & 131072) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasColor4FSpaceData() {
        if ((this.bitField0_ & 262144) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasEnd() {
        if ((this.bitField0_ & 512) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasEndAngle() {
        if ((this.bitField0_ & 32768) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasGradFlags() {
        if ((this.bitField0_ & 2048) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasImageIndex() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMaskedColor() {
        if ((this.bitField0_ & 128) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMaskedHeight() {
        if ((this.bitField0_ & 64) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMaskedWidth() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasRadius() {
        if ((this.bitField0_ & 8192) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasRaw() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSampling() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasShader() {
        if ((this.bitField0_ & 65536) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasStart() {
        if ((this.bitField0_ & 256) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasStartAngle() {
        if ((this.bitField0_ & 16384) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasTX() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasTY() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasTileMode() {
        if ((this.bitField0_ & 1024) != 0) {
            return true;
        }
        return false;
    }

    @Deprecated
    public boolean hasType() {
        if (this.typeOneOfCase_ == 1) {
            return true;
        }
        return false;
    }

    public boolean hasTypeEnum() {
        if (this.typeOneOfCase_ == 23) {
            return true;
        }
        return false;
    }

    public static J0 newBuilder(MutationPayload$Shader mutationPayload$Shader) {
        return (J0) DEFAULT_INSTANCE.createBuilder(mutationPayload$Shader);
    }

    public static MutationPayload$Shader parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Shader) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Shader parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$Shader) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$Shader parseFrom(C0691o oVar) {
        return (MutationPayload$Shader) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    private void addColors(int i6, MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        ensureColorsIsMutable();
        this.colors_.add(i6, mutationPayload$Color4f);
    }

    public static MutationPayload$Shader parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$Shader) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$Shader parseFrom(byte[] bArr) {
        return (MutationPayload$Shader) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$Shader parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$Shader) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$Shader parseFrom(InputStream inputStream) {
        return (MutationPayload$Shader) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Shader parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Shader) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Shader parseFrom(C0700t tVar) {
        return (MutationPayload$Shader) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$Shader parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$Shader) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
