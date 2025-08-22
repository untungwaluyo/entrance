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

public final class MutationPayload$Looper extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final MutationPayload$Looper DEFAULT_INSTANCE;
    public static final int LAYERS_FIELD_NUMBER = 2;
    private static volatile U0 PARSER = null;
    public static final int TYPEENUM_FIELD_NUMBER = 3;
    public static final int TYPE_FIELD_NUMBER = 1;
    private C0688m0 layers_ = C0656b0.emptyProtobufList();
    private int typeOneOfCase_ = 0;
    private Object typeOneOf_;

    static {
        MutationPayload$Looper mutationPayload$Looper = new MutationPayload$Looper();
        DEFAULT_INSTANCE = mutationPayload$Looper;
        C0656b0.registerDefaultInstance(MutationPayload$Looper.class, mutationPayload$Looper);
    }

    private MutationPayload$Looper() {
    }

    /* access modifiers changed from: private */
    public void addAllLayers(Iterable<? extends MutationPayload$Layer> iterable) {
        ensureLayersIsMutable();
        C0658c.addAll(iterable, this.layers_);
    }

    private void addLayers(MutationPayload$Layer mutationPayload$Layer) {
        mutationPayload$Layer.getClass();
        ensureLayersIsMutable();
        this.layers_.add(mutationPayload$Layer);
    }

    private void clearLayers() {
        this.layers_ = C0656b0.emptyProtobufList();
    }

    private void clearType() {
        if (this.typeOneOfCase_ == 1) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeEnum() {
        if (this.typeOneOfCase_ == 3) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeOneOf() {
        this.typeOneOfCase_ = 0;
        this.typeOneOf_ = null;
    }

    private void ensureLayersIsMutable() {
        C0688m0 m0Var = this.layers_;
        if (!((C0661d) m0Var).f14488a) {
            this.layers_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static MutationPayload$Looper getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C0786f0 newBuilder() {
        return (C0786f0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$Looper parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$Looper) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Looper parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$Looper) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeLayers(int i6) {
        ensureLayersIsMutable();
        this.layers_.remove(i6);
    }

    private void setLayers(int i6, MutationPayload$Layer mutationPayload$Layer) {
        mutationPayload$Layer.getClass();
        ensureLayersIsMutable();
        this.layers_.set(i6, mutationPayload$Layer);
    }

    private void setType(String str) {
        str.getClass();
        this.typeOneOfCase_ = 1;
        this.typeOneOf_ = str;
    }

    private void setTypeBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.typeOneOf_ = oVar.m();
        this.typeOneOfCase_ = 1;
    }

    /* access modifiers changed from: private */
    public void setTypeEnum(C0790h0 h0Var) {
        this.typeOneOf_ = Integer.valueOf(h0Var.getNumber());
        this.typeOneOfCase_ = 3;
    }

    private void setTypeEnumValue(int i6) {
        this.typeOneOfCase_ = 3;
        this.typeOneOf_ = Integer.valueOf(i6);
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$Looper();
            case 2:
                return new C0786f0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȼ\u0000\u0002\u001b\u0003?\u0000", new Object[]{"typeOneOf_", "typeOneOfCase_", "layers_", MutationPayload$Layer.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$Looper.class) {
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

    public MutationPayload$Layer getLayers(int i6) {
        return (MutationPayload$Layer) this.layers_.get(i6);
    }

    public int getLayersCount() {
        return this.layers_.size();
    }

    public List<MutationPayload$Layer> getLayersList() {
        return this.layers_;
    }

    public C0784e0 getLayersOrBuilder(int i6) {
        return (C0784e0) this.layers_.get(i6);
    }

    public List<? extends C0784e0> getLayersOrBuilderList() {
        return this.layers_;
    }

    @Deprecated
    public String getType() {
        if (this.typeOneOfCase_ == 1) {
            return (String) this.typeOneOf_;
        }
        return "";
    }

    @Deprecated
    public C0691o getTypeBytes() {
        String str;
        if (this.typeOneOfCase_ == 1) {
            str = (String) this.typeOneOf_;
        } else {
            str = "";
        }
        return C0691o.f(str);
    }

    public C0790h0 getTypeEnum() {
        C0790h0 h0Var;
        if (this.typeOneOfCase_ != 3) {
            return C0790h0.LayerDrawLooper;
        }
        if (((Integer) this.typeOneOf_).intValue() != 0) {
            h0Var = null;
        } else {
            h0Var = C0790h0.LayerDrawLooper;
        }
        if (h0Var == null) {
            return C0790h0.UNRECOGNIZED;
        }
        return h0Var;
    }

    public int getTypeEnumValue() {
        if (this.typeOneOfCase_ == 3) {
            return ((Integer) this.typeOneOf_).intValue();
        }
        return 0;
    }

    public C0788g0 getTypeOneOfCase() {
        int i6 = this.typeOneOfCase_;
        if (i6 == 0) {
            return C0788g0.TYPEONEOF_NOT_SET;
        }
        if (i6 == 1) {
            return C0788g0.TYPE;
        }
        if (i6 != 3) {
            return null;
        }
        return C0788g0.TYPEENUM;
    }

    @Deprecated
    public boolean hasType() {
        if (this.typeOneOfCase_ == 1) {
            return true;
        }
        return false;
    }

    public boolean hasTypeEnum() {
        if (this.typeOneOfCase_ == 3) {
            return true;
        }
        return false;
    }

    public static C0786f0 newBuilder(MutationPayload$Looper mutationPayload$Looper) {
        return (C0786f0) DEFAULT_INSTANCE.createBuilder(mutationPayload$Looper);
    }

    public static MutationPayload$Looper parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Looper) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Looper parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$Looper) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$Looper parseFrom(C0691o oVar) {
        return (MutationPayload$Looper) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    private void addLayers(int i6, MutationPayload$Layer mutationPayload$Layer) {
        mutationPayload$Layer.getClass();
        ensureLayersIsMutable();
        this.layers_.add(i6, mutationPayload$Layer);
    }

    public static MutationPayload$Looper parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$Looper) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$Looper parseFrom(byte[] bArr) {
        return (MutationPayload$Looper) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$Looper parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$Looper) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$Looper parseFrom(InputStream inputStream) {
        return (MutationPayload$Looper) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Looper parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Looper) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Looper parseFrom(C0700t tVar) {
        return (MutationPayload$Looper) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$Looper parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$Looper) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
