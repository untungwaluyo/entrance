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

public final class MutationPayload$DrawRRectCommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$DrawRRectCommandPayload DEFAULT_INSTANCE;
    public static final int PAINT_INDEX_FIELD_NUMBER = 2;
    private static volatile U0 PARSER = null;
    public static final int RRECT_FIELD_NUMBER = 1;
    private int bitField0_;
    private int paintIndex_;
    private MutationPayload$Rect rrect_;

    static {
        MutationPayload$DrawRRectCommandPayload mutationPayload$DrawRRectCommandPayload = new MutationPayload$DrawRRectCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$DrawRRectCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$DrawRRectCommandPayload.class, mutationPayload$DrawRRectCommandPayload);
    }

    private MutationPayload$DrawRRectCommandPayload() {
    }

    private void clearPaintIndex() {
        this.bitField0_ &= -3;
        this.paintIndex_ = 0;
    }

    private void clearRrect() {
        this.rrect_ = null;
        this.bitField0_ &= -2;
    }

    public static MutationPayload$DrawRRectCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeRrect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.rrect_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.rrect_ = mutationPayload$Rect;
        } else {
            this.rrect_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.rrect_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static J newBuilder() {
        return (J) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DrawRRectCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawRRectCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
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
    public void setRrect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.rrect_ = mutationPayload$Rect;
        this.bitField0_ |= 1;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DrawRRectCommandPayload();
            case 2:
                return new J();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001", new Object[]{"bitField0_", "rrect_", "paintIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DrawRRectCommandPayload.class) {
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

    public MutationPayload$Rect getRrect() {
        MutationPayload$Rect mutationPayload$Rect = this.rrect_;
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

    public boolean hasRrect() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static J newBuilder(MutationPayload$DrawRRectCommandPayload mutationPayload$DrawRRectCommandPayload) {
        return (J) DEFAULT_INSTANCE.createBuilder(mutationPayload$DrawRRectCommandPayload);
    }

    public static MutationPayload$DrawRRectCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawRRectCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DrawRRectCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$DrawRRectCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DrawRRectCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DrawRRectCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DrawRRectCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawRRectCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawRRectCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DrawRRectCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DrawRRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
