package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

public final class Struct extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final Struct DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile U0 PARSER;
    private B0 fields_ = B0.f14345b;

    static {
        Struct struct = new Struct();
        DEFAULT_INSTANCE = struct;
        C0656b0.registerDefaultInstance(Struct.class, struct);
    }

    private Struct() {
    }

    public static Struct getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public Map<String, Value> getMutableFieldsMap() {
        return internalGetMutableFields();
    }

    private B0 internalGetFields() {
        return this.fields_;
    }

    private B0 internalGetMutableFields() {
        B0 b02 = this.fields_;
        if (!b02.f14346a) {
            this.fields_ = b02.c();
        }
        return this.fields_;
    }

    public static C0675h1 newBuilder() {
        return (C0675h1) DEFAULT_INSTANCE.createBuilder();
    }

    public static Struct parseDelimitedFrom(InputStream inputStream) {
        return (Struct) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Struct parseFrom(ByteBuffer byteBuffer) {
        return (Struct) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public boolean containsFields(String str) {
        str.getClass();
        return internalGetFields().containsKey(str);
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", C0678i1.f14503a});
            case 3:
                return new Struct();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Struct.class) {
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

    @Deprecated
    public Map<String, Value> getFields() {
        return getFieldsMap();
    }

    public int getFieldsCount() {
        return internalGetFields().size();
    }

    public Map<String, Value> getFieldsMap() {
        return Collections.unmodifiableMap(internalGetFields());
    }

    public Value getFieldsOrDefault(String str, Value value) {
        str.getClass();
        B0 internalGetFields = internalGetFields();
        if (internalGetFields.containsKey(str)) {
            return (Value) internalGetFields.get(str);
        }
        return value;
    }

    public Value getFieldsOrThrow(String str) {
        str.getClass();
        B0 internalGetFields = internalGetFields();
        if (internalGetFields.containsKey(str)) {
            return (Value) internalGetFields.get(str);
        }
        throw new IllegalArgumentException();
    }

    public static C0675h1 newBuilder(Struct struct) {
        return (C0675h1) DEFAULT_INSTANCE.createBuilder(struct);
    }

    public static Struct parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Struct) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Struct parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Struct) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Struct parseFrom(C0691o oVar) {
        return (Struct) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static Struct parseFrom(C0691o oVar, H h5) {
        return (Struct) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Struct parseFrom(byte[] bArr) {
        return (Struct) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Struct parseFrom(byte[] bArr, H h5) {
        return (Struct) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Struct parseFrom(InputStream inputStream) {
        return (Struct) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Struct parseFrom(InputStream inputStream, H h5) {
        return (Struct) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Struct parseFrom(C0700t tVar) {
        return (Struct) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Struct parseFrom(C0700t tVar, H h5) {
        return (Struct) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
