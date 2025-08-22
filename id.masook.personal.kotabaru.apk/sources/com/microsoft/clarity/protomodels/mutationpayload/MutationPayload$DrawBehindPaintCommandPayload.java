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

public final class MutationPayload$DrawBehindPaintCommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$DrawBehindPaintCommandPayload DEFAULT_INSTANCE;
    public static final int PAINT_INDEX_FIELD_NUMBER = 1;
    private static volatile U0 PARSER;
    private int bitField0_;
    private int paintIndex_;

    static {
        MutationPayload$DrawBehindPaintCommandPayload mutationPayload$DrawBehindPaintCommandPayload = new MutationPayload$DrawBehindPaintCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$DrawBehindPaintCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$DrawBehindPaintCommandPayload.class, mutationPayload$DrawBehindPaintCommandPayload);
    }

    private MutationPayload$DrawBehindPaintCommandPayload() {
    }

    private void clearPaintIndex() {
        this.bitField0_ &= -2;
        this.paintIndex_ = 0;
    }

    public static MutationPayload$DrawBehindPaintCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0824z newBuilder() {
        return (C0824z) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setPaintIndex(int i6) {
        this.bitField0_ |= 1;
        this.paintIndex_ = i6;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DrawBehindPaintCommandPayload();
            case 2:
                return new C0824z();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"bitField0_", "paintIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DrawBehindPaintCommandPayload.class) {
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

    public boolean hasPaintIndex() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static C0824z newBuilder(MutationPayload$DrawBehindPaintCommandPayload mutationPayload$DrawBehindPaintCommandPayload) {
        return (C0824z) DEFAULT_INSTANCE.createBuilder(mutationPayload$DrawBehindPaintCommandPayload);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DrawBehindPaintCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DrawBehindPaintCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
