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

public final class MutationPayload$ClipRectCommandPayload extends C0656b0 implements H0 {
    public static final int ANTI_ALIAS_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final MutationPayload$ClipRectCommandPayload DEFAULT_INSTANCE;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile U0 PARSER = null;
    public static final int RECT_FIELD_NUMBER = 3;
    private boolean antiAlias_;
    private int bitField0_;
    private int op_;
    private MutationPayload$Rect rect_;

    static {
        MutationPayload$ClipRectCommandPayload mutationPayload$ClipRectCommandPayload = new MutationPayload$ClipRectCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$ClipRectCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$ClipRectCommandPayload.class, mutationPayload$ClipRectCommandPayload);
    }

    private MutationPayload$ClipRectCommandPayload() {
    }

    private void clearAntiAlias() {
        this.bitField0_ &= -3;
        this.antiAlias_ = false;
    }

    private void clearOp() {
        this.bitField0_ &= -2;
        this.op_ = 0;
    }

    private void clearRect() {
        this.rect_ = null;
        this.bitField0_ &= -5;
    }

    public static MutationPayload$ClipRectCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeRect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.rect_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.rect_ = mutationPayload$Rect;
        } else {
            this.rect_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.rect_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    public static C0781d newBuilder() {
        return (C0781d) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$ClipRectCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$ClipRectCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAntiAlias(boolean z9) {
        this.bitField0_ |= 2;
        this.antiAlias_ = z9;
    }

    /* access modifiers changed from: private */
    public void setOp(int i6) {
        this.bitField0_ |= 1;
        this.op_ = i6;
    }

    /* access modifiers changed from: private */
    public void setRect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.rect_ = mutationPayload$Rect;
        this.bitField0_ |= 4;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$ClipRectCommandPayload();
            case 2:
                return new C0781d();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "op_", "antiAlias_", "rect_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$ClipRectCommandPayload.class) {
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

    public boolean getAntiAlias() {
        return this.antiAlias_;
    }

    public int getOp() {
        return this.op_;
    }

    public MutationPayload$Rect getRect() {
        MutationPayload$Rect mutationPayload$Rect = this.rect_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
    }

    public boolean hasAntiAlias() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasOp() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasRect() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public static C0781d newBuilder(MutationPayload$ClipRectCommandPayload mutationPayload$ClipRectCommandPayload) {
        return (C0781d) DEFAULT_INSTANCE.createBuilder(mutationPayload$ClipRectCommandPayload);
    }

    public static MutationPayload$ClipRectCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$ClipRectCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$ClipRectCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$ClipRectCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$ClipRectCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$ClipRectCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$ClipRectCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$ClipRectCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$ClipRectCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$ClipRectCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$ClipRectCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
