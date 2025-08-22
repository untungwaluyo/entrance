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

public final class MutationPayload$PathVerb extends C0656b0 implements C0815u0 {
    public static final int CPX1_FIELD_NUMBER = 9;
    public static final int CPX2_FIELD_NUMBER = 11;
    public static final int CPY1_FIELD_NUMBER = 10;
    public static final int CPY2_FIELD_NUMBER = 12;
    /* access modifiers changed from: private */
    public static final MutationPayload$PathVerb DEFAULT_INSTANCE;
    public static final int IS_C_C_W_FIELD_NUMBER = 3;
    private static volatile U0 PARSER = null;
    public static final int R_RECT_FIELD_NUMBER = 2;
    public static final int TYPEENUM_FIELD_NUMBER = 15;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int WEIGHT_FIELD_NUMBER = 8;
    public static final int X1_FIELD_NUMBER = 4;
    public static final int X2_FIELD_NUMBER = 6;
    public static final int X_FIELD_NUMBER = 13;
    public static final int Y1_FIELD_NUMBER = 5;
    public static final int Y2_FIELD_NUMBER = 7;
    public static final int Y_FIELD_NUMBER = 14;
    private int bitField0_;
    private float cpx1_;
    private float cpx2_;
    private float cpy1_;
    private float cpy2_;
    private boolean isCCW_;
    private MutationPayload$Rect rRect_;
    private int typeOneOfCase_ = 0;
    private Object typeOneOf_;
    private float weight_;
    private float x1_;
    private float x2_;
    private float x_;
    private float y1_;
    private float y2_;
    private float y_;

    static {
        MutationPayload$PathVerb mutationPayload$PathVerb = new MutationPayload$PathVerb();
        DEFAULT_INSTANCE = mutationPayload$PathVerb;
        C0656b0.registerDefaultInstance(MutationPayload$PathVerb.class, mutationPayload$PathVerb);
    }

    private MutationPayload$PathVerb() {
    }

    private void clearCpx1() {
        this.bitField0_ &= -129;
        this.cpx1_ = 0.0f;
    }

    private void clearCpx2() {
        this.bitField0_ &= -513;
        this.cpx2_ = 0.0f;
    }

    private void clearCpy1() {
        this.bitField0_ &= -257;
        this.cpy1_ = 0.0f;
    }

    private void clearCpy2() {
        this.bitField0_ &= -1025;
        this.cpy2_ = 0.0f;
    }

    private void clearIsCCW() {
        this.bitField0_ &= -3;
        this.isCCW_ = false;
    }

    private void clearRRect() {
        this.rRect_ = null;
        this.bitField0_ &= -2;
    }

    private void clearType() {
        if (this.typeOneOfCase_ == 1) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeEnum() {
        if (this.typeOneOfCase_ == 15) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeOneOf() {
        this.typeOneOfCase_ = 0;
        this.typeOneOf_ = null;
    }

    private void clearWeight() {
        this.bitField0_ &= -65;
        this.weight_ = 0.0f;
    }

    private void clearX() {
        this.bitField0_ &= -2049;
        this.x_ = 0.0f;
    }

    private void clearX1() {
        this.bitField0_ &= -5;
        this.x1_ = 0.0f;
    }

    private void clearX2() {
        this.bitField0_ &= -17;
        this.x2_ = 0.0f;
    }

    private void clearY() {
        this.bitField0_ &= -4097;
        this.y_ = 0.0f;
    }

    private void clearY1() {
        this.bitField0_ &= -9;
        this.y1_ = 0.0f;
    }

    private void clearY2() {
        this.bitField0_ &= -33;
        this.y2_ = 0.0f;
    }

    public static MutationPayload$PathVerb getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeRRect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        MutationPayload$Rect mutationPayload$Rect2 = this.rRect_;
        if (mutationPayload$Rect2 == null || mutationPayload$Rect2 == MutationPayload$Rect.getDefaultInstance()) {
            this.rRect_ = mutationPayload$Rect;
        } else {
            this.rRect_ = (MutationPayload$Rect) ((C0823y0) MutationPayload$Rect.newBuilder(this.rRect_).mergeFrom(mutationPayload$Rect)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static C0811s0 newBuilder() {
        return (C0811s0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$PathVerb parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$PathVerb) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$PathVerb parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$PathVerb) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setCpx1(float f9) {
        this.bitField0_ |= 128;
        this.cpx1_ = f9;
    }

    /* access modifiers changed from: private */
    public void setCpx2(float f9) {
        this.bitField0_ |= 512;
        this.cpx2_ = f9;
    }

    /* access modifiers changed from: private */
    public void setCpy1(float f9) {
        this.bitField0_ |= 256;
        this.cpy1_ = f9;
    }

    /* access modifiers changed from: private */
    public void setCpy2(float f9) {
        this.bitField0_ |= 1024;
        this.cpy2_ = f9;
    }

    /* access modifiers changed from: private */
    public void setIsCCW(boolean z9) {
        this.bitField0_ |= 2;
        this.isCCW_ = z9;
    }

    /* access modifiers changed from: private */
    public void setRRect(MutationPayload$Rect mutationPayload$Rect) {
        mutationPayload$Rect.getClass();
        this.rRect_ = mutationPayload$Rect;
        this.bitField0_ |= 1;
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
    public void setTypeEnum(C0817v0 v0Var) {
        this.typeOneOf_ = Integer.valueOf(v0Var.getNumber());
        this.typeOneOfCase_ = 15;
    }

    private void setTypeEnumValue(int i6) {
        this.typeOneOfCase_ = 15;
        this.typeOneOf_ = Integer.valueOf(i6);
    }

    /* access modifiers changed from: private */
    public void setWeight(float f9) {
        this.bitField0_ |= 64;
        this.weight_ = f9;
    }

    /* access modifiers changed from: private */
    public void setX(float f9) {
        this.bitField0_ |= 2048;
        this.x_ = f9;
    }

    /* access modifiers changed from: private */
    public void setX1(float f9) {
        this.bitField0_ |= 4;
        this.x1_ = f9;
    }

    /* access modifiers changed from: private */
    public void setX2(float f9) {
        this.bitField0_ |= 16;
        this.x2_ = f9;
    }

    /* access modifiers changed from: private */
    public void setY(float f9) {
        this.bitField0_ |= 4096;
        this.y_ = f9;
    }

    /* access modifiers changed from: private */
    public void setY1(float f9) {
        this.bitField0_ |= 8;
        this.y1_ = f9;
    }

    /* access modifiers changed from: private */
    public void setY2(float f9) {
        this.bitField0_ |= 32;
        this.y2_ = f9;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$PathVerb();
            case 2:
                return new C0811s0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000f\u0001\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001Ȼ\u0000\u0002ဉ\u0000\u0003ဇ\u0001\u0004ခ\u0002\u0005ခ\u0003\u0006ခ\u0004\u0007ခ\u0005\bခ\u0006\tခ\u0007\nခ\b\u000bခ\t\fခ\n\rခ\u000b\u000eခ\f\u000f?\u0000", new Object[]{"typeOneOf_", "typeOneOfCase_", "bitField0_", "rRect_", "isCCW_", "x1_", "y1_", "x2_", "y2_", "weight_", "cpx1_", "cpy1_", "cpx2_", "cpy2_", "x_", "y_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$PathVerb.class) {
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

    public float getCpx1() {
        return this.cpx1_;
    }

    public float getCpx2() {
        return this.cpx2_;
    }

    public float getCpy1() {
        return this.cpy1_;
    }

    public float getCpy2() {
        return this.cpy2_;
    }

    public boolean getIsCCW() {
        return this.isCCW_;
    }

    public MutationPayload$Rect getRRect() {
        MutationPayload$Rect mutationPayload$Rect = this.rRect_;
        if (mutationPayload$Rect == null) {
            return MutationPayload$Rect.getDefaultInstance();
        }
        return mutationPayload$Rect;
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

    public C0817v0 getTypeEnum() {
        if (this.typeOneOfCase_ != 15) {
            return C0817v0.AddRRectPathVerb;
        }
        C0817v0 a3 = C0817v0.a(((Integer) this.typeOneOf_).intValue());
        if (a3 == null) {
            return C0817v0.UNRECOGNIZED;
        }
        return a3;
    }

    public int getTypeEnumValue() {
        if (this.typeOneOfCase_ == 15) {
            return ((Integer) this.typeOneOf_).intValue();
        }
        return 0;
    }

    public C0813t0 getTypeOneOfCase() {
        int i6 = this.typeOneOfCase_;
        if (i6 == 0) {
            return C0813t0.TYPEONEOF_NOT_SET;
        }
        if (i6 == 1) {
            return C0813t0.TYPE;
        }
        if (i6 != 15) {
            return null;
        }
        return C0813t0.TYPEENUM;
    }

    public float getWeight() {
        return this.weight_;
    }

    public float getX() {
        return this.x_;
    }

    public float getX1() {
        return this.x1_;
    }

    public float getX2() {
        return this.x2_;
    }

    public float getY() {
        return this.y_;
    }

    public float getY1() {
        return this.y1_;
    }

    public float getY2() {
        return this.y2_;
    }

    public boolean hasCpx1() {
        if ((this.bitField0_ & 128) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasCpx2() {
        if ((this.bitField0_ & 512) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasCpy1() {
        if ((this.bitField0_ & 256) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasCpy2() {
        if ((this.bitField0_ & 1024) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasIsCCW() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasRRect() {
        if ((this.bitField0_ & 1) != 0) {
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
        if (this.typeOneOfCase_ == 15) {
            return true;
        }
        return false;
    }

    public boolean hasWeight() {
        if ((this.bitField0_ & 64) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasX() {
        if ((this.bitField0_ & 2048) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasX1() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasX2() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasY() {
        if ((this.bitField0_ & 4096) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasY1() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasY2() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public static C0811s0 newBuilder(MutationPayload$PathVerb mutationPayload$PathVerb) {
        return (C0811s0) DEFAULT_INSTANCE.createBuilder(mutationPayload$PathVerb);
    }

    public static MutationPayload$PathVerb parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$PathVerb) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$PathVerb parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$PathVerb) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$PathVerb parseFrom(C0691o oVar) {
        return (MutationPayload$PathVerb) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$PathVerb parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$PathVerb) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$PathVerb parseFrom(byte[] bArr) {
        return (MutationPayload$PathVerb) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$PathVerb parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$PathVerb) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$PathVerb parseFrom(InputStream inputStream) {
        return (MutationPayload$PathVerb) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$PathVerb parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$PathVerb) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$PathVerb parseFrom(C0700t tVar) {
        return (MutationPayload$PathVerb) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$PathVerb parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$PathVerb) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
