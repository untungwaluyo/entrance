package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0661d;
import com.google.protobuf.C0680j0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.H0;
import com.google.protobuf.S;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$SetMatrix44CommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$SetMatrix44CommandPayload DEFAULT_INSTANCE;
    public static final int MATRIX_FIELD_NUMBER = 1;
    private static volatile U0 PARSER;
    private int matrixMemoizedSerializedSize = -1;
    private C0680j0 matrix_ = C0656b0.emptyFloatList();

    static {
        MutationPayload$SetMatrix44CommandPayload mutationPayload$SetMatrix44CommandPayload = new MutationPayload$SetMatrix44CommandPayload();
        DEFAULT_INSTANCE = mutationPayload$SetMatrix44CommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$SetMatrix44CommandPayload.class, mutationPayload$SetMatrix44CommandPayload);
    }

    private MutationPayload$SetMatrix44CommandPayload() {
    }

    /* access modifiers changed from: private */
    public void addAllMatrix(Iterable<? extends Float> iterable) {
        ensureMatrixIsMutable();
        C0658c.addAll(iterable, this.matrix_);
    }

    private void addMatrix(float f9) {
        ensureMatrixIsMutable();
        ((S) this.matrix_).c(f9);
    }

    private void clearMatrix() {
        this.matrix_ = C0656b0.emptyFloatList();
    }

    private void ensureMatrixIsMutable() {
        C0680j0 j0Var = this.matrix_;
        if (!((C0661d) j0Var).f14488a) {
            this.matrix_ = C0656b0.mutableCopy(j0Var);
        }
    }

    public static MutationPayload$SetMatrix44CommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static H0 newBuilder() {
        return (H0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$SetMatrix44CommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setMatrix(int i6, float f9) {
        ensureMatrixIsMutable();
        ((S) this.matrix_).h(i6, f9);
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$SetMatrix44CommandPayload();
            case 2:
                return new H0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001$", new Object[]{"matrix_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$SetMatrix44CommandPayload.class) {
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

    public float getMatrix(int i6) {
        return ((S) this.matrix_).g(i6);
    }

    public int getMatrixCount() {
        return ((S) this.matrix_).size();
    }

    public List<Float> getMatrixList() {
        return this.matrix_;
    }

    public static H0 newBuilder(MutationPayload$SetMatrix44CommandPayload mutationPayload$SetMatrix44CommandPayload) {
        return (H0) DEFAULT_INSTANCE.createBuilder(mutationPayload$SetMatrix44CommandPayload);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$SetMatrix44CommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$SetMatrix44CommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
