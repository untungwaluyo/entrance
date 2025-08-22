package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DoubleValue extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final DoubleValue DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private double value_;

    static {
        DoubleValue doubleValue = new DoubleValue();
        DEFAULT_INSTANCE = doubleValue;
        C0656b0.registerDefaultInstance(DoubleValue.class, doubleValue);
    }

    private DoubleValue() {
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0.0d;
    }

    public static DoubleValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0710y newBuilder() {
        return (C0710y) DEFAULT_INSTANCE.createBuilder();
    }

    public static DoubleValue of(double d9) {
        C0710y newBuilder = newBuilder();
        newBuilder.copyOnWrite();
        ((DoubleValue) newBuilder.instance).setValue(d9);
        return (DoubleValue) newBuilder.build();
    }

    public static DoubleValue parseDelimitedFrom(InputStream inputStream) {
        return (DoubleValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DoubleValue parseFrom(ByteBuffer byteBuffer) {
        return (DoubleValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setValue(double d9) {
        this.value_ = d9;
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000", new Object[]{"value_"});
            case 3:
                return new DoubleValue();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (DoubleValue.class) {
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

    public double getValue() {
        return this.value_;
    }

    public static C0710y newBuilder(DoubleValue doubleValue) {
        return (C0710y) DEFAULT_INSTANCE.createBuilder(doubleValue);
    }

    public static DoubleValue parseDelimitedFrom(InputStream inputStream, H h5) {
        return (DoubleValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static DoubleValue parseFrom(ByteBuffer byteBuffer, H h5) {
        return (DoubleValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static DoubleValue parseFrom(C0691o oVar) {
        return (DoubleValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static DoubleValue parseFrom(C0691o oVar, H h5) {
        return (DoubleValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static DoubleValue parseFrom(byte[] bArr) {
        return (DoubleValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DoubleValue parseFrom(byte[] bArr, H h5) {
        return (DoubleValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static DoubleValue parseFrom(InputStream inputStream) {
        return (DoubleValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DoubleValue parseFrom(InputStream inputStream, H h5) {
        return (DoubleValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static DoubleValue parseFrom(C0700t tVar) {
        return (DoubleValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static DoubleValue parseFrom(C0700t tVar, H h5) {
        return (DoubleValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
