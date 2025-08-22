package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Api extends C0656b0 implements H0 {
    /* access modifiers changed from: private */
    public static final Api DEFAULT_INSTANCE;
    public static final int METHODS_FIELD_NUMBER = 2;
    public static final int MIXINS_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile U0 PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    public static final int VERSION_FIELD_NUMBER = 4;
    private int bitField0_;
    private C0688m0 methods_ = C0656b0.emptyProtobufList();
    private C0688m0 mixins_ = C0656b0.emptyProtobufList();
    private String name_ = "";
    private C0688m0 options_ = C0656b0.emptyProtobufList();
    private SourceContext sourceContext_;
    private int syntax_;
    private String version_ = "";

    static {
        Api api = new Api();
        DEFAULT_INSTANCE = api;
        C0656b0.registerDefaultInstance(Api.class, api);
    }

    private Api() {
    }

    /* access modifiers changed from: private */
    public void addAllMethods(Iterable<? extends Method> iterable) {
        ensureMethodsIsMutable();
        C0658c.addAll(iterable, this.methods_);
    }

    /* access modifiers changed from: private */
    public void addAllMixins(Iterable<? extends Mixin> iterable) {
        ensureMixinsIsMutable();
        C0658c.addAll(iterable, this.mixins_);
    }

    /* access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends Option> iterable) {
        ensureOptionsIsMutable();
        C0658c.addAll(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void addMethods(Method method) {
        method.getClass();
        ensureMethodsIsMutable();
        this.methods_.add(method);
    }

    /* access modifiers changed from: private */
    public void addMixins(Mixin mixin) {
        mixin.getClass();
        ensureMixinsIsMutable();
        this.mixins_.add(mixin);
    }

    /* access modifiers changed from: private */
    public void addOptions(Option option) {
        option.getClass();
        ensureOptionsIsMutable();
        this.options_.add(option);
    }

    /* access modifiers changed from: private */
    public void clearMethods() {
        this.methods_ = C0656b0.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearMixins() {
        this.mixins_ = C0656b0.emptyProtobufList();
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

    /* access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = getDefaultInstance().getVersion();
    }

    private void ensureMethodsIsMutable() {
        C0688m0 m0Var = this.methods_;
        if (!((C0661d) m0Var).f14488a) {
            this.methods_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureMixinsIsMutable() {
        C0688m0 m0Var = this.mixins_;
        if (!((C0661d) m0Var).f14488a) {
            this.mixins_ = C0656b0.mutableCopy(m0Var);
        }
    }

    private void ensureOptionsIsMutable() {
        C0688m0 m0Var = this.options_;
        if (!((C0661d) m0Var).f14488a) {
            this.options_ = C0656b0.mutableCopy(m0Var);
        }
    }

    public static Api getDefaultInstance() {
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

    public static C0670g newBuilder() {
        return (C0670g) DEFAULT_INSTANCE.createBuilder();
    }

    public static Api parseDelimitedFrom(InputStream inputStream) {
        return (Api) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Api parseFrom(ByteBuffer byteBuffer) {
        return (Api) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static U0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeMethods(int i6) {
        ensureMethodsIsMutable();
        this.methods_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void removeMixins(int i6) {
        ensureMixinsIsMutable();
        this.mixins_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void removeOptions(int i6) {
        ensureOptionsIsMutable();
        this.options_.remove(i6);
    }

    /* access modifiers changed from: private */
    public void setMethods(int i6, Method method) {
        method.getClass();
        ensureMethodsIsMutable();
        this.methods_.set(i6, method);
    }

    /* access modifiers changed from: private */
    public void setMixins(int i6, Mixin mixin) {
        mixin.getClass();
        ensureMixinsIsMutable();
        this.mixins_.set(i6, mixin);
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

    /* access modifiers changed from: private */
    public void setVersion(String str) {
        str.getClass();
        this.version_ = str;
    }

    /* access modifiers changed from: private */
    public void setVersionBytes(C0691o oVar) {
        C0658c.checkByteStringIsUtf8(oVar);
        this.version_ = oVar.m();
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
                return C0656b0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004Ȉ\u0005ဉ\u0000\u0006\u001b\u0007\f", new Object[]{"bitField0_", "name_", "methods_", Method.class, "options_", Option.class, "version_", "sourceContext_", "mixins_", Mixin.class, "syntax_"});
            case 3:
                return new Api();
            case 4:
                return new V(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U0 u03 = PARSER;
                U0 u04 = u03;
                if (u03 == null) {
                    synchronized (Api.class) {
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

    public Method getMethods(int i6) {
        return (Method) this.methods_.get(i6);
    }

    public int getMethodsCount() {
        return this.methods_.size();
    }

    public List<Method> getMethodsList() {
        return this.methods_;
    }

    public M0 getMethodsOrBuilder(int i6) {
        return (M0) this.methods_.get(i6);
    }

    public List<? extends M0> getMethodsOrBuilderList() {
        return this.methods_;
    }

    public Mixin getMixins(int i6) {
        return (Mixin) this.mixins_.get(i6);
    }

    public int getMixinsCount() {
        return this.mixins_.size();
    }

    public List<Mixin> getMixinsList() {
        return this.mixins_;
    }

    public O0 getMixinsOrBuilder(int i6) {
        return (O0) this.mixins_.get(i6);
    }

    public List<? extends O0> getMixinsOrBuilderList() {
        return this.mixins_;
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

    public String getVersion() {
        return this.version_;
    }

    public C0691o getVersionBytes() {
        return C0691o.f(this.version_);
    }

    public boolean hasSourceContext() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static C0670g newBuilder(Api api) {
        return (C0670g) DEFAULT_INSTANCE.createBuilder(api);
    }

    public static Api parseDelimitedFrom(InputStream inputStream, H h5) {
        return (Api) C0656b0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Api parseFrom(ByteBuffer byteBuffer, H h5) {
        return (Api) C0656b0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h5);
    }

    public static Api parseFrom(C0691o oVar) {
        return (Api) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar);
    }

    /* access modifiers changed from: private */
    public void addMethods(int i6, Method method) {
        method.getClass();
        ensureMethodsIsMutable();
        this.methods_.add(i6, method);
    }

    /* access modifiers changed from: private */
    public void addMixins(int i6, Mixin mixin) {
        mixin.getClass();
        ensureMixinsIsMutable();
        this.mixins_.add(i6, mixin);
    }

    /* access modifiers changed from: private */
    public void addOptions(int i6, Option option) {
        option.getClass();
        ensureOptionsIsMutable();
        this.options_.add(i6, option);
    }

    public static Api parseFrom(C0691o oVar, H h5) {
        return (Api) C0656b0.parseFrom(DEFAULT_INSTANCE, oVar, h5);
    }

    public static Api parseFrom(byte[] bArr) {
        return (Api) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Api parseFrom(byte[] bArr, H h5) {
        return (Api) C0656b0.parseFrom(DEFAULT_INSTANCE, bArr, h5);
    }

    public static Api parseFrom(InputStream inputStream) {
        return (Api) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Api parseFrom(InputStream inputStream, H h5) {
        return (Api) C0656b0.parseFrom(DEFAULT_INSTANCE, inputStream, h5);
    }

    public static Api parseFrom(C0700t tVar) {
        return (Api) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar);
    }

    public static Api parseFrom(C0700t tVar, H h5) {
        return (Api) C0656b0.parseFrom(DEFAULT_INSTANCE, tVar, h5);
    }
}
