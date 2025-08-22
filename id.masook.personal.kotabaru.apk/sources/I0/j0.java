package I0;

import H7.r;
import L7.d;
import N7.j;
import V7.p;

public final class j0 extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2319e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f2320f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ q0 f2321g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j0(q0 q0Var, d dVar) {
        super(2, dVar);
        this.f2321g = q0Var;
    }

    public final d d(d dVar, Object obj) {
        j0 j0Var = new j0(this.f2321g, dVar);
        j0Var.f2320f = obj;
        return j0Var;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: I0.a0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r8) {
        /*
            r7 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r7.f2319e
            I7.u r2 = I7.u.f2838a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0022
            if (r1 == r4) goto L_0x001a
            if (r1 != r3) goto L_0x0012
            com.bumptech.glide.c.p(r8)     // Catch:{ SQLException -> 0x0056 }
            goto L_0x0053
        L_0x0012:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x001a:
            java.lang.Object r1 = r7.f2320f
            I0.a0 r1 = (I0.a0) r1
            com.bumptech.glide.c.p(r8)
            goto L_0x0035
        L_0x0022:
            com.bumptech.glide.c.p(r8)
            java.lang.Object r8 = r7.f2320f
            r1 = r8
            I0.a0 r1 = (I0.a0) r1
            r7.f2320f = r1
            r7.f2319e = r4
            java.lang.Object r8 = r1.b(r7)
            if (r8 != r0) goto L_0x0035
            return r0
        L_0x0035:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x003e
            return r2
        L_0x003e:
            I0.Z r8 = I0.Z.f2257b     // Catch:{ SQLException -> 0x0056 }
            I0.i0 r4 = new I0.i0     // Catch:{ SQLException -> 0x0056 }
            I0.q0 r5 = r7.f2321g     // Catch:{ SQLException -> 0x0056 }
            r6 = 0
            r4.<init>(r5, r6)     // Catch:{ SQLException -> 0x0056 }
            r7.f2320f = r6     // Catch:{ SQLException -> 0x0056 }
            r7.f2319e = r3     // Catch:{ SQLException -> 0x0056 }
            java.lang.Object r8 = r1.a(r8, r4, r7)     // Catch:{ SQLException -> 0x0056 }
            if (r8 != r0) goto L_0x0053
            return r0
        L_0x0053:
            java.util.Set r8 = (java.util.Set) r8     // Catch:{ SQLException -> 0x0056 }
            r2 = r8
        L_0x0056:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.j0.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((j0) d((d) obj2, (a0) obj)).g(r.f2055a);
    }
}
