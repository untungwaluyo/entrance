package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.C0653a0;
import com.google.protobuf.C0656b0;
import com.google.protobuf.C0658c;
import com.google.protobuf.C0661d;
import com.google.protobuf.C0688m0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0700t;
import com.google.protobuf.H;
import com.google.protobuf.U0;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class MutationPayload$Typeface extends C0656b0 implements S0 {
    public static final int COLLECTION_INDEX_FIELD_NUMBER = 5;
    public static final int COORDINATES_FIELD_NUMBER = 6;
    public static final int DATA_HASH_FIELD_NUMBER = 7;
    /* access modifiers changed from: private */
    public static final MutationPayload$Typeface DEFAULT_INSTANCE;
    public static final int FAMILY_NAME_FIELD_NUMBER = 1;
    public static final int FULL_NAME_FIELD_NUMBER = 2;
    public static final int ITALIC_VALUE_FIELD_NUMBER = 11;
    public static final int PALLETE_INDEX_FIELD_NUMBER = 12;
    private static volatile U0 PARSER = null;
    public static final int POSTSCRIPT_NAME_FIELD_NUMBER = 3;
    public static final int SLANT_VALUE_FIELD_NUMBER = 10;
    public static final int STYLE_FIELD_NUMBER = 4;
    public static final int WEIGHT_VALUE_FIELD_NUMBER = 8;
    public static final int WIDTH_VALUE_FIELD_NUMBER = 9;
    private int bitField0_;
    private double collectionIndex_;
    private C0688m0 coordinates_ = C0656b0.emptyProtobufList();
    private String dataHash_ = "";
    private String familyName_ = "";
    private String fullName_ = "";
    private float italicValue_;
    private double palleteIndex_;
    private String postscriptName_ = "";
    private float slantValue_;
    private MutationPayload$FontStyle style_;
    private float weightValue_;
    private float widthValue_;

    static {
        MutationPayload$Typeface mutationPayload$Typeface = new MutationPayload$Typeface();
        DEFAULT_INSTANCE = mutationPayload$Typeface;
        C0656b0.registerDefaultInstance(MutationPayload$Typeface.class, mutationPayload$Typeface);
    }

    private MutationPayload$Typeface() {
    }

    /* access modifiers changed from: private */
    public void addAllCoordinates(Iterable<? extends MutationPayload$FontCoordinate> iterable) {
        ensureCoordinatesIsMutable();
        C0658c.addAll(iterable, this.coordinates_);
    }

    private void addCoordinates(MutationPayload$FontCoordinate mutationPayload$FontCoordinate) {
        mutationPayload$FontCoordinate.getClass();
        ensureCoordinatesIsMutable();
        this.coordinates_.add(mutationPayload$FontCoordinate);
    }

    private void clearCollectionIndex() {
        this.bitField0_ &= -17;
        this.collectionIndex_ = 0.0d;
    }

    private void clearCoordinates() {
        this.coordinates_ = C0656b0.emptyProtobufList();
    }

    private void clearDataHash() {
        this.bitField0_ &= -33;
        this.dataHash_ = getDefaultInstance().getDataHash();
    }

    private void clearFamilyName() {
        this.bitField0_ &= -2;
        this.familyName_ = getDefaultInstance().getFamilyName();
    }

    private void clearFullName() {
        this.bitField0_ &= -3;
        this.fullName_ = getDefaultInstance().getFullName();
    }

    private void clearItalicValue() {
        this.bitField0_ &= -513;
        this.italicValue_ = 0.0f;
    }

    private void clearPalleteIndex() {
        this.bitField0_ &= -1025;
        this.palleteIndex_ = 0.0d;
    }

    private void clearPostscriptName() {
        this.bitField0_ &= -5;
        this.postscriptName_ = getDefaultInstance().getPostscriptName();
    }

    private void clearSlantValue() {
        this.bitField0_ &= -257;
        this.slantValue_ = 0.0f;
    }

    private void clearStyle() {
        this.style_ = null;
        this.bitField0_ &= -9;
    }

    private void clearWeightValue() {
        this.bitField0_ &= -65;
        this.weightValue_ = 0.0f;
    }

    private void clearWidthValue() {
        this.bitField0_ &= -129;
        this.widthValue_ = 0.0f;
    }

    private void ensureCoordinatesIsMutable() {
        C0688m0 m0Var = this.coordinates_;
        if (!((C0661d) m0Var).f14488a) {
            this.coordinates_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static MutationPayload$Typeface getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeStyle(MutationPayload$FontStyle mutationPayload$FontStyle) {
        mutationPayload$FontStyle.getClass();
        MutationPayload$FontStyle mutationPayload$FontStyle2 = this.style_;
        if (mutationPayload$FontStyle2 == null || mutationPayload$FontStyle2 == MutationPayload$FontStyle.getDefaultInstance()) {
            this.style_ = mutationPayload$FontStyle;
        } else {
            this.style_ = (MutationPayload$FontStyle) ((X) MutationPayload$FontStyle.newBuilder(this.style_).mergeFrom(mutationPayload$FontStyle)).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    public static R0 newBuilder() {
        return (R0) DEFAULT_INSTANCE.createBuilder();
    }

    public static MutationPayload$Typeface parseDelimitedFrom(InputStream inputStream) {
        return (MutationPayload$Typeface) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Typeface parseFrom(ByteBuffer byteBuffer) {
        return (MutationPayload$Typeface) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeCoordinates(int i6) {
        ensureCoordinatesIsMutable();
        this.coordinates_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void setCollectionIndex(double d9) {
        this.bitField0_ |= 16;
        this.collectionIndex_ = d9;
    }

    private void setCoordinates(int i6, MutationPayload$FontCoordinate mutationPayload$FontCoordinate) {
        mutationPayload$FontCoordinate.getClass();
        ensureCoordinatesIsMutable();
        this.coordinates_.set(i6, mutationPayload$FontCoordinate);
    }

    /* access modifiers changed from: private */
    public void setDataHash(String str) {
        str.getClass();
        this.bitField0_ |= 32;
        this.dataHash_ = str;
    }

    private void setDataHashBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.dataHash_ = oVar.m();
        this.bitField0_ |= 32;
    }

    /* access modifiers changed from: private */
    public void setFamilyName(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.familyName_ = str;
    }

    private void setFamilyNameBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.familyName_ = oVar.m();
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setFullName(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.fullName_ = str;
    }

    private void setFullNameBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.fullName_ = oVar.m();
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void setItalicValue(float f9) {
        this.bitField0_ |= 512;
        this.italicValue_ = f9;
    }

    /* access modifiers changed from: private */
    public void setPalleteIndex(double d9) {
        this.bitField0_ |= 1024;
        this.palleteIndex_ = d9;
    }

    /* access modifiers changed from: private */
    public void setPostscriptName(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.postscriptName_ = str;
    }

    private void setPostscriptNameBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.postscriptName_ = oVar.m();
        this.bitField0_ |= 4;
    }

    /* access modifiers changed from: private */
    public void setSlantValue(float f9) {
        this.bitField0_ |= 256;
        this.slantValue_ = f9;
    }

    /* access modifiers changed from: private */
    public void setStyle(MutationPayload$FontStyle mutationPayload$FontStyle) {
        mutationPayload$FontStyle.getClass();
        this.style_ = mutationPayload$FontStyle;
        this.bitField0_ |= 8;
    }

    /* access modifiers changed from: private */
    public void setWeightValue(float f9) {
        this.bitField0_ |= 64;
        this.weightValue_ = f9;
    }

    /* access modifiers changed from: private */
    public void setWidthValue(float f9) {
        this.bitField0_ |= 128;
        this.widthValue_ = f9;
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (C0775a.f15287a[a0Var.ordinal()]) {
            case 1:
                return new MutationPayload$Typeface();
            case 2:
                return new R0();
            case 3:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ဉ\u0003\u0005က\u0004\u0006\u001b\u0007ለ\u0005\bခ\u0006\tခ\u0007\nခ\b\u000bခ\t\fက\n", new Object[]{"bitField0_", "familyName_", "fullName_", "postscriptName_", "style_", "collectionIndex_", "coordinates_", MutationPayload$FontCoordinate.class, "dataHash_", "weightValue_", "widthValue_", "slantValue_", "italicValue_", "palleteIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (MutationPayload$Typeface.class) {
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

    public double getCollectionIndex() {
        return this.collectionIndex_;
    }

    public MutationPayload$FontCoordinate getCoordinates(int i6) {
        return (MutationPayload$FontCoordinate) this.coordinates_.get(i6);
    }

    public int getCoordinatesCount() {
        return this.coordinates_.size();
    }

    public List<MutationPayload$FontCoordinate> getCoordinatesList() {
        return this.coordinates_;
    }

    public W getCoordinatesOrBuilder(int i6) {
        return (W) this.coordinates_.get(i6);
    }

    public List<? extends W> getCoordinatesOrBuilderList() {
        return this.coordinates_;
    }

    public String getDataHash() {
        return this.dataHash_;
    }

    public C0691o getDataHashBytes() {
        return C0691o.f(this.dataHash_);
    }

    public String getFamilyName() {
        return this.familyName_;
    }

    public C0691o getFamilyNameBytes() {
        return C0691o.f(this.familyName_);
    }

    public String getFullName() {
        return this.fullName_;
    }

    public C0691o getFullNameBytes() {
        return C0691o.f(this.fullName_);
    }

    public float getItalicValue() {
        return this.italicValue_;
    }

    public double getPalleteIndex() {
        return this.palleteIndex_;
    }

    public String getPostscriptName() {
        return this.postscriptName_;
    }

    public C0691o getPostscriptNameBytes() {
        return C0691o.f(this.postscriptName_);
    }

    public float getSlantValue() {
        return this.slantValue_;
    }

    public MutationPayload$FontStyle getStyle() {
        MutationPayload$FontStyle mutationPayload$FontStyle = this.style_;
        if (mutationPayload$FontStyle == null) {
            return MutationPayload$FontStyle.getDefaultInstance();
        }
        return mutationPayload$FontStyle;
    }

    public float getWeightValue() {
        return this.weightValue_;
    }

    public float getWidthValue() {
        return this.widthValue_;
    }

    public boolean hasCollectionIndex() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasDataHash() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasFamilyName() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasFullName() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasItalicValue() {
        if ((this.bitField0_ & 512) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPalleteIndex() {
        if ((this.bitField0_ & 1024) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasPostscriptName() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasSlantValue() {
        if ((this.bitField0_ & 256) != 0) {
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

    public boolean hasWeightValue() {
        if ((this.bitField0_ & 64) != 0) {
            return true;
        }
        return false;
    }

    public boolean hasWidthValue() {
        if ((this.bitField0_ & 128) != 0) {
            return true;
        }
        return false;
    }

    public static R0 newBuilder(MutationPayload$Typeface mutationPayload$Typeface) {
        return (R0) DEFAULT_INSTANCE.createBuilder(mutationPayload$Typeface);
    }

    public static MutationPayload$Typeface parseDelimitedFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Typeface) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Typeface parseFrom(ByteBuffer byteBuffer, H h5) {
        return (MutationPayload$Typeface) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static MutationPayload$Typeface parseFrom(C0691o oVar) {
        return (MutationPayload$Typeface) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    private void addCoordinates(int i6, MutationPayload$FontCoordinate mutationPayload$FontCoordinate) {
        mutationPayload$FontCoordinate.getClass();
        ensureCoordinatesIsMutable();
        this.coordinates_.add(i6, mutationPayload$FontCoordinate);
    }

    public static MutationPayload$Typeface parseFrom(C0691o oVar, H h5) {
        return (MutationPayload$Typeface) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static MutationPayload$Typeface parseFrom(byte[] bArr) {
        return (MutationPayload$Typeface) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MutationPayload$Typeface parseFrom(byte[] bArr, H h5) {
        return (MutationPayload$Typeface) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static MutationPayload$Typeface parseFrom(InputStream inputStream) {
        return (MutationPayload$Typeface) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MutationPayload$Typeface parseFrom(InputStream inputStream, H h5) {
        return (MutationPayload$Typeface) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static MutationPayload$Typeface parseFrom(C0700t tVar) {
        return (MutationPayload$Typeface) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static MutationPayload$Typeface parseFrom(C0700t tVar, H h5) {
        return (MutationPayload$Typeface) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
