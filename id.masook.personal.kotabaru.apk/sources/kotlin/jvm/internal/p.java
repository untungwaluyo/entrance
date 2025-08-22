package kotlin.jvm.internal;

import b8.C0414b;
import b8.C0420h;

public abstract class p extends b implements C0420h {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f20326a;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public p(java.lang.Object r10, java.lang.Class r11, java.lang.String r12, java.lang.String r13, int r14) {
        /*
            r9 = this;
            r0 = r14 & 1
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L_0x0008
            r8 = 1
            goto L_0x0009
        L_0x0008:
            r8 = 0
        L_0x0009:
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            r10 = 2
            r11 = r14 & 2
            if (r11 != r10) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r1 = 0
        L_0x0018:
            r9.f20326a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.p.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    /* renamed from: c */
    public final C0420h getReflected() {
        if (!this.f20326a) {
            C0414b compute = compute();
            if (compute != this) {
                return (C0420h) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
    }

    public final C0414b compute() {
        if (this.f20326a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (!getOwner().equals(pVar.getOwner()) || !getName().equals(pVar.getName()) || !getSignature().equals(pVar.getSignature()) || !k.a(getBoundReceiver(), pVar.getBoundReceiver())) {
                return false;
            }
            return true;
        } else if (obj instanceof C0420h) {
            return obj.equals(compute());
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int hashCode = getName().hashCode();
        return getSignature().hashCode() + ((hashCode + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        C0414b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
