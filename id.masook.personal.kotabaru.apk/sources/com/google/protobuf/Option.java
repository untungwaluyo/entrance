package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Option extends C0656b0 implements T0 {
    /* access modifiers changed from: private */
    public static final Option DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private Any value_;

    static {
        Option option = new Option();
        DEFAULT_INSTANCE = option;
        C0656b0.registerDefaultInstance(Option.class, option);
    }

    private Option() {
    }

    /* access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = null;
        this.bitField0_ &= -2;
    }

    public static Option getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeValue(Any any) {
        any.getClass();
        Any any2 = this.value_;
        if (any2 == null || any2 == Any.getDefaultInstance()) {
            this.value_ = any;
        } else {
            this.value_ = (Any) ((C0667f) Any.newBuilder(this.value_).mergeFrom(any)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static S0 newBuilder() {
        return (S0) DEFAULT_INSTANCE.createBuilder();
    }

    public static Option parseDelimitedFrom(InputStream inputStream) {
        return (Option) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Option parseFrom(ByteBuffer byteBuffer) {
        return (Option) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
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
    public void setValue(Any any) {
        any.getClass();
        this.value_ = any;
        this.bitField0_ |= 1;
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "value_"});
            case 3:
                return new Option();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Option.class) {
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

    public Any getValue() {
        Any any = this.value_;
        if (any == null) {
            return Any.getDefaultInstance();
        }
        return any;
    }

    public boolean hasValue() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static S0 newBuilder(Option option) {
        return (S0) DEFAULT_INSTANCE.createBuilder(option);
    }

    public static Option parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Option) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Option parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Option) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Option parseFrom(C0691o oVar) {
        return (Option) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static Option parseFrom(C0691o oVar, H h5) {
        return (Option) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Option parseFrom(byte[] bArr) {
        return (Option) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Option parseFrom(byte[] bArr, H h5) {
        return (Option) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Option parseFrom(InputStream inputStream) {
        return (Option) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Option parseFrom(InputStream inputStream, H h5) {
        return (Option) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Option parseFrom(C0700t tVar) {
        return (Option) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Option parseFrom(C0700t tVar, H h5) {
        return (Option) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
