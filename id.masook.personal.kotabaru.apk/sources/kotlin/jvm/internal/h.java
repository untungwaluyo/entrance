package kotlin.jvm.internal;

import b8.C0414b;
import b8.C0417e;

public abstract class h extends b implements g, C0417e {
    private final int arity;
    private final int flags;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public h(int r9, java.lang.Object r10, java.lang.Class r11, java.lang.String r12, java.lang.String r13, int r14) {
        /*
            r8 = this;
            r0 = 1
            r14 = r14 & r0
            r1 = 0
            if (r14 != r0) goto L_0x0007
            r7 = 1
            goto L_0x0008
        L_0x0007:
            r7 = 0
        L_0x0008:
            r2 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r8.arity = r9
            r8.flags = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.h.<init>(int, java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    public C0414b computeReflected() {
        u.f20331a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (!getName().equals(hVar.getName()) || !getSignature().equals(hVar.getSignature()) || this.flags != hVar.flags || this.arity != hVar.arity || !k.a(getBoundReceiver(), hVar.getBoundReceiver()) || !k.a(getOwner(), hVar.getOwner())) {
                return false;
            }
            return true;
        } else if (obj instanceof C0417e) {
            return obj.equals(compute());
        } else {
            return false;
        }
    }

    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        int i6;
        if (getOwner() == null) {
            i6 = 0;
        } else {
            i6 = getOwner().hashCode() * 31;
        }
        return getSignature().hashCode() + ((getName().hashCode() + i6) * 31);
    }

    public boolean isExternal() {
        return getReflected().isExternal();
    }

    public boolean isInfix() {
        return getReflected().isInfix();
    }

    public boolean isInline() {
        return getReflected().isInline();
    }

    public boolean isOperator() {
        return getReflected().isOperator();
    }

    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        C0414b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public C0417e getReflected() {
        C0414b compute = compute();
        if (compute != this) {
            return (C0417e) compute;
        }
        throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
