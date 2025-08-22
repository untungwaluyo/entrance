package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.H0;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MutationPayload$DrawImageLatticeCommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$DrawImageLatticeCommandPayload DEFAULT_INSTANCE;
    public static final int DST_FIELD_NUMBER = 2;
    public static final int FILTER_MODE_FIELD_NUMBER = 4;
    public static final int IMAGE_INDEX_FIELD_NUMBER = 3;
    public static final int LATTICE_FIELD_NUMBER = 1;
    public static final int MASKED_COLOR_FIELD_NUMBER = 7;
    public static final int MASKED_HEIGHT_FIELD_NUMBER = 6;
    public static final int MASKED_WIDTH_FIELD_NUMBER = 5;
    public static final int PAINT_INDEX_FIELD_NUMBER = 8;
    private static volatile U0 PARSER;
    private int bitField0_;
    private MutationPayload$Rect dst_;
    private double filterMode_;
    private int imageIndex_;
    private MutationPayload$Lattice lattice_;
    private MutationPayload$Color4f maskedColor_;
    private int maskedHeight_;
    private int maskedWidth_;
    private int paintIndex_;

    static {
        MutationPayload$DrawImageLatticeCommandPayload mutationPayload$DrawImageLatticeCommandPayload = new MutationPayload$DrawImageLatticeCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$DrawImageLatticeCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$DrawImageLatticeCommandPayload.class, mutationPayload$DrawImageLatticeCommandPayload);
    }

    private MutationPayload$DrawImageLatticeCommandPayload() {
    }

    private void clearDst() {
        this.dst_ = null;
        this.bitField0_ &= -3;
    }

    private void clearFilterMode() {
        this.bitField0_ &= -9;
        this.filterMode_ = 0.0d;
    }

    private void clearImageIndex() {
        this.bitField0_ &= -5;
        this.imageIndex_ = 0;
    }

    private void clearLattice() {
        this.lattice_ = null;
        this.bitField0_ &= -2;
    }

    private void clearMaskedColor() {
        this.maskedColor_ = null;
        this.bitField0_ &= -65;
    }

    private void clearMaskedHeight() {
        this.bitField0_ &= -33;
        this.maskedHeight_ = 0;
    }

    private void clearMaskedWidth() {
        this.bitField0_ &= -17;
        this.maskedWidth_ = 0;
    }

    private void clearPaintIndex() {
        this.bitField0_ &= -129;
        this.paintIndex_ = 0;
    }

    public static MutationPayload$DrawImageLatticeCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeDst(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.dst_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.dst_ = mutationPayload$Rect;
        } else {
            this.dst_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.dst_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    private void mergeLattice(MutationPayload$Lattice mutationPayload$Lattice) {
        mutationPayload$Lattice.getClass();
        MutationPayload$Lattice mutationPayload$Lattice2 = this.lattice_;
        if (mutationPayload$Lattice2 == null || mutationPayload$Lattice2 == MutationPayload$Lattice.getDefaultInstance()) {
            this.lattice_ = mutationPayload$Lattice;
        } else {
            this.lattice_ = (MutationPayload$Lattice) ((C0778b0) MutationPayload$Lattice.newBuilder(this.lattice_).mergeFrom(mutationPayload$Lattice)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    private void mergeMaskedColor(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        MutationPayload$Color4f mutationPayload$Color4f2 = this.maskedColor_;
        if (mutationPayload$Color4f2 == null || mutationPayload$Color4f2 == MutationPayload$Color4f.getDefaultInstance()) {
            this.maskedColor_ = mutationPayload$Color4f;
        } else {
            this.maskedColor_ = (MutationPayload$Color4f) ((C0783e) MutationPayload$Color4f.newBuilder(this.maskedColor_).mergeFrom(mutationPayload$Color4f)).buildPartial();
        }
        this.bitField0_ |= 64;
    }

    public static C newBuilder() {
        return (C) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setDst(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.dst_ = mutationPayload$Rect;
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void setFilterMode(double d9) {
        this.bitField0_ |= 8;
        this.filterMode_ = d9;
    }

    /* access modifiers changed from: private */
    public void setImageIndex(int i6) {
        this.bitField0_ |= 4;
        this.imageIndex_ = i6;
    }

    /* access modifiers changed from: private */
    public void setLattice(MutationPayload$Lattice mutationPayload$Lattice) {
        mutationPayload$Lattice.getClass();
        this.lattice_ = mutationPayload$Lattice;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setMaskedColor(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        this.maskedColor_ = mutationPayload$Color4f;
        this.bitField0_ |= 64;
    }

    /* access modifiers changed from: private */
    public void setMaskedHeight(int i6) {
        this.bitField0_ |= 32;
        this.maskedHeight_ = i6;
    }

    /* access modifiers changed from: private */
    public void setMaskedWidth(int i6) {
        this.bitField0_ |= 16;
        this.maskedWidth_ = i6;
    }

    /* access modifiers changed from: private */
    public void setPaintIndex(int i6) {
        this.bitField0_ |= 128;
        this.paintIndex_ = i6;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DrawImageLatticeCommandPayload();
            case 2:
                return new C();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004က\u0003\u0005င\u0004\u0006င\u0005\u0007ဉ\u0006\bင\u0007", new Object[]{"bitField0_", "lattice_", "dst_", "imageIndex_", "filterMode_", "maskedWidth_", "maskedHeight_", "maskedColor_", "paintIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DrawImageLatticeCommandPayload.class) {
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

    public int getImageIndex() {
        return this.imageIndex_;
    }

    public MutationPayload$Lattice getLattice() {
        MutationPayload$Lattice mutationPayload$Lattice = this.lattice_;
        if (mutationPayload$Lattice == null) {
            return MutationPayload$Lattice.getDefaultInstance();
        }
        return mutationPayload$Lattice;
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

    public int getPaintIndex() {
        return this.paintIndex_;
    }

    public boolean hasDst() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasFilterMode() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasImageIndex() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasLattice() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMaskedColor() {
        if ((this.bitField0_ & 64) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMaskedHeight() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMaskedWidth() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPaintIndex() {
        if ((this.bitField0_ & 128) != 0) {
            return true;
        }
        return false;
    }

    public static C newBuilder(MutationPayload$DrawImageLatticeCommandPayload mutationPayload$DrawImageLatticeCommandPayload) {
        return (C) DEFAULT_INSTANCE.createBuilder(mutationPayload$DrawImageLatticeCommandPayload);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DrawImageLatticeCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DrawImageLatticeCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
