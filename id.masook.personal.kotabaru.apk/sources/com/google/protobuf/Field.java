package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Field extends C0656b0 implements O {
    public static final int CARDINALITY_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final Field DEFAULT_INSTANCE;
    public static final int DEFAULT_VALUE_FIELD_NUMBER = 11;
    public static final int JSON_NAME_FIELD_NUMBER = 10;
    public static final int KIND_FIELD_NUMBER = 1;
    public static final int NAME_FIELD_NUMBER = 4;
    public static final int NUMBER_FIELD_NUMBER = 3;
    public static final int ONEOF_INDEX_FIELD_NUMBER = 7;
    public static final int OPTIONS_FIELD_NUMBER = 9;
    public static final int PACKED_FIELD_NUMBER = 8;
    private static volatile U0 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 6;
    private int cardinality_;
    private String defaultValue_ = "";
    private String jsonName_ = "";
    private int kind_;
    private String name_ = "";
    private int number_;
    private int oneofIndex_;
    private C0688m0 options_ = C0656b0.emptyProtobufList();
    private boolean packed_;
    private String typeUrl_ = "";

    static {
        Field field = new Field();
        DEFAULT_INSTANCE = field;
        C0656b0.registerDefaultInstance(Field.class, field);
    }

    private Field() {
    }

    /* access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends Option> iterable) {
        ensureOptionsIsMutable();
        C0658c.addAll(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void addOptions(Option option) {
        option.getClass();
        ensureOptionsIsMutable();
        this.options_.add(option);
    }

    /* access modifiers changed from: private */
    public void clearCardinality() {
        this.cardinality_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearDefaultValue() {
        this.defaultValue_ = getDefaultInstance().getDefaultValue();
    }

    /* access modifiers changed from: private */
    public void clearJsonName() {
        this.jsonName_ = getDefaultInstance().getJsonName();
    }

    /* access modifiers changed from: private */
    public void clearKind() {
        this.kind_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* access modifiers changed from: private */
    public void clearNumber() {
        this.number_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearOneofIndex() {
        this.oneofIndex_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = C0656b0.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearPacked() {
        this.packed_ = false;
    }

    /* access modifiers changed from: private */
    public void clearTypeUrl() {
        this.typeUrl_ = getDefaultInstance().getTypeUrl();
    }

    private void ensureOptionsIsMutable() {
        C0688m0 m0Var = this.options_;
        if (!((C0661d) m0Var).f14488a) {
            this.options_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static Field getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static K newBuilder() {
        return (K) DEFAULT_INSTANCE.createBuilder();
    }

    public static Field parseDelimitedFrom(InputStream inputStream) {
        return (Field) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Field parseFrom(ByteBuffer byteBuffer) {
        return (Field) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeOptions(int i6) {
        ensureOptionsIsMutable();
        this.options_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void setCardinality(L l5) {
        this.cardinality_ = l5.getNumber();
    }

    /* access modifiers changed from: private */
    public void setCardinalityValue(int i6) {
        this.cardinality_ = i6;
    }

    /* access modifiers changed from: private */
    public void setDefaultValue(String str) {
        str.getClass();
        this.defaultValue_ = str;
    }

    /* access modifiers changed from: private */
    public void setDefaultValueBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.defaultValue_ = oVar.m();
    }

    /* access modifiers changed from: private */
    public void setJsonName(String str) {
        str.getClass();
        this.jsonName_ = str;
    }

    /* access modifiers changed from: private */
    public void setJsonNameBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.jsonName_ = oVar.m();
    }

    /* access modifiers changed from: private */
    public void setKind(M m4) {
        this.kind_ = m4.getNumber();
    }

    /* access modifiers changed from: private */
    public void setKindValue(int i6) {
        this.kind_ = i6;
    }

    /* access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void setNameBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.name_ = oVar.m();
    }

    /* access modifiers changed from: private */
    public void setNumber(int i6) {
        this.number_ = i6;
    }

    /* access modifiers changed from: private */
    public void setOneofIndex(int i6) {
        this.oneofIndex_ = i6;
    }

    /* access modifiers changed from: private */
    public void setOptions(int i6, Option option) {
        option.getClass();
        ensureOptionsIsMutable();
        this.options_.set(i6, option);
    }

    /* access modifiers changed from: private */
    public void setPacked(boolean z9) {
        this.packed_ = z9;
    }

    /* access modifiers changed from: private */
    public void setTypeUrl(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setTypeUrlBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.typeUrl_ = oVar.m();
    }

    /* JADX WARNING: type inference failed for: r2v15, types: [com.google.protobuf.U0, java.lang.Object] */
    public final Object dynamicMethod(C0653a0 a0Var, Object obj, Object obj2) {
        U0 u02;
        switch (a0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\u000b\n\u0000\u0001\u0000\u0001\f\u0002\f\u0003\u0004\u0004Ȉ\u0006Ȉ\u0007\u0004\b\u0007\t\u001b\nȈ\u000bȈ", new Object[]{"kind_", "cardinality_", "number_", "name_", "typeUrl_", "oneofIndex_", "packed_", "options_", Option.class, "jsonName_", "defaultValue_"});
            case 3:
                return new Field();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Field.class) {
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
            default:
                throw new UnsupportedOperationException();
        }
    }

    public L getCardinality() {
        L l5;
        int i6 = this.cardinality_;
        if (i6 == 0) {
            l5 = L.CARDINALITY_UNKNOWN;
        } else if (i6 == 1) {
            l5 = L.CARDINALITY_OPTIONAL;
        } else if (i6 == 2) {
            l5 = L.CARDINALITY_REQUIRED;
        } else if (i6 != 3) {
            l5 = null;
        } else {
            l5 = L.CARDINALITY_REPEATED;
        }
        if (l5 == null) {
            return L.UNRECOGNIZED;
        }
        return l5;
    }

    public int getCardinalityValue() {
        return this.cardinality_;
    }

    public String getDefaultValue() {
        return this.defaultValue_;
    }

    public C0691o getDefaultValueBytes() {
        return C0691o.f(this.defaultValue_);
    }

    public String getJsonName() {
        return this.jsonName_;
    }

    public C0691o getJsonNameBytes() {
        return C0691o.f(this.jsonName_);
    }

    public M getKind() {
        M m4;
        switch (this.kind_) {
            case 0:
                m4 = M.TYPE_UNKNOWN;
                break;
            case 1:
                m4 = M.TYPE_DOUBLE;
                break;
            case 2:
                m4 = M.TYPE_FLOAT;
                break;
            case 3:
                m4 = M.TYPE_INT64;
                break;
            case 4:
                m4 = M.TYPE_UINT64;
                break;
            case 5:
                m4 = M.TYPE_INT32;
                break;
            case 6:
                m4 = M.TYPE_FIXED64;
                break;
            case 7:
                m4 = M.TYPE_FIXED32;
                break;
            case 8:
                m4 = M.TYPE_BOOL;
                break;
            case 9:
                m4 = M.TYPE_STRING;
                break;
            case 10:
                m4 = M.TYPE_GROUP;
                break;
            case 11:
                m4 = M.TYPE_MESSAGE;
                break;
            case 12:
                m4 = M.TYPE_BYTES;
                break;
            case 13:
                m4 = M.TYPE_UINT32;
                break;
            case 14:
                m4 = M.TYPE_ENUM;
                break;
            case 15:
                m4 = M.TYPE_SFIXED32;
                break;
            case 16:
                m4 = M.TYPE_SFIXED64;
                break;
            case 17:
                m4 = M.TYPE_SINT32;
                break;
            case 18:
                m4 = M.TYPE_SINT64;
                break;
            default:
                m4 = null;
                break;
        }
        if (m4 == null) {
            return M.UNRECOGNIZED;
        }
        return m4;
    }

    public int getKindValue() {
        return this.kind_;
    }

    public String getName() {
        return this.name_;
    }

    public C0691o getNameBytes() {
        return C0691o.f(this.name_);
    }

    public int getNumber() {
        return this.number_;
    }

    public int getOneofIndex() {
        return this.oneofIndex_;
    }

    public Option getOptions(int i6) {
        return (Option) this.options_.get(i6);
    }

    public int getOptionsCount() {
        return this.options_.size();
    }

    public List<Option> getOptionsList() {
        return this.options_;
    }

    public T0 getOptionsOrBuilder(int i6) {
        return (T0) this.options_.get(i6);
    }

    public List<? extends T0> getOptionsOrBuilderList() {
        return this.options_;
    }

    public boolean getPacked() {
        return this.packed_;
    }

    public String getTypeUrl() {
        return this.typeUrl_;
    }

    public C0691o getTypeUrlBytes() {
        return C0691o.f(this.typeUrl_);
    }

    public static K newBuilder(Field field) {
        return (K) DEFAULT_INSTANCE.createBuilder(field);
    }

    public static Field parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Field) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Field parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Field) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Field parseFrom(C0691o oVar) {
        return (Field) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    /* access modifiers changed from: private */
    public void addOptions(int i6, Option option) {
        option.getClass();
        ensureOptionsIsMutable();
        this.options_.add(i6, option);
    }

    public static Field parseFrom(C0691o oVar, H h5) {
        return (Field) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Field parseFrom(byte[] bArr) {
        return (Field) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Field parseFrom(byte[] bArr, H h5) {
        return (Field) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Field parseFrom(InputStream inputStream) {
        return (Field) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Field parseFrom(InputStream inputStream, H h5) {
        return (Field) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Field parseFrom(C0700t tVar) {
        return (Field) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Field parseFrom(C0700t tVar, H h5) {
        return (Field) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
