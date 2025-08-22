package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class BytesValue extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final BytesValue DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private C0691o value_ = C0691o.f14519b;

    static {
        BytesValue bytesValue = new BytesValue();
        DEFAULT_INSTANCE = bytesValue;
        C0656b0.registerDefaultInstance(BytesValue.class, bytesValue);
    }

    private BytesValue() {
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static BytesValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0693p newBuilder() {
        return (C0693p) DEFAULT_INSTANCE.createBuilder();
    }

    public static BytesValue of(C0691o oVar) {
        C0693p newBuilder = newBuilder();
        newBuilder.copyOnWrite();
        ((BytesValue) newBuilder.instance).setValue(oVar);
        return (BytesValue) newBuilder.build();
    }

    public static BytesValue parseDelimitedFrom(InputStream inputStream) {
        return (BytesValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BytesValue parseFrom(ByteBuffer byteBuffer) {
        return (BytesValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setValue(C0691o oVar) {
        oVar.getClass();
        this.value_ = oVar;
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"value_"});
            case 3:
                return new BytesValue();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (BytesValue.class) {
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

    public C0691o getValue() {
        return this.value_;
    }

    public static C0693p newBuilder(BytesValue bytesValue) {
        return (C0693p) DEFAULT_INSTANCE.createBuilder(bytesValue);
    }

    public static BytesValue parseDelimitedFrom(InputStream inputStream, H h5) {
        return (BytesValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static BytesValue parseFrom(ByteBuffer byteBuffer, H h5) {
        return (BytesValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static BytesValue parseFrom(C0691o oVar) {
        return (BytesValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static BytesValue parseFrom(C0691o oVar, H h5) {
        return (BytesValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static BytesValue parseFrom(byte[] bArr) {
        return (BytesValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BytesValue parseFrom(byte[] bArr, H h5) {
        return (BytesValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static BytesValue parseFrom(InputStream inputStream) {
        return (BytesValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BytesValue parseFrom(InputStream inputStream, H h5) {
        return (BytesValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static BytesValue parseFrom(C0700t tVar) {
        return (BytesValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static BytesValue parseFrom(C0700t tVar, H h5) {
        return (BytesValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
