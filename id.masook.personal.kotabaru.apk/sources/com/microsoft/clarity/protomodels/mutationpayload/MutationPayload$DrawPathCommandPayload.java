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

public final class MutationPayload$DrawPathCommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$DrawPathCommandPayload DEFAULT_INSTANCE;
    public static final int PAINT_INDEX_FIELD_NUMBER = 2;
    private static volatile U0 PARSER = null;
    public static final int PATH_INDEX_FIELD_NUMBER = 1;
    private int bitField0_;
    private int paintIndex_;
    private int pathIndex_;

    static {
        MutationPayload$DrawPathCommandPayload mutationPayload$DrawPathCommandPayload = new MutationPayload$DrawPathCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$DrawPathCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$DrawPathCommandPayload.class, mutationPayload$DrawPathCommandPayload);
    }

    private MutationPayload$DrawPathCommandPayload() {
    }

    private void clearPaintIndex() {
        this.bitField0_ &= -3;
        this.paintIndex_ = 0;
    }

    private void clearPathIndex() {
        this.bitField0_ &= -2;
        this.pathIndex_ = 0;
    }

    public static MutationPayload$DrawPathCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static H newBuilder() {
        return (H) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DrawPathCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawPathCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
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
    public void setPathIndex(int i6) {
        this.bitField0_ |= 1;
        this.pathIndex_ = i6;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DrawPathCommandPayload();
            case 2:
                return new H();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"bitField0_", "pathIndex_", "paintIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DrawPathCommandPayload.class) {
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

    public int getPathIndex() {
        return this.pathIndex_;
    }

    public boolean hasPaintIndex() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPathIndex() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static H newBuilder(MutationPayload$DrawPathCommandPayload mutationPayload$DrawPathCommandPayload) {
        return (H) DEFAULT_INSTANCE.createBuilder(mutationPayload$DrawPathCommandPayload);
    }

    public static MutationPayload$DrawPathCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawPathCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DrawPathCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$DrawPathCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DrawPathCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DrawPathCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DrawPathCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawPathCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawPathCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DrawPathCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DrawPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
