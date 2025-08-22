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

public final class MutationPayload$PathEffect extends C0656b0 implements H0 {
    public static final int ADVANCE_FIELD_NUMBER = 6;
    /* access modifiers changed from: private */
    public static final MutationPayload$PathEffect DEFAULT_INSTANCE;
    public static final int INTERVALS_FIELD_NUMBER = 3;
    private static volatile U0 PARSER = null;
    public static final int PATH_FIELD_NUMBER = 8;
    public static final int PHASE_FIELD_NUMBER = 2;
    public static final int RADIUS_FIELD_NUMBER = 5;
    public static final int STYLE_FIELD_NUMBER = 7;
    public static final int TYPEENUM_FIELD_NUMBER = 4;
    public static final int TYPE_FIELD_NUMBER = 1;
    private float advance_;
    private int bitField0_;
    private int intervalsMemoizedSerializedSize = -1;
    private C0680j0 intervals_ = C0656b0.emptyFloatList();
    private MutationPayload$Path path_;
    private float phase_;
    private float radius_;
    private long style_;
    private int typeOneOfCase_ = 0;
    private Object typeOneOf_;

    static {
        MutationPayload$PathEffect mutationPayload$PathEffect = new MutationPayload$PathEffect();
        DEFAULT_INSTANCE = mutationPayload$PathEffect;
        C0656b0.registerDefaultInstance(MutationPayload$PathEffect.class, mutationPayload$PathEffect);
    }

    private MutationPayload$PathEffect() {
    }

    /* access modifiers changed from: private */
    public void addAllIntervals(Iterable<? extends Float> iterable) {
        ensureIntervalsIsMutable();
        C0658c.addAll(iterable, this.intervals_);
    }

    private void addIntervals(float f9) {
        ensureIntervalsIsMutable();
        ((S) this.intervals_).c(f9);
    }

    private void clearAdvance() {
        this.bitField0_ &= -5;
        this.advance_ = 0.0f;
    }

    private void clearIntervals() {
        this.intervals_ = C0656b0.emptyFloatList();
    }

    private void clearPath() {
        this.path_ = null;
        this.bitField0_ &= -17;
    }

    private void clearPhase() {
        this.bitField0_ &= -2;
        this.phase_ = 0.0f;
    }

    private void clearRadius() {
        this.bitField0_ &= -3;
        this.radius_ = 0.0f;
    }

    private void clearStyle() {
        this.bitField0_ &= -9;
        this.style_ = 0;
    }

    private void clearType() {
        if (this.typeOneOfCase_ == 1) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeEnum() {
        if (this.typeOneOfCase_ == 4) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeOneOf() {
        this.typeOneOfCase_ = 0;
        this.typeOneOf_ = null;
    }

    private void ensureIntervalsIsMutable() {
        C0680j0 j0Var = this.intervals_;
        if (!((C0661d) j0Var).f14488a) {
            this.intervals_ = C0656b0.mutableCopy(j0Var);
        }
    }

    public static MutationPayload$PathEffect getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergePath(MutationPayload$Path mutationPayload$Path) {
        mutationPayload$Path.getClass();
        MutationPayload$Path mutationPayload$Path2 = this.path_;
        if (mutationPayload$Path2 == null || mutationPayload$Path2 == MutationPayload$Path.getDefaultInstance()) {
            this.path_ = mutationPayload$Path;
        } else {
            this.path_ = (MutationPayload$Path) ((C0802n0) MutationPayload$Path.newBuilder(this.path_).mergeFrom(mutationPayload$Path)).buildPartial();
        }
        this.bitField0_ |= 16;
    }

    public static C0804o0 newBuilder() {
        return (C0804o0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$PathEffect parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$PathEffect) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$PathEffect parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$PathEffect) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAdvance(float f9) {
        this.bitField0_ |= 4;
        this.advance_ = f9;
    }

    private void setIntervals(int i6, float f9) {
        ensureIntervalsIsMutable();
        ((S) this.intervals_).h(i6, f9);
    }

    /* access modifiers changed from: private */
    public void setPath(MutationPayload$Path mutationPayload$Path) {
        mutationPayload$Path.getClass();
        this.path_ = mutationPayload$Path;
        this.bitField0_ |= 16;
    }

    /* access modifiers changed from: private */
    public void setPhase(float f9) {
        this.bitField0_ |= 1;
        this.phase_ = f9;
    }

    /* access modifiers changed from: private */
    public void setRadius(float f9) {
        this.bitField0_ |= 2;
        this.radius_ = f9;
    }

    /* access modifiers changed from: private */
    public void setStyle(long j) {
        this.bitField0_ |= 8;
        this.style_ = j;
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
    public void setTypeEnum(C0808q0 q0Var) {
        this.typeOneOf_ = Integer.valueOf(q0Var.getNumber());
        this.typeOneOfCase_ = 4;
    }

    private void setTypeEnumValue(int i6) {
        this.typeOneOfCase_ = 4;
        this.typeOneOf_ = Integer.valueOf(i6);
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$PathEffect();
            case 2:
                return new C0804o0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0001\u0001\u0001\b\b\u0000\u0001\u0000\u0001Ȼ\u0000\u0002ခ\u0000\u0003$\u0004?\u0000\u0005ခ\u0001\u0006ခ\u0002\u0007ဂ\u0003\bဉ\u0004", new Object[]{"typeOneOf_", "typeOneOfCase_", "bitField0_", "phase_", "intervals_", "radius_", "advance_", "style_", "path_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$PathEffect.class) {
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

    public float getAdvance() {
        return this.advance_;
    }

    public float getIntervals(int i6) {
        return ((S) this.intervals_).g(i6);
    }

    public int getIntervalsCount() {
        return ((S) this.intervals_).size();
    }

    public List<Float> getIntervalsList() {
        return this.intervals_;
    }

    public MutationPayload$Path getPath() {
        MutationPayload$Path mutationPayload$Path = this.path_;
        if (mutationPayload$Path == null) {
            return MutationPayload$Path.getDefaultInstance();
        }
        return mutationPayload$Path;
    }

    public float getPhase() {
        return this.phase_;
    }

    public float getRadius() {
        return this.radius_;
    }

    public long getStyle() {
        return this.style_;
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

    public C0808q0 getTypeEnum() {
        C0808q0 q0Var;
        if (this.typeOneOfCase_ != 4) {
            return C0808q0.DashPathEffect;
        }
        int intValue = ((Integer) this.typeOneOf_).intValue();
        if (intValue == 0) {
            q0Var = C0808q0.DashPathEffect;
        } else if (intValue == 1) {
            q0Var = C0808q0.CornerPathEffect;
        } else if (intValue != 2) {
            q0Var = null;
        } else {
            q0Var = C0808q0.Path1DPathEffect;
        }
        if (q0Var == null) {
            return C0808q0.UNRECOGNIZED;
        }
        return q0Var;
    }

    public int getTypeEnumValue() {
        if (this.typeOneOfCase_ == 4) {
            return ((Integer) this.typeOneOf_).intValue();
        }
        return 0;
    }

    public C0806p0 getTypeOneOfCase() {
        int i6 = this.typeOneOfCase_;
        if (i6 == 0) {
            return C0806p0.TYPEONEOF_NOT_SET;
        }
        if (i6 == 1) {
            return C0806p0.TYPE;
        }
        if (i6 != 4) {
            return null;
        }
        return C0806p0.TYPEENUM;
    }

    public boolean hasAdvance() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPath() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPhase() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasRadius() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasStyle() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    @Deprecated
    public boolean hasType() {
        if (this.typeOneOfCase_ == 1) {
            return true;
        }
        return false;
    }

    public boolean hasTypeEnum() {
        if (this.typeOneOfCase_ == 4) {
            return true;
        }
        return false;
    }

    public static C0804o0 newBuilder(MutationPayload$PathEffect mutationPayload$PathEffect) {
        return (C0804o0) DEFAULT_INSTANCE.createBuilder(mutationPayload$PathEffect);
    }

    public static MutationPayload$PathEffect parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$PathEffect) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$PathEffect parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$PathEffect) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$PathEffect parseFrom(C0691o oVar) {
        return (MutationPayload$PathEffect) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$PathEffect parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$PathEffect) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$PathEffect parseFrom(byte[] bArr) {
        return (MutationPayload$PathEffect) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$PathEffect parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$PathEffect) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$PathEffect parseFrom(InputStream inputStream) {
        return (MutationPayload$PathEffect) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$PathEffect parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$PathEffect) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$PathEffect parseFrom(C0700t tVar) {
        return (MutationPayload$PathEffect) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$PathEffect parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$PathEffect) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
