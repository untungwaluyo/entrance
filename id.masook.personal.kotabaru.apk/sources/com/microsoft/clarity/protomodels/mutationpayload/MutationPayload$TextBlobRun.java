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

public final class MutationPayload$TextBlobRun extends C0656b0 implements P0 {
    public static final int CLUSTERS_FIELD_NUMBER = 8;
    /* access modifiers changed from: private */
    public static final MutationPayload$TextBlobRun DEFAULT_INSTANCE;
    public static final int FONT_SCALE_X_FIELD_NUMBER = 3;
    public static final int FONT_SIZE_FIELD_NUMBER = 2;
    public static final int FONT_SKEW_X_FIELD_NUMBER = 4;
    public static final int GLYPHS_FIELD_NUMBER = 6;
    private static volatile U0 PARSER = null;
    public static final int POINT_FIELD_NUMBER = 1;
    public static final int POSITIONS_FIELD_NUMBER = 7;
    public static final int TEXT_FIELD_NUMBER = 9;
    public static final int TYPEFACE_INDEX_FIELD_NUMBER = 5;
    private int bitField0_;
    private int clustersMemoizedSerializedSize = -1;
    private C0671g0 clusters_ = C0656b0.emptyDoubleList();
    private float fontScaleX_;
    private float fontSize_;
    private float fontSkewX_;
    private int glyphsMemoizedSerializedSize = -1;
    private C0671g0 glyphs_ = C0656b0.emptyDoubleList();
    private MutationPayload$Point point_;
    private C0688m0 positions_ = C0656b0.emptyProtobufList();
    private String text_ = "";
    private int typefaceIndex_;

    static {
        MutationPayload$TextBlobRun mutationPayload$TextBlobRun = new MutationPayload$TextBlobRun();
        DEFAULT_INSTANCE = mutationPayload$TextBlobRun;
        C0656b0.registerDefaultInstance(MutationPayload$TextBlobRun.class, mutationPayload$TextBlobRun);
    }

    private MutationPayload$TextBlobRun() {
    }

    /* access modifiers changed from: private */
    public void addAllClusters(Iterable<? extends Double> iterable) {
        ensureClustersIsMutable();
        C0658c.addAll(iterable, this.clusters_);
    }

    /* access modifiers changed from: private */
    public void addAllGlyphs(Iterable<? extends Double> iterable) {
        ensureGlyphsIsMutable();
        C0658c.addAll(iterable, this.glyphs_);
    }

    private void addAllPositions(Iterable<? extends MutationPayload$FloatList> iterable) {
        ensurePositionsIsMutable();
        C0658c.addAll(iterable, this.positions_);
    }

    private void addClusters(double d9) {
        ensureClustersIsMutable();
        ((C0708x) this.clusters_).c(d9);
    }

    private void addGlyphs(double d9) {
        ensureGlyphsIsMutable();
        ((C0708x) this.glyphs_).c(d9);
    }

    /* access modifiers changed from: private */
    public void addPositions(MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensurePositionsIsMutable();
        this.positions_.add(mutationPayload$FloatList);
    }

    private void clearClusters() {
        this.clusters_ = C0656b0.emptyDoubleList();
    }

    private void clearFontScaleX() {
        this.bitField0_ &= -5;
        this.fontScaleX_ = 0.0f;
    }

    private void clearFontSize() {
        this.bitField0_ &= -3;
        this.fontSize_ = 0.0f;
    }

    private void clearFontSkewX() {
        this.bitField0_ &= -9;
        this.fontSkewX_ = 0.0f;
    }

    private void clearGlyphs() {
        this.glyphs_ = C0656b0.emptyDoubleList();
    }

    private void clearPoint() {
        this.point_ = null;
        this.bitField0_ &= -2;
    }

    private void clearPositions() {
        this.positions_ = C0656b0.emptyProtobufList();
    }

    private void clearText() {
        this.bitField0_ &= -33;
        this.text_ = getDefaultInstance().getText();
    }

    private void clearTypefaceIndex() {
        this.bitField0_ &= -17;
        this.typefaceIndex_ = 0;
    }

    private void ensureClustersIsMutable() {
        C0671g0 g0Var = this.clusters_;
        if (!((C0661d) g0Var).f14488a) {
            this.clusters_ = C0656b0.mutableCopy(g0Var);
        }
    }

    private void ensureGlyphsIsMutable() {
        C0671g0 g0Var = this.glyphs_;
        if (!((C0661d) g0Var).f14488a) {
            this.glyphs_ = C0656b0.mutableCopy(g0Var);
        }
    }

    private void ensurePositionsIsMutable() {
        C0688m0 m0Var = this.positions_;
        if (!((C0661d) m0Var).f14488a) {
            this.positions_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static MutationPayload$TextBlobRun getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergePoint(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        MutationPayload$Point mutationPayload$Point2 = this.point_;
        if (mutationPayload$Point2 == null || mutationPayload$Point2 == MutationPayload$Point.getDefaultInstance()) {
            this.point_ = mutationPayload$Point;
        } else {
            this.point_ = (MutationPayload$Point) ((C0819w0) MutationPayload$Point.newBuilder(this.point_).mergeFrom(mutationPayload$Point)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static O0 newBuilder() {
        return (O0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$TextBlobRun parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$TextBlobRun) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$TextBlobRun parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$TextBlobRun) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removePositions(int i6) {
        ensurePositionsIsMutable();
        this.positions_.remove(i6);
    }

    private void setClusters(int i6, double d9) {
        ensureClustersIsMutable();
        ((C0708x) this.clusters_).h(i6, d9);
    }

    /* access modifiers changed from: private */
    public void setFontScaleX(float f9) {
        this.bitField0_ |= 4;
        this.fontScaleX_ = f9;
    }

    /* access modifiers changed from: private */
    public void setFontSize(float f9) {
        this.bitField0_ |= 2;
        this.fontSize_ = f9;
    }

    /* access modifiers changed from: private */
    public void setFontSkewX(float f9) {
        this.bitField0_ |= 8;
        this.fontSkewX_ = f9;
    }

    private void setGlyphs(int i6, double d9) {
        ensureGlyphsIsMutable();
        ((C0708x) this.glyphs_).h(i6, d9);
    }

    /* access modifiers changed from: private */
    public void setPoint(MutationPayload$Point mutationPayload$Point) {
        mutationPayload$Point.getClass();
        this.point_ = mutationPayload$Point;
        this.bitField0_ |= 1;
    }

    private void setPositions(int i6, MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensurePositionsIsMutable();
        this.positions_.set(i6, mutationPayload$FloatList);
    }

    /* access modifiers changed from: private */
    public void setText(String str) {
        str.getClass();
        this.bitField0_ |= 32;
        this.text_ = str;
    }

    private void setTextBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.text_ = oVar.m();
        this.bitField0_ |= 32;
    }

    /* access modifiers changed from: private */
    public void setTypefaceIndex(int i6) {
        this.bitField0_ |= 16;
        this.typefaceIndex_ = i6;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$TextBlobRun();
            case 2:
                return new O0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0003\u0000\u0001ဉ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005င\u0004\u0006#\u0007\u001b\b#\tለ\u0005", new Object[]{"bitField0_", "point_", "fontSize_", "fontScaleX_", "fontSkewX_", "typefaceIndex_", "glyphs_", "positions_", MutationPayload$FloatList.class, "clusters_", "text_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$TextBlobRun.class) {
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

    public double getClusters(int i6) {
        return ((C0708x) this.clusters_).g(i6);
    }

    public int getClustersCount() {
        return ((C0708x) this.clusters_).size();
    }

    public List<Double> getClustersList() {
        return this.clusters_;
    }

    public float getFontScaleX() {
        return this.fontScaleX_;
    }

    public float getFontSize() {
        return this.fontSize_;
    }

    public float getFontSkewX() {
        return this.fontSkewX_;
    }

    public double getGlyphs(int i6) {
        return ((C0708x) this.glyphs_).g(i6);
    }

    public int getGlyphsCount() {
        return ((C0708x) this.glyphs_).size();
    }

    public List<Double> getGlyphsList() {
        return this.glyphs_;
    }

    public MutationPayload$Point getPoint() {
        MutationPayload$Point mutationPayload$Point = this.point_;
        if (mutationPayload$Point == null) {
            return MutationPayload$Point.getDefaultInstance();
        }
        return mutationPayload$Point;
    }

    public MutationPayload$FloatList getPositions(int i6) {
        return (MutationPayload$FloatList) this.positions_.get(i6);
    }

    public int getPositionsCount() {
        return this.positions_.size();
    }

    public List<MutationPayload$FloatList> getPositionsList() {
        return this.positions_;
    }

    public U getPositionsOrBuilder(int i6) {
        return (U) this.positions_.get(i6);
    }

    public List<? extends U> getPositionsOrBuilderList() {
        return this.positions_;
    }

    public String getText() {
        return this.text_;
    }

    public C0691o getTextBytes() {
        return C0691o.f(this.text_);
    }

    public int getTypefaceIndex() {
        return this.typefaceIndex_;
    }

    public boolean hasFontScaleX() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasFontSize() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasFontSkewX() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPoint() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasText() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasTypefaceIndex() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public static O0 newBuilder(MutationPayload$TextBlobRun mutationPayload$TextBlobRun) {
        return (O0) DEFAULT_INSTANCE.createBuilder(mutationPayload$TextBlobRun);
    }

    public static MutationPayload$TextBlobRun parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$TextBlobRun) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$TextBlobRun parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$TextBlobRun) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$TextBlobRun parseFrom(C0691o oVar) {
        return (MutationPayload$TextBlobRun) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    private void addPositions(int i6, MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensurePositionsIsMutable();
        this.positions_.add(i6, mutationPayload$FloatList);
    }

    public static MutationPayload$TextBlobRun parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$TextBlobRun) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$TextBlobRun parseFrom(byte[] bArr) {
        return (MutationPayload$TextBlobRun) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$TextBlobRun parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$TextBlobRun) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$TextBlobRun parseFrom(InputStream inputStream) {
        return (MutationPayload$TextBlobRun) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$TextBlobRun parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$TextBlobRun) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$TextBlobRun parseFrom(C0700t tVar) {
        return (MutationPayload$TextBlobRun) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$TextBlobRun parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$TextBlobRun) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
