package f8;

import H7.g;
import L7.d;
import L7.i;
import k8.C1375b;
import k8.r;

public final class q0 extends r {

    /* renamed from: e  reason: collision with root package name */
    public final ThreadLocal f16268e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public q0(L7.d r3, L7.i r4) {
        /*
            r2 = this;
            f8.r0 r0 = f8.r0.f16270a
            L7.g r1 = r4.u(r0)
            if (r1 != 0) goto L_0x000d
            L7.i r0 = r4.o(r0)
            goto L_0x000e
        L_0x000d:
            r0 = r4
        L_0x000e:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f16268e = r0
            L7.i r3 = r3.getContext()
            L7.e r0 = L7.e.f3821a
            L7.g r3 = r3.u(r0)
            boolean r3 = r3 instanceof f8.r
            if (r3 != 0) goto L_0x0031
            r3 = 0
            java.lang.Object r3 = k8.C1375b.n(r4, r3)
            k8.C1375b.g(r4, r3)
            r2.k0(r4, r3)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.q0.<init>(L7.d, L7.i):void");
    }

    public final void h0() {
        j0();
    }

    public final boolean i0() {
        boolean z9;
        if (!this.threadLocalIsSet || this.f16268e.get() != null) {
            z9 = false;
        } else {
            z9 = true;
        }
        this.f16268e.remove();
        return !z9;
    }

    public final void j0() {
        if (this.threadLocalIsSet) {
            g gVar = (g) this.f16268e.get();
            if (gVar != null) {
                C1375b.g((i) gVar.f2047a, gVar.f2048b);
            }
            this.f16268e.remove();
        }
    }

    public final void k0(i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f16268e.set(new g(iVar, obj));
    }

    public final void x(Object obj) {
        j0();
        Object s3 = C0966w.s(obj);
        d dVar = this.f20304d;
        i context = dVar.getContext();
        q0 q0Var = null;
        Object n5 = C1375b.n(context, q0Var);
        if (n5 != C1375b.f20269d) {
            q0Var = C0966w.y(dVar, context, n5);
        }
        try {
            dVar.h(s3);
        } finally {
            if (q0Var == null || q0Var.i0()) {
                C1375b.g(context, n5);
            }
        }
    }
}
