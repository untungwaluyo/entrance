package com.google.protobuf;

import H0.C0024w;
import java.io.IOException;

public abstract class V extends C0655b {
    private final C0656b0 defaultInstance;
    protected C0656b0 instance;

    public V(C0656b0 b0Var) {
        this.defaultInstance = b0Var;
        if (!b0Var.isMutable()) {
            this.instance = b0Var.newMutableInstance();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public final void copyOnWrite() {
        if (!this.instance.isMutable()) {
            copyOnWriteInternal();
        }
    }

    public void copyOnWriteInternal() {
        C0656b0 newMutableInstance = this.defaultInstance.newMutableInstance();
        W0.f14450c.b(newMutableInstance).a(newMutableInstance, this.instance);
        this.instance = newMutableInstance;
    }

    public final boolean isInitialized() {
        return C0656b0.isInitialized(this.instance, false);
    }

    public final C0656b0 build() {
        C0656b0 buildPartial = buildPartial();
        if (buildPartial.isInitialized()) {
            return buildPartial;
        }
        throw C0655b.newUninitializedMessageException(buildPartial);
    }

    public C0656b0 buildPartial() {
        if (!this.instance.isMutable()) {
            return this.instance;
        }
        this.instance.makeImmutable();
        return this.instance;
    }

    public final V clear() {
        if (!this.defaultInstance.isMutable()) {
            this.instance = this.defaultInstance.newMutableInstance();
            return this;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public C0656b0 getDefaultInstanceForType() {
        return this.defaultInstance;
    }

    public V internalMergeFrom(C0656b0 b0Var) {
        return mergeFrom(b0Var);
    }

    public V clone() {
        V newBuilderForType = getDefaultInstanceForType().newBuilderForType();
        newBuilderForType.instance = buildPartial();
        return newBuilderForType;
    }

    public V mergeFrom(C0656b0 b0Var) {
        if (getDefaultInstanceForType().equals(b0Var)) {
            return this;
        }
        copyOnWrite();
        C0656b0 b0Var2 = this.instance;
        W0.f14450c.b(b0Var2).a(b0Var2, b0Var);
        return this;
    }

    public V mergeFrom(byte[] bArr, int i6, int i9, H h5) {
        copyOnWrite();
        try {
            W0.f14450c.b(this.instance).g(this.instance, bArr, i6, i6 + i9, new C0673h(h5));
            return this;
        } catch (C0694p0 e9) {
            throw e9;
        } catch (IndexOutOfBoundsException unused) {
            throw C0694p0.g();
        } catch (IOException e10) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e10);
        }
    }

    public V mergeFrom(byte[] bArr, int i6, int i9) {
        return mergeFrom(bArr, i6, i9, H.b());
    }

    public V mergeFrom(C0700t tVar, H h5) {
        copyOnWrite();
        try {
            Z0 b9 = W0.f14450c.b(this.instance);
            C0656b0 b0Var = this.instance;
            C0024w wVar = tVar.f14564b;
            if (wVar == null) {
                wVar = new C0024w(tVar);
            }
            b9.i(b0Var, wVar, h5);
            return this;
        } catch (RuntimeException e9) {
            if (e9.getCause() instanceof IOException) {
                throw ((IOException) e9.getCause());
            }
            throw e9;
        }
    }
}
