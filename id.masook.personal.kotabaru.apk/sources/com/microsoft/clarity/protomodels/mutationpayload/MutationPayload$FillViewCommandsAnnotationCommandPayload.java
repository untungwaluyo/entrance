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

public final class MutationPayload$FillViewCommandsAnnotationCommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$FillViewCommandsAnnotationCommandPayload DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile U0 PARSER;
    private int bitField0_;
    private int id_;

    static {
        MutationPayload$FillViewCommandsAnnotationCommandPayload mutationPayload$FillViewCommandsAnnotationCommandPayload = new MutationPayload$FillViewCommandsAnnotationCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$FillViewCommandsAnnotationCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$FillViewCommandsAnnotationCommandPayload.class, mutationPayload$FillViewCommandsAnnotationCommandPayload);
    }

    private MutationPayload$FillViewCommandsAnnotationCommandPayload() {
    }

    private void clearId() {
        this.bitField0_ &= -2;
        this.id_ = 0;
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static S newBuilder() {
        return (S) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setId(int i6) {
        this.bitField0_ |= 1;
        this.id_ = i6;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$FillViewCommandsAnnotationCommandPayload();
            case 2:
                return new S();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"bitField0_", "id_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$FillViewCommandsAnnotationCommandPayload.class) {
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

    public int getId() {
        return this.id_;
    }

    public boolean hasId() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static S newBuilder(MutationPayload$FillViewCommandsAnnotationCommandPayload mutationPayload$FillViewCommandsAnnotationCommandPayload) {
        return (S) DEFAULT_INSTANCE.createBuilder(mutationPayload$FillViewCommandsAnnotationCommandPayload);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$FillViewCommandsAnnotationCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$FillViewCommandsAnnotationCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
