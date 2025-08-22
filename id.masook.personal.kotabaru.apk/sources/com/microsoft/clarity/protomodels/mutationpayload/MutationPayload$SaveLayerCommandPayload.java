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

public final class MutationPayload$SaveLayerCommandPayload extends C0656b0 implements H0 {
    public static final int BOUNDS_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final MutationPayload$SaveLayerCommandPayload DEFAULT_INSTANCE;
    public static final int FLAGS_FIELD_NUMBER = 2;
    public static final int IMAGE_FILTER_PAINT_FIELD_NUMBER = 3;
    public static final int PAINT_INDEX_FIELD_NUMBER = 4;
    private static volatile U0 PARSER;
    private int bitField0_;
    private MutationPayload$Rect bounds_;
    private int flags_;
    private int imageFilterPaint_;
    private int paintIndex_;

    static {
        MutationPayload$SaveLayerCommandPayload mutationPayload$SaveLayerCommandPayload = new MutationPayload$SaveLayerCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$SaveLayerCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$SaveLayerCommandPayload.class, mutationPayload$SaveLayerCommandPayload);
    }

    private MutationPayload$SaveLayerCommandPayload() {
    }

    private void clearBounds() {
        this.bounds_ = null;
        this.bitField0_ &= -2;
    }

    private void clearFlags() {
        this.bitField0_ &= -3;
        this.flags_ = 0;
    }

    private void clearImageFilterPaint() {
        this.bitField0_ &= -5;
        this.imageFilterPaint_ = 0;
    }

    private void clearPaintIndex() {
        this.bitField0_ &= -9;
        this.paintIndex_ = 0;
    }

    public static MutationPayload$SaveLayerCommandPayload getDefaultInstance() {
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

    public static F0 newBuilder() {
        return (F0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$SaveLayerCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$SaveLayerCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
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

    /* access modifiers changed from: private */
    public void setFlags(int i6) {
        this.bitField0_ |= 2;
        this.flags_ = i6;
    }

    /* access modifiers changed from: private */
    public void setImageFilterPaint(int i6) {
        this.bitField0_ |= 4;
        this.imageFilterPaint_ = i6;
    }

    /* access modifiers changed from: private */
    public void setPaintIndex(int i6) {
        this.bitField0_ |= 8;
        this.paintIndex_ = i6;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$SaveLayerCommandPayload();
            case 2:
                return new F0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"bitField0_", "bounds_", "flags_", "imageFilterPaint_", "paintIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$SaveLayerCommandPayload.class) {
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

    public int getFlags() {
        return this.flags_;
    }

    public int getImageFilterPaint() {
        return this.imageFilterPaint_;
    }

    public int getPaintIndex() {
        return this.paintIndex_;
    }

    public boolean hasBounds() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasFlags() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasImageFilterPaint() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPaintIndex() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public static F0 newBuilder(MutationPayload$SaveLayerCommandPayload mutationPayload$SaveLayerCommandPayload) {
        return (F0) DEFAULT_INSTANCE.createBuilder(mutationPayload$SaveLayerCommandPayload);
    }

    public static MutationPayload$SaveLayerCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$SaveLayerCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$SaveLayerCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$SaveLayerCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$SaveLayerCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$SaveLayerCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$SaveLayerCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$SaveLayerCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$SaveLayerCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$SaveLayerCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$SaveLayerCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
