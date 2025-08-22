package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Int64Value extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final Int64Value DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;

    static {
        Int64Value int64Value = new Int64Value();
        DEFAULT_INSTANCE = int64Value;
        C0656b0.registerDefaultInstance(Int64Value.class, int64Value);
    }

    private Int64Value() {
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0;
    }

    public static Int64Value getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0662d0 newBuilder() {
        return (C0662d0) DEFAULT_INSTANCE.createBuilder();
    }

    public static Int64Value of(long j) {
        C0662d0 newBuilder = newBuilder();
        newBuilder.copyOnWrite();
        ((Int64Value) newBuilder.instance).setValue(j);
        return (Int64Value) newBuilder.build();
    }

    public static Int64Value parseDelimitedFrom(InputStream inputStream) {
        return (Int64Value) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Int64Value parseFrom(ByteBuffer byteBuffer) {
        return (Int64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setValue(long j) {
        this.value_ = j;
    }

    /* JADX WARNING: type inference failed for: r1v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (a0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002", new Object[]{"value_"});
            case 3:
                return new Int64Value();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Int64Value.class) {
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
            default:
                throw new UnsupportedOperationException();
        }
    }

    public long getValue() {
        return this.value_;
    }

    public static C0662d0 newBuilder(Int64Value int64Value) {
        return (C0662d0) DEFAULT_INSTANCE.createBuilder(int64Value);
    }

    public static Int64Value parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Int64Value) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Int64Value parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Int64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Int64Value parseFrom(C0691o oVar) {
        return (Int64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static Int64Value parseFrom(C0691o oVar, H h5) {
        return (Int64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Int64Value parseFrom(byte[] bArr) {
        return (Int64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Int64Value parseFrom(byte[] bArr, H h5) {
        return (Int64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Int64Value parseFrom(InputStream inputStream) {
        return (Int64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Int64Value parseFrom(InputStream inputStream, H h5) {
        return (Int64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Int64Value parseFrom(C0700t tVar) {
        return (Int64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Int64Value parseFrom(C0700t tVar, H h5) {
        return (Int64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
