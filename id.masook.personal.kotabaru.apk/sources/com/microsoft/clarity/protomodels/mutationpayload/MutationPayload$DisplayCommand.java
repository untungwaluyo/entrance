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
import com.google.protobuf.S;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$DisplayCommand extends C0656b0 implements C0801n {
    public static final int ANTI_ALIAS_FIELD_NUMBER = 3;
    public static final int BLOB_INDEX_FIELD_NUMBER = 29;
    public static final int BONES_FIELD_NUMBER = 32;
    public static final int BOUNDS_FIELD_NUMBER = 37;
    public static final int CENTER_FIELD_NUMBER = 24;
    public static final int CONSTRAINT_FIELD_NUMBER = 26;
    /* access modifiers changed from: private */
    public static final MutationPayload$DisplayCommand DEFAULT_INSTANCE;
    public static final int DST_FIELD_NUMBER = 22;
    public static final int FILTER_MODE_FIELD_NUMBER = 23;
    public static final int FLAGS_FIELD_NUMBER = 35;
    public static final int ID_FIELD_NUMBER = 33;
    public static final int IMAGE_FILTER_PAINT_FIELD_NUMBER = 38;
    public static final int IMAGE_INDEX_FIELD_NUMBER = 16;
    public static final int INNER_FIELD_NUMBER = 13;
    public static final int LATTICE_FIELD_NUMBER = 21;
    public static final int LEFT_FIELD_NUMBER = 41;
    public static final int MASKED_COLOR_FIELD_NUMBER = 20;
    public static final int MASKED_HEIGHT_FIELD_NUMBER = 19;
    public static final int MASKED_WIDTH_FIELD_NUMBER = 18;
    public static final int MATRIX_FIELD_NUMBER = 7;
    public static final int MODE_FIELD_NUMBER = 31;
    public static final int NAME_FIELD_NUMBER = 34;
    public static final int OP_FIELD_NUMBER = 2;
    public static final int OUTER_FIELD_NUMBER = 12;
    public static final int PAINT_INDEX_FIELD_NUMBER = 11;
    private static volatile U0 PARSER = null;
    public static final int PATH_INDEX_FIELD_NUMBER = 4;
    public static final int POINTS_FIELD_NUMBER = 28;
    public static final int POINT_MODE_FIELD_NUMBER = 27;
    public static final int RECT_FIELD_NUMBER = 5;
    public static final int RRECT_FIELD_NUMBER = 6;
    public static final int SAMPLING_FIELD_NUMBER = 17;
    public static final int SRC_FIELD_NUMBER = 25;
    public static final int START_ANGLE_FIELD_NUMBER = 8;
    public static final int SUBSET_FIELD_NUMBER = 36;
    public static final int SWEEP_ANGLE_FIELD_NUMBER = 9;
    public static final int SX_FIELD_NUMBER = 39;
    public static final int SY_FIELD_NUMBER = 40;
    public static final int TOP_FIELD_NUMBER = 42;
    public static final int TYPEENUM_FIELD_NUMBER = 43;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int USE_CENTER_FIELD_NUMBER = 10;
    public static final int VERTICES_INDEX_FIELD_NUMBER = 30;
    public static final int X_FIELD_NUMBER = 14;
    public static final int Y_FIELD_NUMBER = 15;
    private boolean antiAlias_;
    private int bitField0_;
    private int bitField1_;
    private int blobIndex_;
    private C0688m0 bones_ = C0656b0.emptyProtobufList();
    private MutationPayload$Rect bounds_;
    private MutationPayload$Rect center_;
    private int constraint_;
    private MutationPayload$Rect dst_;
    private double filterMode_;
    private int flags_;
    private int id_;
    private int imageFilterPaint_;
    private int imageIndex_;
    private MutationPayload$Rect inner_;
    private MutationPayload$Lattice lattice_;
    private float left_;
    private MutationPayload$Color4f maskedColor_;
    private int maskedHeight_;
    private int maskedWidth_;
    private int matrixMemoizedSerializedSize = -1;
    private C0680j0 matrix_ = C0656b0.emptyFloatList();
    private double mode_;
    private String name_ = "";
    private int op_;
    private MutationPayload$Rect outer_;
    private int paintIndex_;
    private int pathIndex_;
    private int pointMode_;
    private C0688m0 points_ = C0656b0.emptyProtobufList();
    private MutationPayload$Rect rect_;
    private MutationPayload$Rect rrect_;
    private MutationPayload$Sampling sampling_;
    private MutationPayload$Rect src_;
    private float startAngle_;
    private MutationPayload$Rect subset_;
    private float sweepAngle_;
    private float sx_;
    private float sy_;
    private float top_;
    private int typeOneOfCase_ = 0;
    private Object typeOneOf_;
    private boolean useCenter_;
    private int verticesIndex_;
    private float x_;
    private float y_;

    static {
        MutationPayload$DisplayCommand mutationPayload$DisplayCommand = new MutationPayload$DisplayCommand();
        DEFAULT_INSTANCE = mutationPayload$DisplayCommand;
        C0656b0.registerDefaultInstance(MutationPayload$DisplayCommand.class, mutationPayload$DisplayCommand);
    }

    private MutationPayload$DisplayCommand() {
    }

    private void addAllBones(Iterable<? extends MutationPayload$FloatList> iterable) {
        ensureBonesIsMutable();
        C0658c.addAll(iterable, this.bones_);
    }

    private void addAllMatrix(Iterable<? extends Float> iterable) {
        ensureMatrixIsMutable();
        C0658c.addAll(iterable, this.matrix_);
    }

    private void addAllPoints(Iterable<? extends MutationPayload$Point> iterable) {
        ensurePointsIsMutable();
        C0658c.addAll(iterable, this.points_);
    }

    private void addBones(MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensureBonesIsMutable();
        this.bones_.add(mutationPayload$FloatList);
    }

    private void addMatrix(float f9) {
        ensureMatrixIsMutable();
        ((S) this.matrix_).c(f9);
    }

    private void addPoints(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        ensurePointsIsMutable();
        this.points_.add(mutationPayload$Point);
    }

    private void clearAntiAlias() {
        this.bitField0_ &= -3;
        this.antiAlias_ = false;
    }

    private void clearBlobIndex() {
        this.bitField0_ &= -33554433;
        this.blobIndex_ = 0;
    }

    private void clearBones() {
        this.bones_ = C0656b0.emptyProtobufList();
    }

    private void clearBounds() {
        this.bounds_ = null;
        this.bitField1_ &= -2;
    }

    private void clearCenter() {
        this.center_ = null;
        this.bitField0_ &= -2097153;
    }

    private void clearConstraint() {
        this.bitField0_ &= -8388609;
        this.constraint_ = 0;
    }

    private void clearDst() {
        this.dst_ = null;
        this.bitField0_ &= -524289;
    }

    private void clearFilterMode() {
        this.bitField0_ &= -1048577;
        this.filterMode_ = 0.0d;
    }

    private void clearFlags() {
        this.bitField0_ &= -1073741825;
        this.flags_ = 0;
    }

    private void clearId() {
        this.bitField0_ &= -268435457;
        this.id_ = 0;
    }

    private void clearImageFilterPaint() {
        this.bitField1_ &= -3;
        this.imageFilterPaint_ = 0;
    }

    private void clearImageIndex() {
        this.bitField0_ &= -8193;
        this.imageIndex_ = 0;
    }

    private void clearInner() {
        this.inner_ = null;
        this.bitField0_ &= -1025;
    }

    private void clearLattice() {
        this.lattice_ = null;
        this.bitField0_ &= -262145;
    }

    private void clearLeft() {
        this.bitField1_ &= -17;
        this.left_ = 0.0f;
    }

    private void clearMaskedColor() {
        this.maskedColor_ = null;
        this.bitField0_ &= -131073;
    }

    private void clearMaskedHeight() {
        this.bitField0_ &= -65537;
        this.maskedHeight_ = 0;
    }

    private void clearMaskedWidth() {
        this.bitField0_ &= -32769;
        this.maskedWidth_ = 0;
    }

    private void clearMatrix() {
        this.matrix_ = C0656b0.emptyFloatList();
    }

    private void clearMode() {
        this.bitField0_ &= -134217729;
        this.mode_ = 0.0d;
    }

    private void clearName() {
        this.bitField0_ &= -536870913;
        this.name_ = getDefaultInstance().getName();
    }

    private void clearOp() {
        this.bitField0_ &= -2;
        this.op_ = 0;
    }

    private void clearOuter() {
        this.outer_ = null;
        this.bitField0_ &= -513;
    }

    private void clearPaintIndex() {
        this.bitField0_ &= -257;
        this.paintIndex_ = 0;
    }

    private void clearPathIndex() {
        this.bitField0_ &= -5;
        this.pathIndex_ = 0;
    }

    private void clearPointMode() {
        this.bitField0_ &= -16777217;
        this.pointMode_ = 0;
    }

    private void clearPoints() {
        this.points_ = C0656b0.emptyProtobufList();
    }

    private void clearRect() {
        this.rect_ = null;
        this.bitField0_ &= -9;
    }

    private void clearRrect() {
        this.rrect_ = null;
        this.bitField0_ &= -17;
    }

    private void clearSampling() {
        this.sampling_ = null;
        this.bitField0_ &= -16385;
    }

    private void clearSrc() {
        this.src_ = null;
        this.bitField0_ &= -4194305;
    }

    private void clearStartAngle() {
        this.bitField0_ &= -33;
        this.startAngle_ = 0.0f;
    }

    private void clearSubset() {
        this.subset_ = null;
        this.bitField0_ &= Integer.MAX_VALUE;
    }

    private void clearSweepAngle() {
        this.bitField0_ &= -65;
        this.sweepAngle_ = 0.0f;
    }

    private void clearSx() {
        this.bitField1_ &= -5;
        this.sx_ = 0.0f;
    }

    private void clearSy() {
        this.bitField1_ &= -9;
        this.sy_ = 0.0f;
    }

    private void clearTop() {
        this.bitField1_ &= -33;
        this.top_ = 0.0f;
    }

    private void clearType() {
        if (this.typeOneOfCase_ == 1) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeEnum() {
        if (this.typeOneOfCase_ == 43) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeOneOf() {
        this.typeOneOfCase_ = 0;
        this.typeOneOf_ = null;
    }

    private void clearUseCenter() {
        this.bitField0_ &= -129;
        this.useCenter_ = false;
    }

    private void clearVerticesIndex() {
        this.bitField0_ &= -67108865;
        this.verticesIndex_ = 0;
    }

    private void clearX() {
        this.bitField0_ &= -2049;
        this.x_ = 0.0f;
    }

    private void clearY() {
        this.bitField0_ &= -4097;
        this.y_ = 0.0f;
    }

    private void ensureBonesIsMutable() {
        C0688m0 m0Var = this.bones_;
        if (!((C0661d) m0Var).f14488a) {
            this.bones_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureMatrixIsMutable() {
        C0680j0 j0Var = this.matrix_;
        if (!((C0661d) j0Var).f14488a) {
            this.matrix_ = C0656b0.mutableCopy(j0Var);
        }
    }

    private void ensurePointsIsMutable() {
        C0688m0 m0Var = this.points_;
        if (!((C0661d) m0Var).f14488a) {
            this.points_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static MutationPayload$DisplayCommand getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeBounds(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.bounds_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.bounds_ = mutationPayload$Rect;
        } else {
            this.bounds_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.bounds_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField1_ |= 1;
    }

    private void mergeCenter(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.center_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.center_ = mutationPayload$Rect;
        } else {
            this.center_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.center_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 2097152;
    }

    private void mergeDst(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.dst_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.dst_ = mutationPayload$Rect;
        } else {
            this.dst_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.dst_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 524288;
    }

    private void mergeInner(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.inner_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.inner_ = mutationPayload$Rect;
        } else {
            this.inner_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.inner_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 1024;
    }

    private void mergeLattice(MutationPayload$Lattice mutationPayload$Lattice) {
        mutationPayload$Lattice.getClass();
        MutationPayload$Lattice mutationPayload$Lattice2 = this.lattice_;
        if (mutationPayload$Lattice2 == null || mutationPayload$Lattice2 == MutationPayload$Lattice.getDefaultInstance()) {
            this.lattice_ = mutationPayload$Lattice;
        } else {
            this.lattice_ = (MutationPayload$Lattice) ((C0778b0) MutationPayload$Lattice.newBuilder(this.lattice_).mergeFrom(mutationPayload$Lattice)).buildPartial();
        }
        this.bitField0_ |= 262144;
    }

    private void mergeMaskedColor(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        MutationPayload$Color4f mutationPayload$Color4f2 = this.maskedColor_;
        if (mutationPayload$Color4f2 == null || mutationPayload$Color4f2 == MutationPayload$Color4f.getDefaultInstance()) {
            this.maskedColor_ = mutationPayload$Color4f;
        } else {
            this.maskedColor_ = (MutationPayload$Color4f) ((C0783e) MutationPayload$Color4f.newBuilder(this.maskedColor_).mergeFrom(mutationPayload$Color4f)).buildPartial();
        }
        this.bitField0_ |= 131072;
    }

    private void mergeOuter(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.outer_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.outer_ = mutationPayload$Rect;
        } else {
            this.outer_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.outer_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 512;
    }

    private void mergeRect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.rect_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.rect_ = mutationPayload$Rect;
        } else {
            this.rect_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.rect_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    private void mergeRrect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.rrect_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.rrect_ = mutationPayload$Rect;
        } else {
            this.rrect_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.rrect_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 16;
    }

    private void mergeSampling(MutationPayload$Sampling mutationPayload$Sampling) {
        mutationPayload$Sampling.getClass();
        MutationPayload$Sampling mutationPayload$Sampling2 = this.sampling_;
        if (mutationPayload$Sampling2 == null || mutationPayload$Sampling2 == MutationPayload$Sampling.getDefaultInstance()) {
            this.sampling_ = mutationPayload$Sampling;
        } else {
            this.sampling_ = (MutationPayload$Sampling) ((A0) MutationPayload$Sampling.newBuilder(this.sampling_).mergeFrom(mutationPayload$Sampling)).buildPartial();
        }
        this.bitField0_ |= 16384;
    }

    private void mergeSrc(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.src_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.src_ = mutationPayload$Rect;
        } else {
            this.src_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.src_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 4194304;
    }

    private void mergeSubset(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.subset_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.subset_ = mutationPayload$Rect;
        } else {
            this.subset_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.subset_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= Integer.MIN_VALUE;
    }

    public static C0797l newBuilder() {
        return (C0797l) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DisplayCommand parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DisplayCommand) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DisplayCommand parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DisplayCommand) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeBones(int i6) {
        ensureBonesIsMutable();
        this.bones_.remove(i6);
    }

    private void removePoints(int i6) {
        ensurePointsIsMutable();
        this.points_.remove(i6);
    }

    private void setAntiAlias(boolean z9) {
        this.bitField0_ |= 2;
        this.antiAlias_ = z9;
    }

    private void setBlobIndex(int i6) {
        this.bitField0_ |= 33554432;
        this.blobIndex_ = i6;
    }

    private void setBones(int i6, MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensureBonesIsMutable();
        this.bones_.set(i6, mutationPayload$FloatList);
    }

    private void setBounds(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.bounds_ = mutationPayload$Rect;
        this.bitField1_ |= 1;
    }

    private void setCenter(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.center_ = mutationPayload$Rect;
        this.bitField0_ |= 2097152;
    }

    private void setConstraint(int i6) {
        this.bitField0_ |= 8388608;
        this.constraint_ = i6;
    }

    private void setDst(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.dst_ = mutationPayload$Rect;
        this.bitField0_ |= 524288;
    }

    private void setFilterMode(double d9) {
        this.bitField0_ |= 1048576;
        this.filterMode_ = d9;
    }

    private void setFlags(int i6) {
        this.bitField0_ |= 1073741824;
        this.flags_ = i6;
    }

    private void setId(int i6) {
        this.bitField0_ |= 268435456;
        this.id_ = i6;
    }

    private void setImageFilterPaint(int i6) {
        this.bitField1_ |= 2;
        this.imageFilterPaint_ = i6;
    }

    private void setImageIndex(int i6) {
        this.bitField0_ |= 8192;
        this.imageIndex_ = i6;
    }

    private void setInner(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.inner_ = mutationPayload$Rect;
        this.bitField0_ |= 1024;
    }

    private void setLattice(MutationPayload$Lattice mutationPayload$Lattice) {
        mutationPayload$Lattice.getClass();
        this.lattice_ = mutationPayload$Lattice;
        this.bitField0_ |= 262144;
    }

    private void setLeft(float f9) {
        this.bitField1_ |= 16;
        this.left_ = f9;
    }

    private void setMaskedColor(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        this.maskedColor_ = mutationPayload$Color4f;
        this.bitField0_ |= 131072;
    }

    private void setMaskedHeight(int i6) {
        this.bitField0_ |= 65536;
        this.maskedHeight_ = i6;
    }

    private void setMaskedWidth(int i6) {
        this.bitField0_ |= 32768;
        this.maskedWidth_ = i6;
    }

    private void setMatrix(int i6, float f9) {
        ensureMatrixIsMutable();
        ((S) this.matrix_).h(i6, f9);
    }

    private void setMode(double d9) {
        this.bitField0_ |= 134217728;
        this.mode_ = d9;
    }

    private void setName(String str) {
        str.getClass();
        this.bitField0_ |= 536870912;
        this.name_ = str;
    }

    private void setNameBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.name_ = oVar.m();
        this.bitField0_ |= 536870912;
    }

    private void setOp(int i6) {
        this.bitField0_ |= 1;
        this.op_ = i6;
    }

    private void setOuter(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.outer_ = mutationPayload$Rect;
        this.bitField0_ |= 512;
    }

    private void setPaintIndex(int i6) {
        this.bitField0_ |= 256;
        this.paintIndex_ = i6;
    }

    private void setPathIndex(int i6) {
        this.bitField0_ |= 4;
        this.pathIndex_ = i6;
    }

    private void setPointMode(int i6) {
        this.bitField0_ |= 16777216;
        this.pointMode_ = i6;
    }

    private void setPoints(int i6, MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        ensurePointsIsMutable();
        this.points_.set(i6, mutationPayload$Point);
    }

    private void setRect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.rect_ = mutationPayload$Rect;
        this.bitField0_ |= 8;
    }

    private void setRrect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.rrect_ = mutationPayload$Rect;
        this.bitField0_ |= 16;
    }

    private void setSampling(MutationPayload$Sampling mutationPayload$Sampling) {
        mutationPayload$Sampling.getClass();
        this.sampling_ = mutationPayload$Sampling;
        this.bitField0_ |= 16384;
    }

    private void setSrc(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.src_ = mutationPayload$Rect;
        this.bitField0_ |= 4194304;
    }

    private void setStartAngle(float f9) {
        this.bitField0_ |= 32;
        this.startAngle_ = f9;
    }

    private void setSubset(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.subset_ = mutationPayload$Rect;
        this.bitField0_ |= Integer.MIN_VALUE;
    }

    private void setSweepAngle(float f9) {
        this.bitField0_ |= 64;
        this.sweepAngle_ = f9;
    }

    private void setSx(float f9) {
        this.bitField1_ |= 4;
        this.sx_ = f9;
    }

    private void setSy(float f9) {
        this.bitField1_ |= 8;
        this.sy_ = f9;
    }

    private void setTop(float f9) {
        this.bitField1_ |= 32;
        this.top_ = f9;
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

    private void setTypeEnum(C0803o oVar) {
        this.typeOneOf_ = Integer.valueOf(oVar.getNumber());
        this.typeOneOfCase_ = 43;
    }

    private void setTypeEnumValue(int i6) {
        this.typeOneOfCase_ = 43;
        this.typeOneOf_ = Integer.valueOf(i6);
    }

    private void setUseCenter(boolean z9) {
        this.bitField0_ |= 128;
        this.useCenter_ = z9;
    }

    private void setVerticesIndex(int i6) {
        this.bitField0_ |= 67108864;
        this.verticesIndex_ = i6;
    }

    private void setX(float f9) {
        this.bitField0_ |= 2048;
        this.x_ = f9;
    }

    private void setY(float f9) {
        this.bitField0_ |= 4096;
        this.y_ = f9;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DisplayCommand();
            case 2:
                return new C0797l();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000+\u0001\u0002\u0001++\u0000\u0003\u0000\u0001Ȼ\u0000\u0002င\u0000\u0003ဇ\u0001\u0004င\u0002\u0005ဉ\u0003\u0006ဉ\u0004\u0007$\bခ\u0005\tခ\u0006\nဇ\u0007\u000bင\b\fဉ\t\rဉ\n\u000eခ\u000b\u000fခ\f\u0010င\r\u0011ဉ\u000e\u0012င\u000f\u0013င\u0010\u0014ဉ\u0011\u0015ဉ\u0012\u0016ဉ\u0013\u0017က\u0014\u0018ဉ\u0015\u0019ဉ\u0016\u001aင\u0017\u001bင\u0018\u001c\u001b\u001dင\u0019\u001eင\u001a\u001fက\u001b \u001b!င\u001c\"ለ\u001d#င\u001e$ဉ\u001f%ဉ &င!'ခ\"(ခ#)ခ$*ခ%+?\u0000", new Object[]{"typeOneOf_", "typeOneOfCase_", "bitField0_", "bitField1_", "op_", "antiAlias_", "pathIndex_", "rect_", "rrect_", "matrix_", "startAngle_", "sweepAngle_", "useCenter_", "paintIndex_", "outer_", "inner_", "x_", "y_", "imageIndex_", "sampling_", "maskedWidth_", "maskedHeight_", "maskedColor_", "lattice_", "dst_", "filterMode_", "center_", "src_", "constraint_", "pointMode_", "points_", MutationPayload$Point.class, "blobIndex_", "verticesIndex_", "mode_", "bones_", MutationPayload$FloatList.class, "id_", "name_", "flags_", "subset_", "bounds_", "imageFilterPaint_", "sx_", "sy_", "left_", "top_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DisplayCommand.class) {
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

    public int getBlobIndex() {
        return this.blobIndex_;
    }

    public MutationPayload$FloatList getBones(int i6) {
        return (MutationPayload$FloatList) this.bones_.get(i6);
    }

    public int getBonesCount() {
        return this.bones_.size();
    }

    public List<MutationPayload$FloatList> getBonesList() {
        return this.bones_;
    }

    public U getBonesOrBuilder(int i6) {
        return (U) this.bones_.get(i6);
    }

    public List<? extends U> getBonesOrBuilderList() {
        return this.bones_;
    }

    public MutationPayload$Rect getBounds() {
        MutationPayload$Rect mutationPayload$Rect = this.bounds_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public MutationPayload$Rect getCenter() {
        MutationPayload$Rect mutationPayload$Rect = this.center_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public int getConstraint() {
        return this.constraint_;
    }

    public MutationPayload$Rect getDst() {
        MutationPayload$Rect mutationPayload$Rect = this.dst_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public double getFilterMode() {
        return this.filterMode_;
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getId() {
        return this.id_;
    }

    public int getImageFilterPaint() {
        return this.imageFilterPaint_;
    }

    public int getImageIndex() {
        return this.imageIndex_;
    }

    public MutationPayload$Rect getInner() {
        MutationPayload$Rect mutationPayload$Rect = this.inner_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public MutationPayload$Lattice getLattice() {
        MutationPayload$Lattice mutationPayload$Lattice = this.lattice_;
        if (mutationPayload$Lattice == null) {
            return MutationPayload$Lattice.getDefaultInstance();
        }
        return mutationPayload$Lattice;
    }

    public float getLeft() {
        return this.left_;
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

    public double getMode() {
        return this.mode_;
    }

    public String getName() {
        return this.name_;
    }

    public C0691o getNameBytes() {
        return C0691o.f(this.name_);
    }

    public int getOp() {
        return this.op_;
    }

    public MutationPayload$Rect getOuter() {
        MutationPayload$Rect mutationPayload$Rect = this.outer_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public int getPaintIndex() {
        return this.paintIndex_;
    }

    public int getPathIndex() {
        return this.pathIndex_;
    }

    public int getPointMode() {
        return this.pointMode_;
    }

    public MutationPayload$Point getPoints(int i6) {
        return (MutationPayload$Point) this.points_.get(i6);
    }

    public int getPointsCount() {
        return this.points_.size();
    }

    public List<MutationPayload$Point> getPointsList() {
        return this.points_;
    }

    public C0821x0 getPointsOrBuilder(int i6) {
        return (C0821x0) this.points_.get(i6);
    }

    public List<? extends C0821x0> getPointsOrBuilderList() {
        return this.points_;
    }

    public MutationPayload$Rect getRect() {
        MutationPayload$Rect mutationPayload$Rect = this.rect_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public MutationPayload$Rect getRrect() {
        MutationPayload$Rect mutationPayload$Rect = this.rrect_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public MutationPayload$Sampling getSampling() {
        MutationPayload$Sampling mutationPayload$Sampling = this.sampling_;
        if (mutationPayload$Sampling == null) {
            return MutationPayload$Sampling.getDefaultInstance();
        }
        return mutationPayload$Sampling;
    }

    public MutationPayload$Rect getSrc() {
        MutationPayload$Rect mutationPayload$Rect = this.src_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public float getStartAngle() {
        return this.startAngle_;
    }

    public MutationPayload$Rect getSubset() {
        MutationPayload$Rect mutationPayload$Rect = this.subset_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public float getSweepAngle() {
        return this.sweepAngle_;
    }

    public float getSx() {
        return this.sx_;
    }

    public float getSy() {
        return this.sy_;
    }

    public float getTop() {
        return this.top_;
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

    public C0803o getTypeEnum() {
        if (this.typeOneOfCase_ != 43) {
            return C0803o.ClipRect;
        }
        C0803o a3 = C0803o.a(((Integer) this.typeOneOf_).intValue());
        if (a3 == null) {
            return C0803o.UNRECOGNIZED;
        }
        return a3;
    }

    public int getTypeEnumValue() {
        if (this.typeOneOfCase_ == 43) {
            return ((Integer) this.typeOneOf_).intValue();
        }
        return 0;
    }

    public C0799m getTypeOneOfCase() {
        int i6 = this.typeOneOfCase_;
        if (i6 == 0) {
            return C0799m.TYPEONEOF_NOT_SET;
        }
        if (i6 == 1) {
            return C0799m.TYPE;
        }
        if (i6 != 43) {
            return null;
        }
        return C0799m.TYPEENUM;
    }

    public boolean getUseCenter() {
        return this.useCenter_;
    }

    public int getVerticesIndex() {
        return this.verticesIndex_;
    }

    public float getX() {
        return this.x_;
    }

    public float getY() {
        return this.y_;
    }

    public boolean hasAntiAlias() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasBlobIndex() {
        if ((this.bitField0_ & 33554432) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasBounds() {
        if ((this.bitField1_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasCenter() {
        if ((this.bitField0_ & 2097152) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasConstraint() {
        if ((this.bitField0_ & 8388608) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasDst() {
        if ((this.bitField0_ & 524288) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasFilterMode() {
        if ((this.bitField0_ & 1048576) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasFlags() {
        if ((this.bitField0_ & 1073741824) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasId() {
        if ((this.bitField0_ & 268435456) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasImageFilterPaint() {
        if ((this.bitField1_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasImageIndex() {
        if ((this.bitField0_ & 8192) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasInner() {
        if ((this.bitField0_ & 1024) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasLattice() {
        if ((this.bitField0_ & 262144) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasLeft() {
        if ((this.bitField1_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMaskedColor() {
        if ((this.bitField0_ & 131072) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMaskedHeight() {
        if ((this.bitField0_ & 65536) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMaskedWidth() {
        if ((this.bitField0_ & 32768) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMode() {
        if ((this.bitField0_ & 134217728) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasName() {
        if ((this.bitField0_ & 536870912) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasOp() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasOuter() {
        if ((this.bitField0_ & 512) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPaintIndex() {
        if ((this.bitField0_ & 256) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPathIndex() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPointMode() {
        if ((this.bitField0_ & 16777216) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasRect() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasRrect() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSampling() {
        if ((this.bitField0_ & 16384) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSrc() {
        if ((this.bitField0_ & 4194304) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasStartAngle() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSubset() {
        if ((this.bitField0_ & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSweepAngle() {
        if ((this.bitField0_ & 64) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSx() {
        if ((this.bitField1_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSy() {
        if ((this.bitField1_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasTop() {
        if ((this.bitField1_ & 32) != 0) {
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
        if (this.typeOneOfCase_ == 43) {
            return true;
        }
        return false;
    }

    public boolean hasUseCenter() {
        if ((this.bitField0_ & 128) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasVerticesIndex() {
        if ((this.bitField0_ & 67108864) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasX() {
        if ((this.bitField0_ & 2048) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasY() {
        if ((this.bitField0_ & 4096) != 0) {
            return true;
        }
        return false;
    }

    public static C0797l newBuilder(MutationPayload$DisplayCommand mutationPayload$DisplayCommand) {
        return (C0797l) DEFAULT_INSTANCE.createBuilder(mutationPayload$DisplayCommand);
    }

    public static MutationPayload$DisplayCommand parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DisplayCommand) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DisplayCommand parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DisplayCommand) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DisplayCommand parseFrom(C0691o oVar) {
        return (MutationPayload$DisplayCommand) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    private void addBones(int i6, MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensureBonesIsMutable();
        this.bones_.add(i6, mutationPayload$FloatList);
    }

    private void addPoints(int i6, MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        ensurePointsIsMutable();
        this.points_.add(i6, mutationPayload$Point);
    }

    public static MutationPayload$DisplayCommand parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DisplayCommand) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DisplayCommand parseFrom(byte[] bArr) {
        return (MutationPayload$DisplayCommand) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DisplayCommand parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DisplayCommand) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DisplayCommand parseFrom(InputStream inputStream) {
        return (MutationPayload$DisplayCommand) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DisplayCommand parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DisplayCommand) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DisplayCommand parseFrom(C0700t tVar) {
        return (MutationPayload$DisplayCommand) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DisplayCommand parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DisplayCommand) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
