package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class BoolValue extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final BoolValue DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private boolean value_;

    static {
        BoolValue boolValue = new BoolValue();
        DEFAULT_INSTANCE = boolValue;
        C0656b0.registerDefaultInstance(BoolValue.class, boolValue);
    }

    private BoolValue() {
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = false;
    }

    public static BoolValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0679j newBuilder() {
        return (C0679j) DEFAULT_INSTANCE.createBuilder();
    }

    public static BoolValue of(boolean z9) {
        C0679j newBuilder = newBuilder();
        newBuilder.copyOnWrite();
        ((BoolValue) newBuilder.instance).setValue(z9);
        return (BoolValue) newBuilder.build();
    }

    public static BoolValue parseDelimitedFrom(InputStream inputStream) {
        return (BoolValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BoolValue parseFrom(ByteBuffer byteBuffer) {
        return (BoolValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setValue(boolean z9) {
        this.value_ = z9;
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"value_"});
            case 3:
                return new BoolValue();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (BoolValue.class) {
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

    public boolean getValue() {
        return this.value_;
    }

    public static C0679j newBuilder(BoolValue boolValue) {
        return (C0679j) DEFAULT_INSTANCE.createBuilder(boolValue);
    }

    public static BoolValue parseDelimitedFrom(InputStream inputStream, H h5) {
        return (BoolValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static BoolValue parseFrom(ByteBuffer byteBuffer, H h5) {
        return (BoolValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static BoolValue parseFrom(C0691o oVar) {
        return (BoolValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static BoolValue parseFrom(C0691o oVar, H h5) {
        return (BoolValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static BoolValue parseFrom(byte[] bArr) {
        return (BoolValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BoolValue parseFrom(byte[] bArr, H h5) {
        return (BoolValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static BoolValue parseFrom(InputStream inputStream) {
        return (BoolValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BoolValue parseFrom(InputStream inputStream, H h5) {
        return (BoolValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static BoolValue parseFrom(C0700t tVar) {
        return (BoolValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static BoolValue parseFrom(C0700t tVar, H h5) {
        return (BoolValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
