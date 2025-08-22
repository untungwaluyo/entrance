package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UInt32Value extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final UInt32Value DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private int value_;

    static {
        UInt32Value uInt32Value = new UInt32Value();
        DEFAULT_INSTANCE = uInt32Value;
        C0656b0.registerDefaultInstance(UInt32Value.class, uInt32Value);
    }

    private UInt32Value() {
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0;
    }

    public static UInt32Value getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static m1 newBuilder() {
        return (m1) DEFAULT_INSTANCE.createBuilder();
    }

    public static UInt32Value of(int i6) {
        m1 newBuilder = newBuilder();
        newBuilder.copyOnWrite();
        ((UInt32Value) newBuilder.instance).setValue(i6);
        return (UInt32Value) newBuilder.build();
    }

    public static UInt32Value parseDelimitedFrom(InputStream inputStream) {
        return (UInt32Value) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UInt32Value parseFrom(ByteBuffer byteBuffer) {
        return (UInt32Value) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setValue(int i6) {
        this.value_ = i6;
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"value_"});
            case 3:
                return new UInt32Value();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (UInt32Value.class) {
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

    public int getValue() {
        return this.value_;
    }

    public static m1 newBuilder(UInt32Value uInt32Value) {
        return (m1) DEFAULT_INSTANCE.createBuilder(uInt32Value);
    }

    public static UInt32Value parseDelimitedFrom(InputStream inputStream, H h5) {
        return (UInt32Value) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static UInt32Value parseFrom(ByteBuffer byteBuffer, H h5) {
        return (UInt32Value) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static UInt32Value parseFrom(C0691o oVar) {
        return (UInt32Value) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static UInt32Value parseFrom(C0691o oVar, H h5) {
        return (UInt32Value) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static UInt32Value parseFrom(byte[] bArr) {
        return (UInt32Value) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static UInt32Value parseFrom(byte[] bArr, H h5) {
        return (UInt32Value) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static UInt32Value parseFrom(InputStream inputStream) {
        return (UInt32Value) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UInt32Value parseFrom(InputStream inputStream, H h5) {
        return (UInt32Value) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static UInt32Value parseFrom(C0700t tVar) {
        return (UInt32Value) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static UInt32Value parseFrom(C0700t tVar, H h5) {
        return (UInt32Value) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
