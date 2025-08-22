package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Any extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final Any DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String typeUrl_ = "";
    private C0691o value_ = C0691o.f14519b;

    static {
        Any any = new Any();
        DEFAULT_INSTANCE = any;
        C0656b0.registerDefaultInstance(Any.class, any);
    }

    private Any() {
    }

    /* access modifiers changed from: private */
    public void clearTypeUrl() {
        this.typeUrl_ = getDefaultInstance().getTypeUrl();
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static Any getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0667f newBuilder() {
        return (C0667f) DEFAULT_INSTANCE.createBuilder();
    }

    public static Any parseDelimitedFrom(InputStream inputStream) {
        return (Any) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Any parseFrom(ByteBuffer byteBuffer) {
        return (Any) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setTypeUrl(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setTypeUrlBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.typeUrl_ = oVar.m();
    }

    /* access modifiers changed from: private */
    public void setValue(C0691o oVar) {
        oVar.getClass();
        this.value_ = oVar;
    }

    /* JADX WARNING: type inference failed for: r2v15, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (a0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"typeUrl_", "value_"});
            case 3:
                return new Any();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Any.class) {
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

    public String getTypeUrl() {
        return this.typeUrl_;
    }

    public C0691o getTypeUrlBytes() {
        return C0691o.f(this.typeUrl_);
    }

    public C0691o getValue() {
        return this.value_;
    }

    public static C0667f newBuilder(Any any) {
        return (C0667f) DEFAULT_INSTANCE.createBuilder(any);
    }

    public static Any parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Any) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Any parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Any) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Any parseFrom(C0691o oVar) {
        return (Any) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static Any parseFrom(C0691o oVar, H h5) {
        return (Any) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Any parseFrom(byte[] bArr) {
        return (Any) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Any parseFrom(byte[] bArr, H h5) {
        return (Any) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Any parseFrom(InputStream inputStream) {
        return (Any) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Any parseFrom(InputStream inputStream, H h5) {
        return (Any) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Any parseFrom(C0700t tVar) {
        return (Any) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Any parseFrom(C0700t tVar, H h5) {
        return (Any) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
