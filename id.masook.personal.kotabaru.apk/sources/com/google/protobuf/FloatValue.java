package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class FloatValue extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final FloatValue DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private float value_;

    static {
        FloatValue floatValue = new FloatValue();
        DEFAULT_INSTANCE = floatValue;
        C0656b0.registerDefaultInstance(FloatValue.class, floatValue);
    }

    private FloatValue() {
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0.0f;
    }

    public static FloatValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static T newBuilder() {
        return (T) DEFAULT_INSTANCE.createBuilder();
    }

    public static FloatValue of(float f9) {
        T newBuilder = newBuilder();
        newBuilder.copyOnWrite();
        ((FloatValue) newBuilder.instance).setValue(f9);
        return (FloatValue) newBuilder.build();
    }

    public static FloatValue parseDelimitedFrom(InputStream inputStream) {
        return (FloatValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FloatValue parseFrom(ByteBuffer byteBuffer) {
        return (FloatValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setValue(float f9) {
        this.value_ = f9;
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001", new Object[]{"value_"});
            case 3:
                return new FloatValue();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (FloatValue.class) {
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

    public float getValue() {
        return this.value_;
    }

    public static T newBuilder(FloatValue floatValue) {
        return (T) DEFAULT_INSTANCE.createBuilder(floatValue);
    }

    public static FloatValue parseDelimitedFrom(InputStream inputStream, H h5) {
        return (FloatValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static FloatValue parseFrom(ByteBuffer byteBuffer, H h5) {
        return (FloatValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static FloatValue parseFrom(C0691o oVar) {
        return (FloatValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static FloatValue parseFrom(C0691o oVar, H h5) {
        return (FloatValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static FloatValue parseFrom(byte[] bArr) {
        return (FloatValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FloatValue parseFrom(byte[] bArr, H h5) {
        return (FloatValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static FloatValue parseFrom(InputStream inputStream) {
        return (FloatValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FloatValue parseFrom(InputStream inputStream, H h5) {
        return (FloatValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static FloatValue parseFrom(C0700t tVar) {
        return (FloatValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static FloatValue parseFrom(C0700t tVar, H h5) {
        return (FloatValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
