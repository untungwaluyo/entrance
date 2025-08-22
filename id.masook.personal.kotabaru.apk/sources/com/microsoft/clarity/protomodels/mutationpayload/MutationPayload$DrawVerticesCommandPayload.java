package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0661d;
import com.google.protobuf.C0688m0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.H0;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$DrawVerticesCommandPayload extends C0656b0 implements H0 {
    public static final int BONES_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final MutationPayload$DrawVerticesCommandPayload DEFAULT_INSTANCE;
    public static final int MODE_FIELD_NUMBER = 2;
    public static final int PAINT_INDEX_FIELD_NUMBER = 4;
    private static volatile U0 PARSER = null;
    public static final int VERTICES_INDEX_FIELD_NUMBER = 1;
    private int bitField0_;
    private C0688m0 bones_ = C0656b0.emptyProtobufList();
    private double mode_;
    private int paintIndex_;
    private int verticesIndex_;

    static {
        MutationPayload$DrawVerticesCommandPayload mutationPayload$DrawVerticesCommandPayload = new MutationPayload$DrawVerticesCommandPayload();
        DEFAULT_INSTANCE = mutationPayload$DrawVerticesCommandPayload;
        C0656b0.registerDefaultInstance(MutationPayload$DrawVerticesCommandPayload.class, mutationPayload$DrawVerticesCommandPayload);
    }

    private MutationPayload$DrawVerticesCommandPayload() {
    }

    private void addAllBones(Iterable<? extends MutationPayload$FloatList> iterable) {
        ensureBonesIsMutable();
        C0658c.addAll(iterable, this.bones_);
    }

    /* access modifiers changed from: private */
    public void addBones(MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensureBonesIsMutable();
        this.bones_.add(mutationPayload$FloatList);
    }

    private void clearBones() {
        this.bones_ = C0656b0.emptyProtobufList();
    }

    private void clearMode() {
        this.bitField0_ &= -3;
        this.mode_ = 0.0d;
    }

    private void clearPaintIndex() {
        this.bitField0_ &= -5;
        this.paintIndex_ = 0;
    }

    private void clearVerticesIndex() {
        this.bitField0_ &= -2;
        this.verticesIndex_ = 0;
    }

    private void ensureBonesIsMutable() {
        C0688m0 m0Var = this.bones_;
        if (!((C0661d) m0Var).f14488a) {
            this.bones_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static MutationPayload$DrawVerticesCommandPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static M newBuilder() {
        return (M) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$DrawVerticesCommandPayload parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeBones(int i6) {
        ensureBonesIsMutable();
        this.bones_.remove(i6);
    }

    private void setBones(int i6, MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensureBonesIsMutable();
        this.bones_.set(i6, mutationPayload$FloatList);
    }

    /* access modifiers changed from: private */
    public void setMode(double d9) {
        this.bitField0_ |= 2;
        this.mode_ = d9;
    }

    /* access modifiers changed from: private */
    public void setPaintIndex(int i6) {
        this.bitField0_ |= 4;
        this.paintIndex_ = i6;
    }

    /* access modifiers changed from: private */
    public void setVerticesIndex(int i6) {
        this.bitField0_ |= 1;
        this.verticesIndex_ = i6;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$DrawVerticesCommandPayload();
            case 2:
                return new M();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002က\u0001\u0003\u001b\u0004င\u0002", new Object[]{"bitField0_", "verticesIndex_", "mode_", "bones_", MutationPayload$FloatList.class, "paintIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$DrawVerticesCommandPayload.class) {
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

    public MutationPayload$FloatList getBones(int i6) {
        return (MutationPayload$FloatList) this.bones_.get(i6);
    }

    public int getBonesCount() {
        return this.bones_.size();
    }

    public List<MutationPayload$FloatList> getBonesList() {
        return this.bones_;
    }

    public U getBonesOrBuilder(int i6) {
        return (U) this.bones_.get(i6);
    }

    public List<? extends U> getBonesOrBuilderList() {
        return this.bones_;
    }

    public double getMode() {
        return this.mode_;
    }

    public int getPaintIndex() {
        return this.paintIndex_;
    }

    public int getVerticesIndex() {
        return this.verticesIndex_;
    }

    public boolean hasMode() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPaintIndex() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasVerticesIndex() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static M newBuilder(MutationPayload$DrawVerticesCommandPayload mutationPayload$DrawVerticesCommandPayload) {
        return (M) DEFAULT_INSTANCE.createBuilder(mutationPayload$DrawVerticesCommandPayload);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseFrom(C0691o oVar) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    private void addBones(int i6, MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        ensureBonesIsMutable();
        this.bones_.add(i6, mutationPayload$FloatList);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseFrom(byte[] bArr) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseFrom(InputStream inputStream) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseFrom(C0700t tVar) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$DrawVerticesCommandPayload parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$DrawVerticesCommandPayload) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
