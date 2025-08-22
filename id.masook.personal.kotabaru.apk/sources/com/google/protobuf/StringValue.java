package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class StringValue extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final StringValue DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private String value_ = "";

    static {
        StringValue stringValue = new StringValue();
        DEFAULT_INSTANCE = stringValue;
        C0656b0.registerDefaultInstance(StringValue.class, stringValue);
    }

    private StringValue() {
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static StringValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0672g1 newBuilder() {
        return (C0672g1) DEFAULT_INSTANCE.createBuilder();
    }

    public static StringValue of(String str) {
        C0672g1 newBuilder = newBuilder();
        newBuilder.copyOnWrite();
        ((StringValue) newBuilder.instance).setValue(str);
        return (StringValue) newBuilder.build();
    }

    public static StringValue parseDelimitedFrom(InputStream inputStream) {
        return (StringValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StringValue parseFrom(ByteBuffer byteBuffer) {
        return (StringValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setValue(String str) {
        str.getClass();
        this.value_ = str;
    }

    /* access modifiers changed from: private */
    public void setValueBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.value_ = oVar.m();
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"value_"});
            case 3:
                return new StringValue();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (StringValue.class) {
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

    public String getValue() {
        return this.value_;
    }

    public C0691o getValueBytes() {
        return C0691o.f(this.value_);
    }

    public static C0672g1 newBuilder(StringValue stringValue) {
        return (C0672g1) DEFAULT_INSTANCE.createBuilder(stringValue);
    }

    public static StringValue parseDelimitedFrom(InputStream inputStream, H h5) {
        return (StringValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static StringValue parseFrom(ByteBuffer byteBuffer, H h5) {
        return (StringValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static StringValue parseFrom(C0691o oVar) {
        return (StringValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static StringValue parseFrom(C0691o oVar, H h5) {
        return (StringValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static StringValue parseFrom(byte[] bArr) {
        return (StringValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static StringValue parseFrom(byte[] bArr, H h5) {
        return (StringValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static StringValue parseFrom(InputStream inputStream) {
        return (StringValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StringValue parseFrom(InputStream inputStream, H h5) {
        return (StringValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static StringValue parseFrom(C0700t tVar) {
        return (StringValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static StringValue parseFrom(C0700t tVar, H h5) {
        return (StringValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
