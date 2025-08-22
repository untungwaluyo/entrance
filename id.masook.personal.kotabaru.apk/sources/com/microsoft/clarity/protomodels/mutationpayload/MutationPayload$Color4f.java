package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MutationPayload$Color4f extends C0656b0 implements C0785f {
    public static final int A_FIELD_NUMBER = 4;
    public static final int B_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final MutationPayload$Color4f DEFAULT_INSTANCE;
    public static final int G_FIELD_NUMBER = 2;
    private static volatile U0 PARSER = null;
    public static final int R_FIELD_NUMBER = 1;
    private float a_;
    private float b_;
    private int bitField0_;
    private float g_;
    private float r_;

    static {
        MutationPayload$Color4f mutationPayload$Color4f = new MutationPayload$Color4f();
        DEFAULT_INSTANCE = mutationPayload$Color4f;
        C0656b0.registerDefaultInstance(MutationPayload$Color4f.class, mutationPayload$Color4f);
    }

    private MutationPayload$Color4f() {
    }

    private void clearA() {
        this.bitField0_ &= -9;
        this.a_ = 0.0f;
    }

    private void clearB() {
        this.bitField0_ &= -5;
        this.b_ = 0.0f;
    }

    private void clearG() {
        this.bitField0_ &= -3;
        this.g_ = 0.0f;
    }

    private void clearR() {
        this.bitField0_ &= -2;
        this.r_ = 0.0f;
    }

    public static MutationPayload$Color4f getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0783e newBuilder() {
        return (C0783e) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$Color4f parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$Color4f) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Color4f parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$Color4f) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setA(float f9) {
        this.bitField0_ |= 8;
        this.a_ = f9;
    }

    /* access modifiers changed from: private */
    public void setB(float f9) {
        this.bitField0_ |= 4;
        this.b_ = f9;
    }

    /* access modifiers changed from: private */
    public void setG(float f9) {
        this.bitField0_ |= 2;
        this.g_ = f9;
    }

    /* access modifiers changed from: private */
    public void setR(float f9) {
        this.bitField0_ |= 1;
        this.r_ = f9;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$Color4f();
            case 2:
                return new C0783e();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003", new Object[]{"bitField0_", "r_", "g_", "b_", "a_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$Color4f.class) {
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

    public float getA() {
        return this.a_;
    }

    public float getB() {
        return this.b_;
    }

    public float getG() {
        return this.g_;
    }

    public float getR() {
        return this.r_;
    }

    public boolean hasA() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasB() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasG() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasR() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static C0783e newBuilder(MutationPayload$Color4f mutationPayload$Color4f) {
        return (C0783e) DEFAULT_INSTANCE.createBuilder(mutationPayload$Color4f);
    }

    public static MutationPayload$Color4f parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Color4f) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Color4f parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$Color4f) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$Color4f parseFrom(C0691o oVar) {
        return (MutationPayload$Color4f) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$Color4f parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$Color4f) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$Color4f parseFrom(byte[] bArr) {
        return (MutationPayload$Color4f) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$Color4f parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$Color4f) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$Color4f parseFrom(InputStream inputStream) {
        return (MutationPayload$Color4f) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Color4f parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Color4f) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Color4f parseFrom(C0700t tVar) {
        return (MutationPayload$Color4f) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$Color4f parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$Color4f) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
