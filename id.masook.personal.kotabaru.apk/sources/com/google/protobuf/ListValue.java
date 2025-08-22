package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class ListValue extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final ListValue DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private C0688m0 values_ = C0656b0.emptyProtobufList();

    static {
        ListValue listValue = new ListValue();
        DEFAULT_INSTANCE = listValue;
        C0656b0.registerDefaultInstance(ListValue.class, listValue);
    }

    private ListValue() {
    }

    /* access modifiers changed from: private */
    public void addAllValues(Iterable<? extends Value> iterable) {
        ensureValuesIsMutable();
        C0658c.addAll(iterable, this.values_);
    }

    /* access modifiers changed from: private */
    public void addValues(Value value) {
        value.getClass();
        ensureValuesIsMutable();
        this.values_.add(value);
    }

    /* access modifiers changed from: private */
    public void clearValues() {
        this.values_ = C0656b0.emptyProtobufList();
    }

    private void ensureValuesIsMutable() {
        C0688m0 m0Var = this.values_;
        if (!((C0661d) m0Var).f14488a) {
            this.values_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static ListValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0707w0 newBuilder() {
        return (C0707w0) DEFAULT_INSTANCE.createBuilder();
    }

    public static ListValue parseDelimitedFrom(InputStream inputStream) {
        return (ListValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListValue parseFrom(ByteBuffer byteBuffer) {
        return (ListValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeValues(int i6) {
        ensureValuesIsMutable();
        this.values_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void setValues(int i6, Value value) {
        value.getClass();
        ensureValuesIsMutable();
        this.values_.set(i6, value);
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", Value.class});
            case 3:
                return new ListValue();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (ListValue.class) {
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

    public Value getValues(int i6) {
        return (Value) this.values_.get(i6);
    }

    public int getValuesCount() {
        return this.values_.size();
    }

    public List<Value> getValuesList() {
        return this.values_;
    }

    public E1 getValuesOrBuilder(int i6) {
        return (E1) this.values_.get(i6);
    }

    public List<? extends E1> getValuesOrBuilderList() {
        return this.values_;
    }

    public static C0707w0 newBuilder(ListValue listValue) {
        return (C0707w0) DEFAULT_INSTANCE.createBuilder(listValue);
    }

    public static ListValue parseDelimitedFrom(InputStream inputStream, H h5) {
        return (ListValue) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static ListValue parseFrom(ByteBuffer byteBuffer, H h5) {
        return (ListValue) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static ListValue parseFrom(C0691o oVar) {
        return (ListValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    /* access modifiers changed from: private */
    public void addValues(int i6, Value value) {
        value.getClass();
        ensureValuesIsMutable();
        this.values_.add(i6, value);
    }

    public static ListValue parseFrom(C0691o oVar, H h5) {
        return (ListValue) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static ListValue parseFrom(byte[] bArr) {
        return (ListValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ListValue parseFrom(byte[] bArr, H h5) {
        return (ListValue) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static ListValue parseFrom(InputStream inputStream) {
        return (ListValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListValue parseFrom(InputStream inputStream, H h5) {
        return (ListValue) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static ListValue parseFrom(C0700t tVar) {
        return (ListValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static ListValue parseFrom(C0700t tVar, H h5) {
        return (ListValue) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
