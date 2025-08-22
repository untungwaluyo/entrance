package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Type extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final Type DEFAULT_INSTANCE;
    public static final int EDITION_FIELD_NUMBER = 7;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    private static volatile U0 PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private int bitField0_;
    private String edition_ = "";
    private C0688m0 fields_ = C0656b0.emptyProtobufList();
    private String name_ = "";
    private C0688m0 oneofs_ = C0656b0.emptyProtobufList();
    private C0688m0 options_ = C0656b0.emptyProtobufList();
    private SourceContext sourceContext_;
    private int syntax_;

    static {
        Type type = new Type();
        DEFAULT_INSTANCE = type;
        C0656b0.registerDefaultInstance(Type.class, type);
    }

    private Type() {
    }

    /* access modifiers changed from: private */
    public void addAllFields(Iterable<? extends Field> iterable) {
        ensureFieldsIsMutable();
        C0658c.addAll(iterable, this.fields_);
    }

    /* access modifiers changed from: private */
    public void addAllOneofs(Iterable<String> iterable) {
        ensureOneofsIsMutable();
        C0658c.addAll(iterable, this.oneofs_);
    }

    /* access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends Option> iterable) {
        ensureOptionsIsMutable();
        C0658c.addAll(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void addFields(Field field) {
        field.getClass();
        ensureFieldsIsMutable();
        this.fields_.add(field);
    }

    /* access modifiers changed from: private */
    public void addOneofs(String str) {
        str.getClass();
        ensureOneofsIsMutable();
        this.oneofs_.add(str);
    }

    /* access modifiers changed from: private */
    public void addOneofsBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        ensureOneofsIsMutable();
        this.oneofs_.add(oVar.m());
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
    public void clearFields() {
        this.fields_ = C0656b0.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* access modifiers changed from: private */
    public void clearOneofs() {
        this.oneofs_ = C0656b0.emptyProtobufList();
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

    private void ensureFieldsIsMutable() {
        C0688m0 m0Var = this.fields_;
        if (!((C0661d) m0Var).f14488a) {
            this.fields_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureOneofsIsMutable() {
        C0688m0 m0Var = this.oneofs_;
        if (!((C0661d) m0Var).f14488a) {
            this.oneofs_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureOptionsIsMutable() {
        C0688m0 m0Var = this.options_;
        if (!((C0661d) m0Var).f14488a) {
            this.options_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static Type getDefaultInstance() {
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

    public static l1 newBuilder() {
        return (l1) DEFAULT_INSTANCE.createBuilder();
    }

    public static Type parseDelimitedFrom(InputStream inputStream) {
        return (Type) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Type parseFrom(ByteBuffer byteBuffer) {
        return (Type) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeFields(int i6) {
        ensureFieldsIsMutable();
        this.fields_.remove(i6);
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
    public void setFields(int i6, Field field) {
        field.getClass();
        ensureFieldsIsMutable();
        this.fields_.set(i6, field);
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
    public void setOneofs(int i6, String str) {
        str.getClass();
        ensureOneofsIsMutable();
        this.oneofs_.set(i6, str);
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003Ț\u0004\u001b\u0005ဉ\u0000\u0006\f\u0007Ȉ", new Object[]{"bitField0_", "name_", "fields_", Field.class, "oneofs_", "options_", Option.class, "sourceContext_", "syntax_", "edition_"});
            case 3:
                return new Type();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Type.class) {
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

    public Field getFields(int i6) {
        return (Field) this.fields_.get(i6);
    }

    public int getFieldsCount() {
        return this.fields_.size();
    }

    public List<Field> getFieldsList() {
        return this.fields_;
    }

    public O getFieldsOrBuilder(int i6) {
        return (O) this.fields_.get(i6);
    }

    public List<? extends O> getFieldsOrBuilderList() {
        return this.fields_;
    }

    public String getName() {
        return this.name_;
    }

    public C0691o getNameBytes() {
        return C0691o.f(this.name_);
    }

    public String getOneofs(int i6) {
        return (String) this.oneofs_.get(i6);
    }

    public C0691o getOneofsBytes(int i6) {
        return C0691o.f((String) this.oneofs_.get(i6));
    }

    public int getOneofsCount() {
        return this.oneofs_.size();
    }

    public List<String> getOneofsList() {
        return this.oneofs_;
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

    public static l1 newBuilder(Type type) {
        return (l1) DEFAULT_INSTANCE.createBuilder(type);
    }

    public static Type parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Type) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Type parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Type) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Type parseFrom(C0691o oVar) {
        return (Type) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    /* access modifiers changed from: private */
    public void addFields(int i6, Field field) {
        field.getClass();
        ensureFieldsIsMutable();
        this.fields_.add(i6, field);
    }

    /* access modifiers changed from: private */
    public void addOptions(int i6, Option option) {
        option.getClass();
        ensureOptionsIsMutable();
        this.options_.add(i6, option);
    }

    public static Type parseFrom(C0691o oVar, H h5) {
        return (Type) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Type parseFrom(byte[] bArr) {
        return (Type) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Type parseFrom(byte[] bArr, H h5) {
        return (Type) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Type parseFrom(InputStream inputStream) {
        return (Type) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Type parseFrom(InputStream inputStream, H h5) {
        return (Type) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Type parseFrom(C0700t tVar) {
        return (Type) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Type parseFrom(C0700t tVar, H h5) {
        return (Type) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
