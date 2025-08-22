package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0661d;
import com.google.protobuf.C0671g0;
import com.google.protobuf.C0688m0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.C0708x;
import com.google.protobuf.H;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$Vertices extends C0656b0 implements U0 {
    public static final int BONE_INDICES_FIELD_NUMBER = 6;
    public static final int BONE_WEIGHTS_FIELD_NUMBER = 7;
    public static final int COLORS_FIELD_NUMBER = 5;
    /* access modifiers changed from: private */
    public static final MutationPayload$Vertices DEFAULT_INSTANCE;
    public static final int INDICES_FIELD_NUMBER = 8;
    public static final int IS_VOLATILE_FIELD_NUMBER = 2;
    public static final int MODE_FIELD_NUMBER = 1;
    private static volatile U0 PARSER = null;
    public static final int POSITIONS_FIELD_NUMBER = 3;
    public static final int TEX_COORDS_FIELD_NUMBER = 4;
    private int bitField0_;
    private C0688m0 boneIndices_ = C0656b0.emptyProtobufList();
    private C0688m0 boneWeights_ = C0656b0.emptyProtobufList();
    private int colorsMemoizedSerializedSize = -1;
    private C0671g0 colors_ = C0656b0.emptyDoubleList();
    private int indicesMemoizedSerializedSize = -1;
    private C0671g0 indices_ = C0656b0.emptyDoubleList();
    private boolean isVolatile_;
    private double mode_;
    private C0688m0 positions_ = C0656b0.emptyProtobufList();
    private C0688m0 texCoords_ = C0656b0.emptyProtobufList();

    static {
        MutationPayload$Vertices mutationPayload$Vertices = new MutationPayload$Vertices();
        DEFAULT_INSTANCE = mutationPayload$Vertices;
        C0656b0.registerDefaultInstance(MutationPayload$Vertices.class, mutationPayload$Vertices);
    }

    private MutationPayload$Vertices() {
    }

    private void addAllBoneIndices(Iterable<? extends MutationPayload$DoubleList> iterable) {
        ensureBoneIndicesIsMutable();
        C0658c.addAll(iterable, this.boneIndices_);
    }

    private void addAllBoneWeights(Iterable<? extends MutationPayload$FloatList> iterable) {
        ensureBoneWeightsIsMutable();
        C0658c.addAll(iterable, this.boneWeights_);
    }

    /* access modifiers changed from: private */
    public void addAllColors(Iterable<? extends Double> iterable) {
        ensureColorsIsMutable();
        C0658c.addAll(iterable, this.colors_);
    }

    /* access modifiers changed from: private */
    public void addAllIndices(Iterable<? extends Double> iterable) {
        ensureIndicesIsMutable();
        C0658c.addAll(iterable, this.indices_);
    }

    /* access modifiers changed from: private */
    public void addAllPositions(Iterable<? extends MutationPayload$Point> iterable) {
        ensurePositionsIsMutable();
        C0658c.addAll(iterable, this.positions_);
    }

    /* access modifiers changed from: private */
    public void addAllTexCoords(Iterable<? extends MutationPayload$Point> iterable) {
        ensureTexCoordsIsMutable();
        C0658c.addAll(iterable, this.texCoords_);
    }

    /* access modifiers changed from: private */
    public void addBoneIndices(MutationPayload$DoubleList mutationPayload$DoubleList) {
        mutationPayload$DoubleList.getClass();
        ensureBoneIndicesIsMutable();
        this.boneIndices_.add(mutationPayload$DoubleList);
    }

    /* access modifiers changed from: private */
    public void addBoneWeights(MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensureBoneWeightsIsMutable();
        this.boneWeights_.add(mutationPayload$FloatList);
    }

    private void addColors(double d9) {
        ensureColorsIsMutable();
        ((C0708x) this.colors_).c(d9);
    }

    private void addIndices(double d9) {
        ensureIndicesIsMutable();
        ((C0708x) this.indices_).c(d9);
    }

    private void addPositions(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        ensurePositionsIsMutable();
        this.positions_.add(mutationPayload$Point);
    }

    private void addTexCoords(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        ensureTexCoordsIsMutable();
        this.texCoords_.add(mutationPayload$Point);
    }

    private void clearBoneIndices() {
        this.boneIndices_ = C0656b0.emptyProtobufList();
    }

    private void clearBoneWeights() {
        this.boneWeights_ = C0656b0.emptyProtobufList();
    }

    private void clearColors() {
        this.colors_ = C0656b0.emptyDoubleList();
    }

    private void clearIndices() {
        this.indices_ = C0656b0.emptyDoubleList();
    }

    private void clearIsVolatile() {
        this.bitField0_ &= -3;
        this.isVolatile_ = false;
    }

    private void clearMode() {
        this.bitField0_ &= -2;
        this.mode_ = 0.0d;
    }

    private void clearPositions() {
        this.positions_ = C0656b0.emptyProtobufList();
    }

    private void clearTexCoords() {
        this.texCoords_ = C0656b0.emptyProtobufList();
    }

    private void ensureBoneIndicesIsMutable() {
        C0688m0 m0Var = this.boneIndices_;
        if (!((C0661d) m0Var).f14488a) {
            this.boneIndices_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureBoneWeightsIsMutable() {
        C0688m0 m0Var = this.boneWeights_;
        if (!((C0661d) m0Var).f14488a) {
            this.boneWeights_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureColorsIsMutable() {
        C0671g0 g0Var = this.colors_;
        if (!((C0661d) g0Var).f14488a) {
            this.colors_ = C0656b0.mutableCopy(g0Var);
        }
    }

    private void ensureIndicesIsMutable() {
        C0671g0 g0Var = this.indices_;
        if (!((C0661d) g0Var).f14488a) {
            this.indices_ = C0656b0.mutableCopy(g0Var);
        }
    }

    private void ensurePositionsIsMutable() {
        C0688m0 m0Var = this.positions_;
        if (!((C0661d) m0Var).f14488a) {
            this.positions_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureTexCoordsIsMutable() {
        C0688m0 m0Var = this.texCoords_;
        if (!((C0661d) m0Var).f14488a) {
            this.texCoords_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static MutationPayload$Vertices getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static T0 newBuilder() {
        return (T0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$Vertices parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$Vertices) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Vertices parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$Vertices) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeBoneIndices(int i6) {
        ensureBoneIndicesIsMutable();
        this.boneIndices_.remove(i6);
    }

    private void removeBoneWeights(int i6) {
        ensureBoneWeightsIsMutable();
        this.boneWeights_.remove(i6);
    }

    private void removePositions(int i6) {
        ensurePositionsIsMutable();
        this.positions_.remove(i6);
    }

    private void removeTexCoords(int i6) {
        ensureTexCoordsIsMutable();
        this.texCoords_.remove(i6);
    }

    private void setBoneIndices(int i6, MutationPayload$DoubleList mutationPayload$DoubleList) {
        mutationPayload$DoubleList.getClass();
        ensureBoneIndicesIsMutable();
        this.boneIndices_.set(i6, mutationPayload$DoubleList);
    }

    private void setBoneWeights(int i6, MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensureBoneWeightsIsMutable();
        this.boneWeights_.set(i6, mutationPayload$FloatList);
    }

    private void setColors(int i6, double d9) {
        ensureColorsIsMutable();
        ((C0708x) this.colors_).h(i6, d9);
    }

    private void setIndices(int i6, double d9) {
        ensureIndicesIsMutable();
        ((C0708x) this.indices_).h(i6, d9);
    }

    /* access modifiers changed from: private */
    public void setIsVolatile(boolean z9) {
        this.bitField0_ |= 2;
        this.isVolatile_ = z9;
    }

    /* access modifiers changed from: private */
    public void setMode(double d9) {
        this.bitField0_ |= 1;
        this.mode_ = d9;
    }

    private void setPositions(int i6, MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        ensurePositionsIsMutable();
        this.positions_.set(i6, mutationPayload$Point);
    }

    private void setTexCoords(int i6, MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        ensureTexCoordsIsMutable();
        this.texCoords_.set(i6, mutationPayload$Point);
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$Vertices();
            case 2:
                return new T0();
            case 3:
                Class<MutationPayload$Point> cls = MutationPayload$Point.class;
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0006\u0000\u0001က\u0000\u0002ဇ\u0001\u0003\u001b\u0004\u001b\u0005#\u0006\u001b\u0007\u001b\b#", new Object[]{"bitField0_", "mode_", "isVolatile_", "positions_", cls, "texCoords_", cls, "colors_", "boneIndices_", MutationPayload$DoubleList.class, "boneWeights_", MutationPayload$FloatList.class, "indices_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$Vertices.class) {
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

    public MutationPayload$DoubleList getBoneIndices(int i6) {
        return (MutationPayload$DoubleList) this.boneIndices_.get(i6);
    }

    public int getBoneIndicesCount() {
        return this.boneIndices_.size();
    }

    public List<MutationPayload$DoubleList> getBoneIndicesList() {
        return this.boneIndices_;
    }

    public C0820x getBoneIndicesOrBuilder(int i6) {
        return (C0820x) this.boneIndices_.get(i6);
    }

    public List<? extends C0820x> getBoneIndicesOrBuilderList() {
        return this.boneIndices_;
    }

    public MutationPayload$FloatList getBoneWeights(int i6) {
        return (MutationPayload$FloatList) this.boneWeights_.get(i6);
    }

    public int getBoneWeightsCount() {
        return this.boneWeights_.size();
    }

    public List<MutationPayload$FloatList> getBoneWeightsList() {
        return this.boneWeights_;
    }

    public U getBoneWeightsOrBuilder(int i6) {
        return (U) this.boneWeights_.get(i6);
    }

    public List<? extends U> getBoneWeightsOrBuilderList() {
        return this.boneWeights_;
    }

    public double getColors(int i6) {
        return ((C0708x) this.colors_).g(i6);
    }

    public int getColorsCount() {
        return ((C0708x) this.colors_).size();
    }

    public List<Double> getColorsList() {
        return this.colors_;
    }

    public double getIndices(int i6) {
        return ((C0708x) this.indices_).g(i6);
    }

    public int getIndicesCount() {
        return ((C0708x) this.indices_).size();
    }

    public List<Double> getIndicesList() {
        return this.indices_;
    }

    public boolean getIsVolatile() {
        return this.isVolatile_;
    }

    public double getMode() {
        return this.mode_;
    }

    public MutationPayload$Point getPositions(int i6) {
        return (MutationPayload$Point) this.positions_.get(i6);
    }

    public int getPositionsCount() {
        return this.positions_.size();
    }

    public List<MutationPayload$Point> getPositionsList() {
        return this.positions_;
    }

    public C0821x0 getPositionsOrBuilder(int i6) {
        return (C0821x0) this.positions_.get(i6);
    }

    public List<? extends C0821x0> getPositionsOrBuilderList() {
        return this.positions_;
    }

    public MutationPayload$Point getTexCoords(int i6) {
        return (MutationPayload$Point) this.texCoords_.get(i6);
    }

    public int getTexCoordsCount() {
        return this.texCoords_.size();
    }

    public List<MutationPayload$Point> getTexCoordsList() {
        return this.texCoords_;
    }

    public C0821x0 getTexCoordsOrBuilder(int i6) {
        return (C0821x0) this.texCoords_.get(i6);
    }

    public List<? extends C0821x0> getTexCoordsOrBuilderList() {
        return this.texCoords_;
    }

    public boolean hasIsVolatile() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMode() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static T0 newBuilder(MutationPayload$Vertices mutationPayload$Vertices) {
        return (T0) DEFAULT_INSTANCE.createBuilder(mutationPayload$Vertices);
    }

    public static MutationPayload$Vertices parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Vertices) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Vertices parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$Vertices) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$Vertices parseFrom(C0691o oVar) {
        return (MutationPayload$Vertices) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    private void addBoneIndices(int i6, MutationPayload$DoubleList mutationPayload$DoubleList) {
        mutationPayload$DoubleList.getClass();
        ensureBoneIndicesIsMutable();
        this.boneIndices_.add(i6, mutationPayload$DoubleList);
    }

    private void addBoneWeights(int i6, MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensureBoneWeightsIsMutable();
        this.boneWeights_.add(i6, mutationPayload$FloatList);
    }

    private void addPositions(int i6, MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        ensurePositionsIsMutable();
        this.positions_.add(i6, mutationPayload$Point);
    }

    private void addTexCoords(int i6, MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        ensureTexCoordsIsMutable();
        this.texCoords_.add(i6, mutationPayload$Point);
    }

    public static MutationPayload$Vertices parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$Vertices) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$Vertices parseFrom(byte[] bArr) {
        return (MutationPayload$Vertices) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$Vertices parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$Vertices) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$Vertices parseFrom(InputStream inputStream) {
        return (MutationPayload$Vertices) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Vertices parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Vertices) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Vertices parseFrom(C0700t tVar) {
        return (MutationPayload$Vertices) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$Vertices parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$Vertices) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
