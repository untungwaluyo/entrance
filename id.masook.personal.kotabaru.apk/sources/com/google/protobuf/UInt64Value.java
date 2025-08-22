package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UInt64Value extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final UInt64Value DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;

    static {
        UInt64Value uInt64Value = new UInt64Value();
        DEFAULT_INSTANCE = uInt64Value;
        C0656b0.registerDefaultInstance(UInt64Value.class, uInt64Value);
    }

    private UInt64Value() {
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0;
    }

    public static UInt64Value getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static n1 newBuilder() {
        return (n1) DEFAULT_INSTANCE.createBuilder();
    }

    public static UInt64Value of(long j) {
        n1 newBuilder = newBuilder();
        newBuilder.copyOnWrite();
        ((UInt64Value) newBuilder.instance).setValue(j);
        return (UInt64Value) newBuilder.build();
    }

    public static UInt64Value parseDelimitedFrom(InputStream inputStream) {
        return (UInt64Value) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UInt64Value parseFrom(ByteBuffer byteBuffer) {
        return (UInt64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0003", new Object[]{"value_"});
            case 3:
                return new UInt64Value();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (UInt64Value.class) {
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

    public static n1 newBuilder(UInt64Value uInt64Value) {
        return (n1) DEFAULT_INSTANCE.createBuilder(uInt64Value);
    }

    public static UInt64Value parseDelimitedFrom(InputStream inputStream, H h5) {
        return (UInt64Value) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static UInt64Value parseFrom(ByteBuffer byteBuffer, H h5) {
        return (UInt64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static UInt64Value parseFrom(C0691o oVar) {
        return (UInt64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static UInt64Value parseFrom(C0691o oVar, H h5) {
        return (UInt64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static UInt64Value parseFrom(byte[] bArr) {
        return (UInt64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static UInt64Value parseFrom(byte[] bArr, H h5) {
        return (UInt64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static UInt64Value parseFrom(InputStream inputStream) {
        return (UInt64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UInt64Value parseFrom(InputStream inputStream, H h5) {
        return (UInt64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static UInt64Value parseFrom(C0700t tVar) {
        return (UInt64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static UInt64Value parseFrom(C0700t tVar, H h5) {
        return (UInt64Value) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
