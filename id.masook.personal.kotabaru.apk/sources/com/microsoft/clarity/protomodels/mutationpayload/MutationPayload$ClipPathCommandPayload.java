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

public final class MutationPayload$ClipPathCommandPayload extends C0656b0 implements H0 {
    public static final int ANTI_ALIAS_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final MutationPayload$ClipPathCommandPayload DEFAULT_INSTANCE;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile U0 PARSER = null;
    public static final int PATH_INDEX_FIELD_NUMBER = 3;
    private boolean antiAlias_;
    private int bitField0_;
    private int op_;
    private int pathIndex_;

    static {
        MutationPayload$ClipPathCommandPayload mutationPayload$ClipPathCommandPayload = new MutationPayload$ClipPathCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$ClipPathCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$ClipPathCommandPayload.class, mutationPayload$ClipPathCommandPayload);
    }

    private MutationPayload$ClipPathCommandPayload() {
    }

    private void clearAntiAlias() {
        this.bitField0_ &= -3;
        this.antiAlias_ = false;
    }

    private void clearOp() {
        this.bitField0_ &= -2;
        this.op_ = 0;
    }

    private void clearPathIndex() {
        this.bitField0_ &= -5;
        this.pathIndex_ = 0;
    }

    public static MutationPayload$ClipPathCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0777b newBuilder() {
        return (C0777b) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$ClipPathCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$ClipPathCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAntiAlias(boolean z9) {
        this.bitField0_ |= 2;
        this.antiAlias_ = z9;
    }

    /* access modifiers changed from: private */
    public void setOp(int i6) {
        this.bitField0_ |= 1;
        this.op_ = i6;
    }

    /* access modifiers changed from: private */
    public void setPathIndex(int i6) {
        this.bitField0_ |= 4;
        this.pathIndex_ = i6;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$ClipPathCommandPayload();
            case 2:
                return new C0777b();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003င\u0002", new Object[]{"bitField0_", "op_", "antiAlias_", "pathIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$ClipPathCommandPayload.class) {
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

    public boolean getAntiAlias() {
        return this.antiAlias_;
    }

    public int getOp() {
        return this.op_;
    }

    public int getPathIndex() {
        return this.pathIndex_;
    }

    public boolean hasAntiAlias() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasOp() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPathIndex() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public static C0777b newBuilder(MutationPayload$ClipPathCommandPayload mutationPayload$ClipPathCommandPayload) {
        return (C0777b) DEFAULT_INSTANCE.createBuilder(mutationPayload$ClipPathCommandPayload);
    }

    public static MutationPayload$ClipPathCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$ClipPathCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$ClipPathCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$ClipPathCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$ClipPathCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$ClipPathCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$ClipPathCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$ClipPathCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$ClipPathCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$ClipPathCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$ClipPathCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
