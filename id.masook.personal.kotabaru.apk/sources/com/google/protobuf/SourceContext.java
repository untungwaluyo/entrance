package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public final class SourceContext extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final SourceContext DEFAULT_INSTANCE;
    public static final int FILE_NAME_FIELD_NUMBER = 1;
    private static volatile U0 PARSER;
    private String fileName_ = "";

    static {
        SourceContext sourceContext = new SourceContext();
        DEFAULT_INSTANCE = sourceContext;
        C0656b0.registerDefaultInstance(SourceContext.class, sourceContext);
    }

    private SourceContext() {
    }

    /* access modifiers changed from: private */
    public void clearFileName() {
        this.fileName_ = getDefaultInstance().getFileName();
    }

    public static SourceContext getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0669f1 newBuilder() {
        return (C0669f1) DEFAULT_INSTANCE.createBuilder();
    }

    public static SourceContext parseDelimitedFrom(InputStream inputStream) {
        return (SourceContext) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SourceContext parseFrom(ByteBuffer byteBuffer) {
        return (SourceContext) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setFileName(String str) {
        str.getClass();
        this.fileName_ = str;
    }

    /* access modifiers changed from: private */
    public void setFileNameBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.fileName_ = oVar.m();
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"fileName_"});
            case 3:
                return new SourceContext();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (SourceContext.class) {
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

    public String getFileName() {
        return this.fileName_;
    }

    public C0691o getFileNameBytes() {
        return C0691o.f(this.fileName_);
    }

    public static C0669f1 newBuilder(SourceContext sourceContext) {
        return (C0669f1) DEFAULT_INSTANCE.createBuilder(sourceContext);
    }

    public static SourceContext parseDelimitedFrom(InputStream inputStream, H h5) {
        return (SourceContext) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static SourceContext parseFrom(ByteBuffer byteBuffer, H h5) {
        return (SourceContext) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static SourceContext parseFrom(C0691o oVar) {
        return (SourceContext) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static SourceContext parseFrom(C0691o oVar, H h5) {
        return (SourceContext) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static SourceContext parseFrom(byte[] bArr) {
        return (SourceContext) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SourceContext parseFrom(byte[] bArr, H h5) {
        return (SourceContext) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static SourceContext parseFrom(InputStream inputStream) {
        return (SourceContext) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SourceContext parseFrom(InputStream inputStream, H h5) {
        return (SourceContext) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static SourceContext parseFrom(C0700t tVar) {
        return (SourceContext) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static SourceContext parseFrom(C0700t tVar, H h5) {
        return (SourceContext) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
