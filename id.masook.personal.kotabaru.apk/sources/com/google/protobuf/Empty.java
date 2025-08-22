package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Empty extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final Empty DEFAULT_INSTANCE;
    private static volatile U0 PARSER;

    static {
        Empty empty = new Empty();
        DEFAULT_INSTANCE = empty;
        C0656b0.registerDefaultInstance(Empty.class, empty);
    }

    private Empty() {
    }

    public static Empty getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static A newBuilder() {
        return (A) DEFAULT_INSTANCE.createBuilder();
    }

    public static Empty parseDelimitedFrom(InputStream inputStream) {
        return (Empty) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Empty parseFrom(ByteBuffer byteBuffer) {
        return (Empty) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
            case 3:
                return new Empty();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Empty.class) {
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

    public static A newBuilder(Empty empty) {
        return (A) DEFAULT_INSTANCE.createBuilder(empty);
    }

    public static Empty parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Empty) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Empty parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Empty) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Empty parseFrom(C0691o oVar) {
        return (Empty) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static Empty parseFrom(C0691o oVar, H h5) {
        return (Empty) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Empty parseFrom(byte[] bArr) {
        return (Empty) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Empty parseFrom(byte[] bArr, H h5) {
        return (Empty) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Empty parseFrom(InputStream inputStream) {
        return (Empty) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Empty parseFrom(InputStream inputStream, H h5) {
        return (Empty) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Empty parseFrom(C0700t tVar) {
        return (Empty) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Empty parseFrom(C0700t tVar, H h5) {
        return (Empty) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
