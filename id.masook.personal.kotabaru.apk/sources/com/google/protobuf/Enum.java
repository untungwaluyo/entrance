package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Enum extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final Enum DEFAULT_INSTANCE;
    public static final int EDITION_FIELD_NUMBER = 6;
    public static final int ENUMVALUE_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile U0 PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 5;
    private int bitField0_;
    private String edition_ = "";
    private C0688m0 enumvalue_ = C0656b0.emptyProtobufList();
    private String name_ = "";
    private C0688m0 options_ = C0656b0.emptyProtobufList();
    private SourceContext sourceContext_;
    private int syntax_;

    static {
        Enum enumR = new Enum();
        DEFAULT_INSTANCE = enumR;
        C0656b0.registerDefaultInstance(Enum.class, enumR);
    }

    private Enum() {
    }

    /* access modifiers changed from: private */
    public void addAllEnumvalue(Iterable<? extends EnumValue> iterable) {
        ensureEnumvalueIsMutable();
        C0658c.addAll(iterable, this.enumvalue_);
    }

    /* access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends Option> iterable) {
        ensureOptionsIsMutable();
        C0658c.addAll(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void addEnumvalue(EnumValue enumValue) {
        enumValue.getClass();
        ensureEnumvalueIsMutable();
        this.enumvalue_.add(enumValue);
    }

    /* access modifiers changed from: private */
    public void addOptions(Option option) {
        option.getClass();
        ensureOptionsIsMutable();
        this.options_.add(option);
    }

    /* access modifiers changed from: private */
    public void clearEdition() {
        this.edition_ = getDefaultInstance().getEdition();
    }

    /* access modifiers changed from: private */
    public void clearEnumvalue() {
        this.enumvalue_ = C0656b0.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = C0656b0.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearSourceContext() {
        this.sourceContext_ = null;
        this.bitField0_ &= -2;
    }

    /* access modifiers changed from: private */
    public void clearSyntax() {
        this.syntax_ = 0;
    }

    private void ensureEnumvalueIsMutable() {
        C0688m0 m0Var = this.enumvalue_;
        if (!((C0661d) m0Var).f14488a) {
            this.enumvalue_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureOptionsIsMutable() {
        C0688m0 m0Var = this.options_;
        if (!((C0661d) m0Var).f14488a) {
            this.options_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static Enum getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeSourceContext(SourceContext sourceContext) {
        sourceContext.getClass();
        SourceContext sourceContext2 = this.sourceContext_;
        if (sourceContext2 == null || sourceContext2 == SourceContext.getDefaultInstance()) {
            this.sourceContext_ = sourceContext;
        } else {
            this.sourceContext_ = (SourceContext) ((C0669f1) SourceContext.newBuilder(this.sourceContext_).mergeFrom(sourceContext)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static B newBuilder() {
        return (B) DEFAULT_INSTANCE.createBuilder();
    }

    public static Enum parseDelimitedFrom(InputStream inputStream) {
        return (Enum) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Enum parseFrom(ByteBuffer byteBuffer) {
        return (Enum) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeEnumvalue(int i6) {
        ensureEnumvalueIsMutable();
        this.enumvalue_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void removeOptions(int i6) {
        ensureOptionsIsMutable();
        this.options_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void setEdition(String str) {
        str.getClass();
        this.edition_ = str;
    }

    /* access modifiers changed from: private */
    public void setEditionBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.edition_ = oVar.m();
    }

    /* access modifiers changed from: private */
    public void setEnumvalue(int i6, EnumValue enumValue) {
        enumValue.getClass();
        ensureEnumvalueIsMutable();
        this.enumvalue_.set(i6, enumValue);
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
    public void setOptions(int i6, Option option) {
        option.getClass();
        ensureOptionsIsMutable();
        this.options_.set(i6, option);
    }

    /* access modifiers changed from: private */
    public void setSourceContext(SourceContext sourceContext) {
        sourceContext.getClass();
        this.sourceContext_ = sourceContext;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setSyntax(C0681j1 j1Var) {
        this.syntax_ = j1Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setSyntaxValue(int i6) {
        this.syntax_ = i6;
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004ဉ\u0000\u0005\f\u0006Ȉ", new Object[]{"bitField0_", "name_", "enumvalue_", EnumValue.class, "options_", Option.class, "sourceContext_", "syntax_", "edition_"});
            case 3:
                return new Enum();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Enum.class) {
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

    public String getEdition() {
        return this.edition_;
    }

    public C0691o getEditionBytes() {
        return C0691o.f(this.edition_);
    }

    public EnumValue getEnumvalue(int i6) {
        return (EnumValue) this.enumvalue_.get(i6);
    }

    public int getEnumvalueCount() {
        return this.enumvalue_.size();
    }

    public List<EnumValue> getEnumvalueList() {
        return this.enumvalue_;
    }

    public D getEnumvalueOrBuilder(int i6) {
        return (D) this.enumvalue_.get(i6);
    }

    public List<? extends D> getEnumvalueOrBuilderList() {
        return this.enumvalue_;
    }

    public String getName() {
        return this.name_;
    }

    public C0691o getNameBytes() {
        return C0691o.f(this.name_);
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

    public SourceContext getSourceContext() {
        SourceContext sourceContext = this.sourceContext_;
        if (sourceContext == null) {
            return SourceContext.getDefaultInstance();
        }
        return sourceContext;
    }

    public C0681j1 getSyntax() {
        C0681j1 a3 = C0681j1.a(this.syntax_);
        if (a3 == null) {
            return C0681j1.UNRECOGNIZED;
        }
        return a3;
    }

    public int getSyntaxValue() {
        return this.syntax_;
    }

    public boolean hasSourceContext() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static B newBuilder(Enum enumR) {
        return (B) DEFAULT_INSTANCE.createBuilder(enumR);
    }

    public static Enum parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Enum) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Enum parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Enum) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Enum parseFrom(C0691o oVar) {
        return (Enum) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    /* access modifiers changed from: private */
    public void addEnumvalue(int i6, EnumValue enumValue) {
        enumValue.getClass();
        ensureEnumvalueIsMutable();
        this.enumvalue_.add(i6, enumValue);
    }

    /* access modifiers changed from: private */
    public void addOptions(int i6, Option option) {
        option.getClass();
        ensureOptionsIsMutable();
        this.options_.add(i6, option);
    }

    public static Enum parseFrom(C0691o oVar, H h5) {
        return (Enum) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Enum parseFrom(byte[] bArr) {
        return (Enum) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Enum parseFrom(byte[] bArr, H h5) {
        return (Enum) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Enum parseFrom(InputStream inputStream) {
        return (Enum) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Enum parseFrom(InputStream inputStream, H h5) {
        return (Enum) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Enum parseFrom(C0700t tVar) {
        return (Enum) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Enum parseFrom(C0700t tVar, H h5) {
        return (Enum) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
