package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Duration extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final Duration DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile U0 PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

    static {
        Duration duration = new Duration();
        DEFAULT_INSTANCE = duration;
        C0656b0.registerDefaultInstance(Duration.class, duration);
    }

    private Duration() {
    }

    /* access modifiers changed from: private */
    public void clearNanos() {
        this.nanos_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearSeconds() {
        this.seconds_ = 0;
    }

    public static Duration getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0712z newBuilder() {
        return (C0712z) DEFAULT_INSTANCE.createBuilder();
    }

    public static Duration parseDelimitedFrom(InputStream inputStream) {
        return (Duration) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Duration parseFrom(ByteBuffer byteBuffer) {
        return (Duration) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setNanos(int i6) {
        this.nanos_ = i6;
    }

    /* access modifiers changed from: private */
    public void setSeconds(long j) {
        this.seconds_ = j;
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
            case 3:
                return new Duration();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Duration.class) {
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

    public int getNanos() {
        return this.nanos_;
    }

    public long getSeconds() {
        return this.seconds_;
    }

    public static C0712z newBuilder(Duration duration) {
        return (C0712z) DEFAULT_INSTANCE.createBuilder(duration);
    }

    public static Duration parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Duration) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Duration parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Duration) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Duration parseFrom(C0691o oVar) {
        return (Duration) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static Duration parseFrom(C0691o oVar, H h5) {
        return (Duration) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Duration parseFrom(byte[] bArr) {
        return (Duration) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Duration parseFrom(byte[] bArr, H h5) {
        return (Duration) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Duration parseFrom(InputStream inputStream) {
        return (Duration) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Duration parseFrom(InputStream inputStream, H h5) {
        return (Duration) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Duration parseFrom(C0700t tVar) {
        return (Duration) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Duration parseFrom(C0700t tVar, H h5) {
        return (Duration) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
