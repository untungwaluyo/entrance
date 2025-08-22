package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MutationPayload$Image extends C0656b0 implements Z {
    public static final int DATA_HASH_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final MutationPayload$Image DEFAULT_INSTANCE;
    public static final int MIPMAP_FIELD_NUMBER = 3;
    private static volatile U0 PARSER = null;
    public static final int SUBSET_FIELD_NUMBER = 1;
    private int bitField0_;
    private String dataHash_ = "";
    private C0691o mipmap_ = C0691o.f14519b;
    private MutationPayload$Rect subset_;

    static {
        MutationPayload$Image mutationPayload$Image = new MutationPayload$Image();
        DEFAULT_INSTANCE = mutationPayload$Image;
        C0656b0.registerDefaultInstance(MutationPayload$Image.class, mutationPayload$Image);
    }

    private MutationPayload$Image() {
    }

    private void clearDataHash() {
        this.bitField0_ &= -3;
        this.dataHash_ = getDefaultInstance().getDataHash();
    }

    private void clearMipmap() {
        this.mipmap_ = getDefaultInstance().getMipmap();
    }

    private void clearSubset() {
        this.subset_ = null;
        this.bitField0_ &= -2;
    }

    public static MutationPayload$Image getDefaultInstance() {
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
        this.bitField0_ |= 1;
    }

    public static Y newBuilder() {
        return (Y) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$Image parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$Image) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Image parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$Image) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setDataHash(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.dataHash_ = str;
    }

    private void setDataHashBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.dataHash_ = oVar.m();
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void setMipmap(C0691o oVar) {
        oVar.getClass();
        this.mipmap_ = oVar;
    }

    /* access modifiers changed from: private */
    public void setSubset(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.subset_ = mutationPayload$Rect;
        this.bitField0_ |= 1;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$Image();
            case 2:
                return new Y();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ለ\u0001\u0003\n", new Object[]{"bitField0_", "subset_", "dataHash_", "mipmap_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$Image.class) {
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

    public String getDataHash() {
        return this.dataHash_;
    }

    public C0691o getDataHashBytes() {
        return C0691o.f(this.dataHash_);
    }

    public C0691o getMipmap() {
        return this.mipmap_;
    }

    public MutationPayload$Rect getSubset() {
        MutationPayload$Rect mutationPayload$Rect = this.subset_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public boolean hasDataHash() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSubset() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static Y newBuilder(MutationPayload$Image mutationPayload$Image) {
        return (Y) DEFAULT_INSTANCE.createBuilder(mutationPayload$Image);
    }

    public static MutationPayload$Image parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Image) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Image parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$Image) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$Image parseFrom(C0691o oVar) {
        return (MutationPayload$Image) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$Image parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$Image) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$Image parseFrom(byte[] bArr) {
        return (MutationPayload$Image) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$Image parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$Image) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$Image parseFrom(InputStream inputStream) {
        return (MutationPayload$Image) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Image parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Image) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Image parseFrom(C0700t tVar) {
        return (MutationPayload$Image) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$Image parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$Image) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
