package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0661d;
import com.google.protobuf.C0671g0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.C0708x;
import com.google.protobuf.H;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$DoubleList extends C0656b0 implements C0820x {
    /* access modifiers changed from: private */
    public static final MutationPayload$DoubleList DEFAULT_INSTANCE;
    private static volatile U0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private int valueMemoizedSerializedSize = -1;
    private C0671g0 value_ = C0656b0.emptyDoubleList();

    static {
        MutationPayload$DoubleList mutationPayload$DoubleList = new MutationPayload$DoubleList();
        DEFAULT_INSTANCE = mutationPayload$DoubleList;
        C0656b0.registerDefaultInstance(MutationPayload$DoubleList.class, mutationPayload$DoubleList);
    }

    private MutationPayload$DoubleList() {
    }

    /* access modifiers changed from: private */
    public void addAllValue(Iterable<? extends Double> iterable) {
        ensureValueIsMutable();
        C0658c.addAll(iterable, this.value_);
    }

    private void addValue(double d9) {
        ensureValueIsMutable();
        ((C0708x) this.value_).c(d9);
    }

    private void clearValue() {
        this.value_ = C0656b0.emptyDoubleList();
    }

    private void ensureValueIsMutable() {
        C0671g0 g0Var = this.value_;
        if (!((C0661d) g0Var).f14488a) {
            this.value_ = C0656b0.mutableCopy(g0Var);
        }
    }

    public static MutationPayload$DoubleList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0818w newBuilder() {
        return (C0818w) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DoubleList parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DoubleList) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DoubleList parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DoubleList) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setValue(int i6, double d9) {
        ensureValueIsMutable();
        ((C0708x) this.value_).h(i6, d9);
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DoubleList();
            case 2:
                return new C0818w();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001#", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DoubleList.class) {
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

    public double getValue(int i6) {
        return ((C0708x) this.value_).g(i6);
    }

    public int getValueCount() {
        return ((C0708x) this.value_).size();
    }

    public List<Double> getValueList() {
        return this.value_;
    }

    public static C0818w newBuilder(MutationPayload$DoubleList mutationPayload$DoubleList) {
        return (C0818w) DEFAULT_INSTANCE.createBuilder(mutationPayload$DoubleList);
    }

    public static MutationPayload$DoubleList parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DoubleList) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DoubleList parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DoubleList) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DoubleList parseFrom(C0691o oVar) {
        return (MutationPayload$DoubleList) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$DoubleList parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DoubleList) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DoubleList parseFrom(byte[] bArr) {
        return (MutationPayload$DoubleList) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DoubleList parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DoubleList) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DoubleList parseFrom(InputStream inputStream) {
        return (MutationPayload$DoubleList) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DoubleList parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DoubleList) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DoubleList parseFrom(C0700t tVar) {
        return (MutationPayload$DoubleList) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DoubleList parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DoubleList) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
