package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0661d;
import com.google.protobuf.C0665e0;
import com.google.protobuf.C0683k0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.H0;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$IntList extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$IntList DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private int valueMemoizedSerializedSize = -1;
    private C0683k0 value_ = C0656b0.emptyIntList();

    static {
        MutationPayload$IntList mutationPayload$IntList = new MutationPayload$IntList();
        DEFAULT_INSTANCE = mutationPayload$IntList;
        C0656b0.registerDefaultInstance(MutationPayload$IntList.class, mutationPayload$IntList);
    }

    private MutationPayload$IntList() {
    }

    /* access modifiers changed from: private */
    public void addAllValue(Iterable<? extends Integer> iterable) {
        ensureValueIsMutable();
        C0658c.addAll(iterable, this.value_);
    }

    private void addValue(int i6) {
        ensureValueIsMutable();
        ((C0665e0) this.value_).c(i6);
    }

    private void clearValue() {
        this.value_ = C0656b0.emptyIntList();
    }

    private void ensureValueIsMutable() {
        C0683k0 k0Var = this.value_;
        if (!((C0661d) k0Var).f14488a) {
            this.value_ = C0656b0.mutableCopy(k0Var);
        }
    }

    public static MutationPayload$IntList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0776a0 newBuilder() {
        return (C0776a0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$IntList parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$IntList) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$IntList parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$IntList) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setValue(int i6, int i9) {
        ensureValueIsMutable();
        ((C0665e0) this.value_).h(i6, i9);
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$IntList();
            case 2:
                return new C0776a0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001'", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$IntList.class) {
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
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public int getValue(int i6) {
        return ((C0665e0) this.value_).g(i6);
    }

    public int getValueCount() {
        return ((C0665e0) this.value_).size();
    }

    public List<Integer> getValueList() {
        return this.value_;
    }

    public static C0776a0 newBuilder(MutationPayload$IntList mutationPayload$IntList) {
        return (C0776a0) DEFAULT_INSTANCE.createBuilder(mutationPayload$IntList);
    }

    public static MutationPayload$IntList parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$IntList) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$IntList parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$IntList) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$IntList parseFrom(C0691o oVar) {
        return (MutationPayload$IntList) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$IntList parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$IntList) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$IntList parseFrom(byte[] bArr) {
        return (MutationPayload$IntList) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$IntList parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$IntList) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$IntList parseFrom(InputStream inputStream) {
        return (MutationPayload$IntList) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$IntList parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$IntList) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$IntList parseFrom(C0700t tVar) {
        return (MutationPayload$IntList) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$IntList parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$IntList) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
