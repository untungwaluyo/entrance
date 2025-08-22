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

public final class MutationPayload$DrawArcCommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$DrawArcCommandPayload DEFAULT_INSTANCE;
    public static final int PAINT_INDEX_FIELD_NUMBER = 5;
    private static volatile U0 PARSER = null;
    public static final int RECT_FIELD_NUMBER = 1;
    public static final int START_ANGLE_FIELD_NUMBER = 2;
    public static final int SWEEP_ANGLE_FIELD_NUMBER = 3;
    public static final int USE_CENTER_FIELD_NUMBER = 4;
    private int bitField0_;
    private int paintIndex_;
    private MutationPayload$Rect rect_;
    private float startAngle_;
    private float sweepAngle_;
    private boolean useCenter_;

    static {
        MutationPayload$DrawArcCommandPayload mutationPayload$DrawArcCommandPayload = new MutationPayload$DrawArcCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$DrawArcCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$DrawArcCommandPayload.class, mutationPayload$DrawArcCommandPayload);
    }

    private MutationPayload$DrawArcCommandPayload() {
    }

    private void clearPaintIndex() {
        this.bitField0_ &= -17;
        this.paintIndex_ = 0;
    }

    private void clearRect() {
        this.rect_ = null;
        this.bitField0_ &= -2;
    }

    private void clearStartAngle() {
        this.bitField0_ &= -3;
        this.startAngle_ = 0.0f;
    }

    private void clearSweepAngle() {
        this.bitField0_ &= -5;
        this.sweepAngle_ = 0.0f;
    }

    private void clearUseCenter() {
        this.bitField0_ &= -9;
        this.useCenter_ = false;
    }

    public static MutationPayload$DrawArcCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeRect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.rect_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.rect_ = mutationPayload$Rect;
        } else {
            this.rect_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.rect_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static C0822y newBuilder() {
        return (C0822y) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DrawArcCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawArcCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setPaintIndex(int i6) {
        this.bitField0_ |= 16;
        this.paintIndex_ = i6;
    }

    /* access modifiers changed from: private */
    public void setRect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.rect_ = mutationPayload$Rect;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setStartAngle(float f9) {
        this.bitField0_ |= 2;
        this.startAngle_ = f9;
    }

    /* access modifiers changed from: private */
    public void setSweepAngle(float f9) {
        this.bitField0_ |= 4;
        this.sweepAngle_ = f9;
    }

    /* access modifiers changed from: private */
    public void setUseCenter(boolean z9) {
        this.bitField0_ |= 8;
        this.useCenter_ = z9;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DrawArcCommandPayload();
            case 2:
                return new C0822y();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"bitField0_", "rect_", "startAngle_", "sweepAngle_", "useCenter_", "paintIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DrawArcCommandPayload.class) {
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

    public int getPaintIndex() {
        return this.paintIndex_;
    }

    public MutationPayload$Rect getRect() {
        MutationPayload$Rect mutationPayload$Rect = this.rect_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public float getStartAngle() {
        return this.startAngle_;
    }

    public float getSweepAngle() {
        return this.sweepAngle_;
    }

    public boolean getUseCenter() {
        return this.useCenter_;
    }

    public boolean hasPaintIndex() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasRect() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasStartAngle() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSweepAngle() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasUseCenter() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public static C0822y newBuilder(MutationPayload$DrawArcCommandPayload mutationPayload$DrawArcCommandPayload) {
        return (C0822y) DEFAULT_INSTANCE.createBuilder(mutationPayload$DrawArcCommandPayload);
    }

    public static MutationPayload$DrawArcCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawArcCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DrawArcCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$DrawArcCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DrawArcCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DrawArcCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DrawArcCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawArcCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawArcCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DrawArcCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DrawArcCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
