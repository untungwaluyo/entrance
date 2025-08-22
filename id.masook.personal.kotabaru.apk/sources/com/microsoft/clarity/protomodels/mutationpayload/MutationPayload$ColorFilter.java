package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.H0;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MutationPayload$ColorFilter extends C0656b0 implements H0 {
    public static final int COLOR4F_FIELD_NUMBER = 4;
    public static final int COLOR_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final MutationPayload$ColorFilter DEFAULT_INSTANCE;
    public static final int IS_RGBA_FIELD_NUMBER = 7;
    public static final int IS_ROW_MAJOR_FIELD_NUMBER = 8;
    public static final int MATRIX_FIELD_NUMBER = 6;
    public static final int MODE_FIELD_NUMBER = 3;
    private static volatile U0 PARSER = null;
    public static final int TYPEENUM_FIELD_NUMBER = 5;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int bitField0_;
    private MutationPayload$Color4f color4F_;
    private double color_;
    private boolean isRgba_;
    private boolean isRowMajor_;
    private MutationPayload$FloatList matrix_;
    private double mode_;
    private int typeOneOfCase_ = 0;
    private Object typeOneOf_;

    static {
        MutationPayload$ColorFilter mutationPayload$ColorFilter = new MutationPayload$ColorFilter();
        DEFAULT_INSTANCE = mutationPayload$ColorFilter;
        C0656b0.registerDefaultInstance(MutationPayload$ColorFilter.class, mutationPayload$ColorFilter);
    }

    private MutationPayload$ColorFilter() {
    }

    private void clearColor() {
        this.bitField0_ &= -2;
        this.color_ = 0.0d;
    }

    private void clearColor4F() {
        this.color4F_ = null;
        this.bitField0_ &= -5;
    }

    private void clearIsRgba() {
        this.bitField0_ &= -17;
        this.isRgba_ = false;
    }

    private void clearIsRowMajor() {
        this.bitField0_ &= -33;
        this.isRowMajor_ = false;
    }

    private void clearMatrix() {
        this.matrix_ = null;
        this.bitField0_ &= -9;
    }

    private void clearMode() {
        this.bitField0_ &= -3;
        this.mode_ = 0.0d;
    }

    private void clearType() {
        if (this.typeOneOfCase_ == 1) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeEnum() {
        if (this.typeOneOfCase_ == 5) {
            this.typeOneOfCase_ = 0;
            this.typeOneOf_ = null;
        }
    }

    private void clearTypeOneOf() {
        this.typeOneOfCase_ = 0;
        this.typeOneOf_ = null;
    }

    public static MutationPayload$ColorFilter getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeColor4F(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        MutationPayload$Color4f mutationPayload$Color4f2 = this.color4F_;
        if (mutationPayload$Color4f2 == null || mutationPayload$Color4f2 == MutationPayload$Color4f.getDefaultInstance()) {
            this.color4F_ = mutationPayload$Color4f;
        } else {
            this.color4F_ = (MutationPayload$Color4f) ((C0783e) MutationPayload$Color4f.newBuilder(this.color4F_).mergeFrom(mutationPayload$Color4f)).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    private void mergeMatrix(MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        MutationPayload$FloatList mutationPayload$FloatList2 = this.matrix_;
        if (mutationPayload$FloatList2 == null || mutationPayload$FloatList2 == MutationPayload$FloatList.getDefaultInstance()) {
            this.matrix_ = mutationPayload$FloatList;
        } else {
            this.matrix_ = (MutationPayload$FloatList) ((T) MutationPayload$FloatList.newBuilder(this.matrix_).mergeFrom(mutationPayload$FloatList)).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    public static C0787g newBuilder() {
        return (C0787g) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$ColorFilter parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$ColorFilter) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$ColorFilter parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$ColorFilter) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setColor(double d9) {
        this.bitField0_ |= 1;
        this.color_ = d9;
    }

    /* access modifiers changed from: private */
    public void setColor4F(MutationPayload$Color4f mutationPayload$Color4f) {
        mutationPayload$Color4f.getClass();
        this.color4F_ = mutationPayload$Color4f;
        this.bitField0_ |= 4;
    }

    /* access modifiers changed from: private */
    public void setIsRgba(boolean z9) {
        this.bitField0_ |= 16;
        this.isRgba_ = z9;
    }

    /* access modifiers changed from: private */
    public void setIsRowMajor(boolean z9) {
        this.bitField0_ |= 32;
        this.isRowMajor_ = z9;
    }

    /* access modifiers changed from: private */
    public void setMatrix(MutationPayload$FloatList mutationPayload$FloatList) {
        mutationPayload$FloatList.getClass();
        this.matrix_ = mutationPayload$FloatList;
        this.bitField0_ |= 8;
    }

    /* access modifiers changed from: private */
    public void setMode(double d9) {
        this.bitField0_ |= 2;
        this.mode_ = d9;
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
    public void setTypeEnum(C0791i iVar) {
        this.typeOneOf_ = Integer.valueOf(iVar.getNumber());
        this.typeOneOfCase_ = 5;
    }

    private void setTypeEnumValue(int i6) {
        this.typeOneOfCase_ = 5;
        this.typeOneOf_ = Integer.valueOf(i6);
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$ColorFilter();
            case 2:
                return new C0787g();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001Ȼ\u0000\u0002က\u0000\u0003က\u0001\u0004ဉ\u0002\u0005?\u0000\u0006ဉ\u0003\u0007ဇ\u0004\bဇ\u0005", new Object[]{"typeOneOf_", "typeOneOfCase_", "bitField0_", "color_", "mode_", "color4F_", "matrix_", "isRgba_", "isRowMajor_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$ColorFilter.class) {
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

    public double getColor() {
        return this.color_;
    }

    public MutationPayload$Color4f getColor4F() {
        MutationPayload$Color4f mutationPayload$Color4f = this.color4F_;
        if (mutationPayload$Color4f == null) {
            return MutationPayload$Color4f.getDefaultInstance();
        }
        return mutationPayload$Color4f;
    }

    public boolean getIsRgba() {
        return this.isRgba_;
    }

    public boolean getIsRowMajor() {
        return this.isRowMajor_;
    }

    public MutationPayload$FloatList getMatrix() {
        MutationPayload$FloatList mutationPayload$FloatList = this.matrix_;
        if (mutationPayload$FloatList == null) {
            return MutationPayload$FloatList.getDefaultInstance();
        }
        return mutationPayload$FloatList;
    }

    public double getMode() {
        return this.mode_;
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

    public C0791i getTypeEnum() {
        C0791i iVar;
        if (this.typeOneOfCase_ != 5) {
            return C0791i.ModeColorFilter;
        }
        int intValue = ((Integer) this.typeOneOf_).intValue();
        if (intValue == 0) {
            iVar = C0791i.ModeColorFilter;
        } else if (intValue != 1) {
            iVar = null;
        } else {
            iVar = C0791i.MatrixColorFilter;
        }
        if (iVar == null) {
            return C0791i.UNRECOGNIZED;
        }
        return iVar;
    }

    public int getTypeEnumValue() {
        if (this.typeOneOfCase_ == 5) {
            return ((Integer) this.typeOneOf_).intValue();
        }
        return 0;
    }

    public C0789h getTypeOneOfCase() {
        int i6 = this.typeOneOfCase_;
        if (i6 == 0) {
            return C0789h.TYPEONEOF_NOT_SET;
        }
        if (i6 == 1) {
            return C0789h.TYPE;
        }
        if (i6 != 5) {
            return null;
        }
        return C0789h.TYPEENUM;
    }

    public boolean hasColor() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasColor4F() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasIsRgba() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasIsRowMajor() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMatrix() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMode() {
        if ((this.bitField0_ & 2) != 0) {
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
        if (this.typeOneOfCase_ == 5) {
            return true;
        }
        return false;
    }

    public static C0787g newBuilder(MutationPayload$ColorFilter mutationPayload$ColorFilter) {
        return (C0787g) DEFAULT_INSTANCE.createBuilder(mutationPayload$ColorFilter);
    }

    public static MutationPayload$ColorFilter parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$ColorFilter) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$ColorFilter parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$ColorFilter) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$ColorFilter parseFrom(C0691o oVar) {
        return (MutationPayload$ColorFilter) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    public static MutationPayload$ColorFilter parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$ColorFilter) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$ColorFilter parseFrom(byte[] bArr) {
        return (MutationPayload$ColorFilter) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$ColorFilter parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$ColorFilter) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$ColorFilter parseFrom(InputStream inputStream) {
        return (MutationPayload$ColorFilter) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$ColorFilter parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$ColorFilter) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$ColorFilter parseFrom(C0700t tVar) {
        return (MutationPayload$ColorFilter) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$ColorFilter parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$ColorFilter) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
