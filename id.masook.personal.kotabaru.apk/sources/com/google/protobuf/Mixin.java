package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Mixin extends C0656b0 implements O0 {
    /* access modifiers changed from: private */
    public static final Mixin DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile U0 PARSER = null;
    public static final int ROOT_FIELD_NUMBER = 2;
    private String name_ = "";
    private String root_ = "";

    static {
        Mixin mixin = new Mixin();
        DEFAULT_INSTANCE = mixin;
        C0656b0.registerDefaultInstance(Mixin.class, mixin);
    }

    private Mixin() {
    }

    /* access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* access modifiers changed from: private */
    public void clearRoot() {
        this.root_ = getDefaultInstance().getRoot();
    }

    public static Mixin getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static N0 newBuilder() {
        return (N0) DEFAULT_INSTANCE.createBuilder();
    }

    public static Mixin parseDelimitedFrom(InputStream inputStream) {
        return (Mixin) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Mixin parseFrom(ByteBuffer byteBuffer) {
        return (Mixin) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void setNameBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.name_ = oVar.m();
    }

    /* access modifiers changed from: private */
    public void setRoot(String str) {
        str.getClass();
        this.root_ = str;
    }

    /* access modifiers changed from: private */
    public void setRootBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.root_ = oVar.m();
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"name_", "root_"});
            case 3:
                return new Mixin();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Mixin.class) {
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

    public String getName() {
        return this.name_;
    }

    public C0691o getNameBytes() {
        return C0691o.f(this.name_);
    }

    public String getRoot() {
        return this.root_;
    }

    public C0691o getRootBytes() {
        return C0691o.f(this.root_);
    }

    public static N0 newBuilder(Mixin mixin) {
        return (N0) DEFAULT_INSTANCE.createBuilder(mixin);
    }

    public static Mixin parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Mixin) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Mixin parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Mixin) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Mixin parseFrom(C0691o oVar) {
        return (Mixin) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static Mixin parseFrom(C0691o oVar, H h5) {
        return (Mixin) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Mixin parseFrom(byte[] bArr) {
        return (Mixin) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Mixin parseFrom(byte[] bArr, H h5) {
        return (Mixin) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Mixin parseFrom(InputStream inputStream) {
        return (Mixin) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Mixin parseFrom(InputStream inputStream, H h5) {
        return (Mixin) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Mixin parseFrom(C0700t tVar) {
        return (Mixin) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Mixin parseFrom(C0700t tVar, H h5) {
        return (Mixin) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
