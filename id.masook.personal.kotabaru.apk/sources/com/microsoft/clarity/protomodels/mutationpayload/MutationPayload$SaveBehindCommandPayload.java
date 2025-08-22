package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.H0;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MutationPayload$SaveBehindCommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$SaveBehindCommandPayload DEFAULT_INSTANCE;
    public static final int FLAGS_FIELD_NUMBER = 1;
    private static volatile U0 PARSER = null;
    public static final int SUBSET_FIELD_NUMBER = 2;
    private int bitField0_;
    private int flags_;
    private MutationPayload$Rect subset_;

    static {
        MutationPayload$SaveBehindCommandPayload mutationPayload$SaveBehindCommandPayload = new MutationPayload$SaveBehindCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$SaveBehindCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$SaveBehindCommandPayload.class, mutationPayload$SaveBehindCommandPayload);
    }

    private MutationPayload$SaveBehindCommandPayload() {
    }

    private void clearFlags() {
        this.bitField0_ &= -2;
        this.flags_ = 0;
    }

    private void clearSubset() {
        this.subset_ = null;
        this.bitField0_ &= -3;
    }

    public static MutationPayload$SaveBehindCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeSubset(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.subset_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.subset_ = mutationPayload$Rect;
        } else {
            this.subset_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.subset_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static D0 newBuilder() {
        return (D0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$SaveBehindCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$SaveBehindCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setFlags(int i6) {
        this.bitField0_ |= 1;
        this.flags_ = i6;
    }

    /* access modifiers changed from: private */
    public void setSubset(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.subset_ = mutationPayload$Rect;
        this.bitField0_ |= 2;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$SaveBehindCommandPayload();
            case 2:
                return new D0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "flags_", "subset_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$SaveBehindCommandPayload.class) {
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

    public int getFlags() {
        return this.flags_;
    }

    public MutationPayload$Rect getSubset() {
        MutationPayload$Rect mutationPayload$Rect = this.subset_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public boolean hasFlags() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSubset() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public static D0 newBuilder(MutationPayload$SaveBehindCommandPayload mutationPayload$SaveBehindCommandPayload) {
        return (D0) DEFAULT_INSTANCE.createBuilder(mutationPayload$SaveBehindCommandPayload);
    }

    public static MutationPayload$SaveBehindCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$SaveBehindCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$SaveBehindCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$SaveBehindCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$SaveBehindCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$SaveBehindCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$SaveBehindCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$SaveBehindCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$SaveBehindCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$SaveBehindCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$SaveBehindCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
