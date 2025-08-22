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

public final class MutationPayload$DrawRectCommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$DrawRectCommandPayload DEFAULT_INSTANCE;
    public static final int PAINT_INDEX_FIELD_NUMBER = 2;
    private static volatile U0 PARSER = null;
    public static final int RECT_FIELD_NUMBER = 1;
    private int bitField0_;
    private int paintIndex_;
    private MutationPayload$Rect rect_;

    static {
        MutationPayload$DrawRectCommandPayload mutationPayload$DrawRectCommandPayload = new MutationPayload$DrawRectCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$DrawRectCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$DrawRectCommandPayload.class, mutationPayload$DrawRectCommandPayload);
    }

    private MutationPayload$DrawRectCommandPayload() {
    }

    private void clearPaintIndex() {
        this.bitField0_ &= -3;
        this.paintIndex_ = 0;
    }

    private void clearRect() {
        this.rect_ = null;
        this.bitField0_ &= -2;
    }

    public static MutationPayload$DrawRectCommandPayload getDefaultInstance() {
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

    public static K newBuilder() {
        return (K) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DrawRectCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawRectCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setPaintIndex(int i6) {
        this.bitField0_ |= 2;
        this.paintIndex_ = i6;
    }

    /* access modifiers changed from: private */
    public void setRect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.rect_ = mutationPayload$Rect;
        this.bitField0_ |= 1;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DrawRectCommandPayload();
            case 2:
                return new K();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001", new Object[]{"bitField0_", "rect_", "paintIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DrawRectCommandPayload.class) {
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

    public boolean hasPaintIndex() {
        if ((this.bitField0_ & 2) != 0) {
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

    public static K newBuilder(MutationPayload$DrawRectCommandPayload mutationPayload$DrawRectCommandPayload) {
        return (K) DEFAULT_INSTANCE.createBuilder(mutationPayload$DrawRectCommandPayload);
    }

    public static MutationPayload$DrawRectCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawRectCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DrawRectCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$DrawRectCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DrawRectCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DrawRectCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DrawRectCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawRectCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawRectCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DrawRectCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DrawRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
