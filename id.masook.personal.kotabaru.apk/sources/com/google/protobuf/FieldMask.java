package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class FieldMask extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final FieldMask DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int PATHS_FIELD_NUMBER = 1;
    private C0688m0 paths_ = C0656b0.emptyProtobufList();

    static {
        FieldMask fieldMask = new FieldMask();
        DEFAULT_INSTANCE = fieldMask;
        C0656b0.registerDefaultInstance(FieldMask.class, fieldMask);
    }

    private FieldMask() {
    }

    /* access modifiers changed from: private */
    public void addAllPaths(Iterable<String> iterable) {
        ensurePathsIsMutable();
        C0658c.addAll(iterable, this.paths_);
    }

    /* access modifiers changed from: private */
    public void addPaths(String str) {
        str.getClass();
        ensurePathsIsMutable();
        this.paths_.add(str);
    }

    /* access modifiers changed from: private */
    public void addPathsBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        ensurePathsIsMutable();
        this.paths_.add(oVar.m());
    }

    /* access modifiers changed from: private */
    public void clearPaths() {
        this.paths_ = C0656b0.emptyProtobufList();
    }

    private void ensurePathsIsMutable() {
        C0688m0 m0Var = this.paths_;
        if (!((C0661d) m0Var).f14488a) {
            this.paths_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static FieldMask getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static N newBuilder() {
        return (N) DEFAULT_INSTANCE.createBuilder();
    }

    public static FieldMask parseDelimitedFrom(InputStream inputStream) {
        return (FieldMask) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FieldMask parseFrom(ByteBuffer byteBuffer) {
        return (FieldMask) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setPaths(int i6, String str) {
        str.getClass();
        ensurePathsIsMutable();
        this.paths_.set(i6, str);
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"paths_"});
            case 3:
                return new FieldMask();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (FieldMask.class) {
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

    public String getPaths(int i6) {
        return (String) this.paths_.get(i6);
    }

    public C0691o getPathsBytes(int i6) {
        return C0691o.f((String) this.paths_.get(i6));
    }

    public int getPathsCount() {
        return this.paths_.size();
    }

    public List<String> getPathsList() {
        return this.paths_;
    }

    public static N newBuilder(FieldMask fieldMask) {
        return (N) DEFAULT_INSTANCE.createBuilder(fieldMask);
    }

    public static FieldMask parseDelimitedFrom(InputStream inputStream, H h5) {
        return (FieldMask) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static FieldMask parseFrom(ByteBuffer byteBuffer, H h5) {
        return (FieldMask) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static FieldMask parseFrom(C0691o oVar) {
        return (FieldMask) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static FieldMask parseFrom(C0691o oVar, H h5) {
        return (FieldMask) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static FieldMask parseFrom(byte[] bArr) {
        return (FieldMask) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FieldMask parseFrom(byte[] bArr, H h5) {
        return (FieldMask) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static FieldMask parseFrom(InputStream inputStream) {
        return (FieldMask) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FieldMask parseFrom(InputStream inputStream, H h5) {
        return (FieldMask) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static FieldMask parseFrom(C0700t tVar) {
        return (FieldMask) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static FieldMask parseFrom(C0700t tVar, H h5) {
        return (FieldMask) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
