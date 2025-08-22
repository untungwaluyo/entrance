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

public final class MutationPayload$TranslateCommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$TranslateCommandPayload DEFAULT_INSTANCE;
    public static final int LEFT_FIELD_NUMBER = 1;
    private static volatile U0 PARSER = null;
    public static final int TOP_FIELD_NUMBER = 2;
    private int bitField0_;
    private float left_;
    private float top_;

    static {
        MutationPayload$TranslateCommandPayload mutationPayload$TranslateCommandPayload = new MutationPayload$TranslateCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$TranslateCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$TranslateCommandPayload.class, mutationPayload$TranslateCommandPayload);
    }

    private MutationPayload$TranslateCommandPayload() {
    }

    private void clearLeft() {
        this.bitField0_ &= -2;
        this.left_ = 0.0f;
    }

    private void clearTop() {
        this.bitField0_ &= -3;
        this.top_ = 0.0f;
    }

    public static MutationPayload$TranslateCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Q0 newBuilder() {
        return (Q0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$TranslateCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$TranslateCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setLeft(float f9) {
        this.bitField0_ |= 1;
        this.left_ = f9;
    }

    /* access modifiers changed from: private */
    public void setTop(float f9) {
        this.bitField0_ |= 2;
        this.top_ = f9;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$TranslateCommandPayload();
            case 2:
                return new Q0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001", new Object[]{"bitField0_", "left_", "top_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$TranslateCommandPayload.class) {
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

    public float getLeft() {
        return this.left_;
    }

    public float getTop() {
        return this.top_;
    }

    public boolean hasLeft() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasTop() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public static Q0 newBuilder(MutationPayload$TranslateCommandPayload mutationPayload$TranslateCommandPayload) {
        return (Q0) DEFAULT_INSTANCE.createBuilder(mutationPayload$TranslateCommandPayload);
    }

    public static MutationPayload$TranslateCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$TranslateCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$TranslateCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$TranslateCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$TranslateCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$TranslateCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$TranslateCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$TranslateCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$TranslateCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$TranslateCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$TranslateCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
