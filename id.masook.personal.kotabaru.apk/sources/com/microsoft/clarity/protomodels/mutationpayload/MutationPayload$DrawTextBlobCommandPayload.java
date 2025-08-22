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

public final class MutationPayload$DrawTextBlobCommandPayload extends C0656b0 implements H0 {
    public static final int BLOB_INDEX_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final MutationPayload$DrawTextBlobCommandPayload DEFAULT_INSTANCE;
    public static final int PAINT_INDEX_FIELD_NUMBER = 4;
    private static volatile U0 PARSER = null;
    public static final int X_FIELD_NUMBER = 2;
    public static final int Y_FIELD_NUMBER = 3;
    private int bitField0_;
    private int blobIndex_;
    private int paintIndex_;
    private float x_;
    private float y_;

    static {
        MutationPayload$DrawTextBlobCommandPayload mutationPayload$DrawTextBlobCommandPayload = new MutationPayload$DrawTextBlobCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$DrawTextBlobCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$DrawTextBlobCommandPayload.class, mutationPayload$DrawTextBlobCommandPayload);
    }

    private MutationPayload$DrawTextBlobCommandPayload() {
    }

    private void clearBlobIndex() {
        this.bitField0_ &= -2;
        this.blobIndex_ = 0;
    }

    private void clearPaintIndex() {
        this.bitField0_ &= -9;
        this.paintIndex_ = 0;
    }

    private void clearX() {
        this.bitField0_ &= -3;
        this.x_ = 0.0f;
    }

    private void clearY() {
        this.bitField0_ &= -5;
        this.y_ = 0.0f;
    }

    public static MutationPayload$DrawTextBlobCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static L newBuilder() {
        return (L) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setBlobIndex(int i6) {
        this.bitField0_ |= 1;
        this.blobIndex_ = i6;
    }

    /* access modifiers changed from: private */
    public void setPaintIndex(int i6) {
        this.bitField0_ |= 8;
        this.paintIndex_ = i6;
    }

    /* access modifiers changed from: private */
    public void setX(float f9) {
        this.bitField0_ |= 2;
        this.x_ = f9;
    }

    /* access modifiers changed from: private */
    public void setY(float f9) {
        this.bitField0_ |= 4;
        this.y_ = f9;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DrawTextBlobCommandPayload();
            case 2:
                return new L();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004င\u0003", new Object[]{"bitField0_", "blobIndex_", "x_", "y_", "paintIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DrawTextBlobCommandPayload.class) {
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

    public int getBlobIndex() {
        return this.blobIndex_;
    }

    public int getPaintIndex() {
        return this.paintIndex_;
    }

    public float getX() {
        return this.x_;
    }

    public float getY() {
        return this.y_;
    }

    public boolean hasBlobIndex() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPaintIndex() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasX() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasY() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public static L newBuilder(MutationPayload$DrawTextBlobCommandPayload mutationPayload$DrawTextBlobCommandPayload) {
        return (L) DEFAULT_INSTANCE.createBuilder(mutationPayload$DrawTextBlobCommandPayload);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DrawTextBlobCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DrawTextBlobCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
