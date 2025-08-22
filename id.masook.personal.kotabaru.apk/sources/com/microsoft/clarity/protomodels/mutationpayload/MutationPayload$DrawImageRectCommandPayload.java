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

public final class MutationPayload$DrawImageRectCommandPayload extends C0656b0 implements H0 {
    public static final int CONSTRAINT_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final MutationPayload$DrawImageRectCommandPayload DEFAULT_INSTANCE;
    public static final int DST_FIELD_NUMBER = 2;
    public static final int IMAGE_INDEX_FIELD_NUMBER = 4;
    public static final int MASKED_COLOR_FIELD_NUMBER = 8;
    public static final int MASKED_HEIGHT_FIELD_NUMBER = 7;
    public static final int MASKED_WIDTH_FIELD_NUMBER = 6;
    public static final int PAINT_INDEX_FIELD_NUMBER = 9;
    private static volatile U0 PARSER = null;
    public static final int SAMPLING_FIELD_NUMBER = 5;
    public static final int SRC_FIELD_NUMBER = 1;
    private int bitField0_;
    private int constraint_;
    private MutationPayload$Rect dst_;
    private int imageIndex_;
    private MutationPayload$Color4f maskedColor_;
    private int maskedHeight_;
    private int maskedWidth_;
    private int paintIndex_;
    private MutationPayload$Sampling sampling_;
    private MutationPayload$Rect src_;

    static {
        MutationPayload$DrawImageRectCommandPayload mutationPayload$DrawImageRectCommandPayload = new MutationPayload$DrawImageRectCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$DrawImageRectCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$DrawImageRectCommandPayload.class, mutationPayload$DrawImageRectCommandPayload);
    }

    private MutationPayload$DrawImageRectCommandPayload() {
    }

    private void clearConstraint() {
        this.bitField0_ &= -5;
        this.constraint_ = 0;
    }

    private void clearDst() {
        this.dst_ = null;
        this.bitField0_ &= -3;
    }

    private void clearImageIndex() {
        this.bitField0_ &= -9;
        this.imageIndex_ = 0;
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

    private void clearPaintIndex() {
        this.bitField0_ &= -257;
        this.paintIndex_ = 0;
    }

    private void clearSampling() {
        this.sampling_ = null;
        this.bitField0_ &= -17;
    }

    private void clearSrc() {
        this.src_ = null;
        this.bitField0_ &= -2;
    }

    public static MutationPayload$DrawImageRectCommandPayload getDefaultInstance() {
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
        this.bitField0_ |= 16;
    }

    private void mergeSrc(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.src_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.src_ = mutationPayload$Rect;
        } else {
            this.src_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.src_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static E newBuilder() {
        return (E) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DrawImageRectCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setConstraint(int i6) {
        this.bitField0_ |= 4;
        this.constraint_ = i6;
    }

    /* access modifiers changed from: private */
    public void setDst(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.dst_ = mutationPayload$Rect;
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void setImageIndex(int i6) {
        this.bitField0_ |= 8;
        this.imageIndex_ = i6;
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

    /* access modifiers changed from: private */
    public void setPaintIndex(int i6) {
        this.bitField0_ |= 256;
        this.paintIndex_ = i6;
    }

    /* access modifiers changed from: private */
    public void setSampling(MutationPayload$Sampling mutationPayload$Sampling) {
        mutationPayload$Sampling.getClass();
        this.sampling_ = mutationPayload$Sampling;
        this.bitField0_ |= 16;
    }

    /* access modifiers changed from: private */
    public void setSrc(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.src_ = mutationPayload$Rect;
        this.bitField0_ |= 1;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DrawImageRectCommandPayload();
            case 2:
                return new E();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005ဉ\u0004\u0006င\u0005\u0007င\u0006\bဉ\u0007\tင\b", new Object[]{"bitField0_", "src_", "dst_", "constraint_", "imageIndex_", "sampling_", "maskedWidth_", "maskedHeight_", "maskedColor_", "paintIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DrawImageRectCommandPayload.class) {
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

    public int getImageIndex() {
        return this.imageIndex_;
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

    public boolean hasConstraint() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasDst() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasImageIndex() {
        if ((this.bitField0_ & 8) != 0) {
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

    public boolean hasPaintIndex() {
        if ((this.bitField0_ & 256) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSampling() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSrc() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static E newBuilder(MutationPayload$DrawImageRectCommandPayload mutationPayload$DrawImageRectCommandPayload) {
        return (E) DEFAULT_INSTANCE.createBuilder(mutationPayload$DrawImageRectCommandPayload);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DrawImageRectCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DrawImageRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
