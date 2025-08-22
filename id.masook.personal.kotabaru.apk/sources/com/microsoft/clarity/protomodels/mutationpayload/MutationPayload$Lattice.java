package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0661d;
import com.google.protobuf.C0665e0;
import com.google.protobuf.C0671g0;
import com.google.protobuf.C0683k0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.C0708x;
import com.google.protobuf.H;
import com.google.protobuf.H0;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$Lattice extends C0656b0 implements H0 {
    public static final int BOUNDS_FIELD_NUMBER = 1;
    public static final int COLORS_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final MutationPayload$Lattice DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int RECT_TYPE_FIELD_NUMBER = 3;
    public static final int X_DIVS_FIELD_NUMBER = 4;
    public static final int Y_DIVS_FIELD_NUMBER = 5;
    private int bitField0_;
    private MutationPayload$Rect bounds_;
    private int colorsMemoizedSerializedSize = -1;
    private C0671g0 colors_ = C0656b0.emptyDoubleList();
    private int rectTypeMemoizedSerializedSize = -1;
    private C0683k0 rectType_ = C0656b0.emptyIntList();
    private int xDivsMemoizedSerializedSize = -1;
    private C0683k0 xDivs_ = C0656b0.emptyIntList();
    private int yDivsMemoizedSerializedSize = -1;
    private C0683k0 yDivs_ = C0656b0.emptyIntList();

    static {
        MutationPayload$Lattice mutationPayload$Lattice = new MutationPayload$Lattice();
        DEFAULT_INSTANCE = mutationPayload$Lattice;
        C0656b0.registerDefaultInstance(MutationPayload$Lattice.class, mutationPayload$Lattice);
    }

    private MutationPayload$Lattice() {
    }

    /* access modifiers changed from: private */
    public void addAllColors(Iterable<? extends Double> iterable) {
        ensureColorsIsMutable();
        C0658c.addAll(iterable, this.colors_);
    }

    /* access modifiers changed from: private */
    public void addAllRectType(Iterable<? extends Integer> iterable) {
        ensureRectTypeIsMutable();
        C0658c.addAll(iterable, this.rectType_);
    }

    /* access modifiers changed from: private */
    public void addAllXDivs(Iterable<? extends Integer> iterable) {
        ensureXDivsIsMutable();
        C0658c.addAll(iterable, this.xDivs_);
    }

    /* access modifiers changed from: private */
    public void addAllYDivs(Iterable<? extends Integer> iterable) {
        ensureYDivsIsMutable();
        C0658c.addAll(iterable, this.yDivs_);
    }

    private void addColors(double d9) {
        ensureColorsIsMutable();
        ((C0708x) this.colors_).c(d9);
    }

    private void addRectType(int i6) {
        ensureRectTypeIsMutable();
        ((C0665e0) this.rectType_).c(i6);
    }

    private void addXDivs(int i6) {
        ensureXDivsIsMutable();
        ((C0665e0) this.xDivs_).c(i6);
    }

    private void addYDivs(int i6) {
        ensureYDivsIsMutable();
        ((C0665e0) this.yDivs_).c(i6);
    }

    private void clearBounds() {
        this.bounds_ = null;
        this.bitField0_ &= -2;
    }

    private void clearColors() {
        this.colors_ = C0656b0.emptyDoubleList();
    }

    private void clearRectType() {
        this.rectType_ = C0656b0.emptyIntList();
    }

    private void clearXDivs() {
        this.xDivs_ = C0656b0.emptyIntList();
    }

    private void clearYDivs() {
        this.yDivs_ = C0656b0.emptyIntList();
    }

    private void ensureColorsIsMutable() {
        C0671g0 g0Var = this.colors_;
        if (!((C0661d) g0Var).f14488a) {
            this.colors_ = C0656b0.mutableCopy(g0Var);
        }
    }

    private void ensureRectTypeIsMutable() {
        C0683k0 k0Var = this.rectType_;
        if (!((C0661d) k0Var).f14488a) {
            this.rectType_ = C0656b0.mutableCopy(k0Var);
        }
    }

    private void ensureXDivsIsMutable() {
        C0683k0 k0Var = this.xDivs_;
        if (!((C0661d) k0Var).f14488a) {
            this.xDivs_ = C0656b0.mutableCopy(k0Var);
        }
    }

    private void ensureYDivsIsMutable() {
        C0683k0 k0Var = this.yDivs_;
        if (!((C0661d) k0Var).f14488a) {
            this.yDivs_ = C0656b0.mutableCopy(k0Var);
        }
    }

    public static MutationPayload$Lattice getDefaultInstance() {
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
        this.bitField0_ |= 1;
    }

    public static C0778b0 newBuilder() {
        return (C0778b0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$Lattice parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$Lattice) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Lattice parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$Lattice) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setBounds(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.bounds_ = mutationPayload$Rect;
        this.bitField0_ |= 1;
    }

    private void setColors(int i6, double d9) {
        ensureColorsIsMutable();
        ((C0708x) this.colors_).h(i6, d9);
    }

    private void setRectType(int i6, int i9) {
        ensureRectTypeIsMutable();
        ((C0665e0) this.rectType_).h(i6, i9);
    }

    private void setXDivs(int i6, int i9) {
        ensureXDivsIsMutable();
        ((C0665e0) this.xDivs_).h(i6, i9);
    }

    private void setYDivs(int i6, int i9) {
        ensureYDivsIsMutable();
        ((C0665e0) this.yDivs_).h(i6, i9);
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$Lattice();
            case 2:
                return new C0778b0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001ဉ\u0000\u0002#\u0003'\u0004'\u0005'", new Object[]{"bitField0_", "bounds_", "colors_", "rectType_", "xDivs_", "yDivs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$Lattice.class) {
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

    public MutationPayload$Rect getBounds() {
        MutationPayload$Rect mutationPayload$Rect = this.bounds_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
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

    public int getRectType(int i6) {
        return ((C0665e0) this.rectType_).g(i6);
    }

    public int getRectTypeCount() {
        return ((C0665e0) this.rectType_).size();
    }

    public List<Integer> getRectTypeList() {
        return this.rectType_;
    }

    public int getXDivs(int i6) {
        return ((C0665e0) this.xDivs_).g(i6);
    }

    public int getXDivsCount() {
        return ((C0665e0) this.xDivs_).size();
    }

    public List<Integer> getXDivsList() {
        return this.xDivs_;
    }

    public int getYDivs(int i6) {
        return ((C0665e0) this.yDivs_).g(i6);
    }

    public int getYDivsCount() {
        return ((C0665e0) this.yDivs_).size();
    }

    public List<Integer> getYDivsList() {
        return this.yDivs_;
    }

    public boolean hasBounds() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static C0778b0 newBuilder(MutationPayload$Lattice mutationPayload$Lattice) {
        return (C0778b0) DEFAULT_INSTANCE.createBuilder(mutationPayload$Lattice);
    }

    public static MutationPayload$Lattice parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Lattice) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Lattice parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$Lattice) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$Lattice parseFrom(C0691o oVar) {
        return (MutationPayload$Lattice) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$Lattice parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$Lattice) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$Lattice parseFrom(byte[] bArr) {
        return (MutationPayload$Lattice) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$Lattice parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$Lattice) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$Lattice parseFrom(InputStream inputStream) {
        return (MutationPayload$Lattice) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Lattice parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Lattice) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Lattice parseFrom(C0700t tVar) {
        return (MutationPayload$Lattice) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$Lattice parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$Lattice) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
