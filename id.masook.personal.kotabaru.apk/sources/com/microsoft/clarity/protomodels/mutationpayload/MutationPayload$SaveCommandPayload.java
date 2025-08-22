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

public final class MutationPayload$SaveCommandPayload extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$SaveCommandPayload DEFAULT_INSTANCE;
    private static volatile U0 PARSER;

    static {
        MutationPayload$SaveCommandPayload mutationPayload$SaveCommandPayload = new MutationPayload$SaveCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$SaveCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$SaveCommandPayload.class, mutationPayload$SaveCommandPayload);
    }

    private MutationPayload$SaveCommandPayload() {
    }

    public static MutationPayload$SaveCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static E0 newBuilder() {
        return (E0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$SaveCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$SaveCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$SaveCommandPayload();
            case 2:
                return new E0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$SaveCommandPayload.class) {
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

    public static E0 newBuilder(MutationPayload$SaveCommandPayload mutationPayload$SaveCommandPayload) {
        return (E0) DEFAULT_INSTANCE.createBuilder(mutationPayload$SaveCommandPayload);
    }

    public static MutationPayload$SaveCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$SaveCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$SaveCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$SaveCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$SaveCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$SaveCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$SaveCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$SaveCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$SaveCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$SaveCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$SaveCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
