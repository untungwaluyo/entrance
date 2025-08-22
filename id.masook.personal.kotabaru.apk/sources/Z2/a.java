package Z2;

import F3.e;
import I0.N;
import I2.D;
import android.os.Bundle;
import android.os.SystemClock;
import b3.C0343c1;
import b3.C0381p0;
import b3.C0389s0;
import b3.P1;
import b3.R0;
import b3.Y;
import b3.Y0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public final class a extends c {

    /* renamed from: a  reason: collision with root package name */
    public final C0389s0 f6642a;

    /* renamed from: b  reason: collision with root package name */
    public final R0 f6643b;

    public a(C0389s0 s0Var) {
        D.g(s0Var);
        this.f6642a = s0Var;
        R0 r02 = s0Var.f8743m;
        C0389s0.k(r02);
        this.f6643b = r02;
    }

    public final void b(String str, String str2, Bundle bundle) {
        R0 r02 = this.f6643b;
        ((C0389s0) r02.f2148b).f8741k.getClass();
        r02.r(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    public final long c() {
        P1 p12 = this.f6642a.f8740i;
        C0389s0.j(p12);
        return p12.j0();
    }

    public final void d(String str, String str2, Bundle bundle) {
        R0 r02 = this.f6642a.f8743m;
        C0389s0.k(r02);
        r02.A(str, str2, bundle);
    }

    public final String e() {
        C0343c1 c1Var = ((C0389s0) this.f6643b.f2148b).f8742l;
        C0389s0.k(c1Var);
        Y0 y02 = c1Var.f8477d;
        if (y02 != null) {
            return y02.f8429a;
        }
        return null;
    }

    public final String f() {
        C0343c1 c1Var = ((C0389s0) this.f6643b.f2148b).f8742l;
        C0389s0.k(c1Var);
        Y0 y02 = c1Var.f8477d;
        if (y02 != null) {
            return y02.f8430b;
        }
        return null;
    }

    public final List g(String str, String str2) {
        R0 r02 = this.f6643b;
        C0389s0 s0Var = (C0389s0) r02.f2148b;
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        boolean s3 = p0Var.s();
        Y y8 = s0Var.f8737f;
        if (s3) {
            C0389s0.l(y8);
            y8.f8421g.a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        } else if (e.s()) {
            C0389s0.l(y8);
            y8.f8421g.a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            C0381p0 p0Var2 = s0Var.f8738g;
            C0389s0.l(p0Var2);
            p0Var2.w(atomicReference, 5000, "get conditional user properties", new N(r02, atomicReference, str, str2));
            List list = (List) atomicReference.get();
            if (list != null) {
                return P1.c0(list);
            }
            C0389s0.l(y8);
            y8.f8421g.b((Object) null, "Timed out waiting for get conditional user properties");
            return new ArrayList();
        }
    }

    public final void h(Bundle bundle) {
        R0 r02 = this.f6643b;
        ((C0389s0) r02.f2148b).f8741k.getClass();
        r02.z(bundle, System.currentTimeMillis());
    }

    public final int i(String str) {
        R0 r02 = this.f6643b;
        r02.getClass();
        D.d(str);
        ((C0389s0) r02.f2148b).getClass();
        return 25;
    }

    public final String j() {
        return (String) this.f6643b.f8332h.get();
    }

    public final void k(String str) {
        C0389s0 s0Var = this.f6642a;
        b3.D d9 = s0Var.f8744n;
        C0389s0.i(d9);
        s0Var.f8741k.getClass();
        d9.o(SystemClock.elapsedRealtime(), str);
    }

    public final String l() {
        return (String) this.f6643b.f8332h.get();
    }

    /* JADX WARNING: type inference failed for: r11v4, types: [java.util.Map] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map m(java.lang.String r11, java.lang.String r12, boolean r13) {
        /*
            r10 = this;
            b3.R0 r1 = r10.f6643b
            java.lang.Object r0 = r1.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.p0 r2 = r0.f8738g
            b3.C0389s0.l(r2)
            boolean r2 = r2.s()
            b3.Y r6 = r0.f8737f
            if (r2 == 0) goto L_0x0023
            b3.C0389s0.l(r6)
            java.lang.String r11 = "Cannot get user properties from analytics worker thread"
            b3.W r12 = r6.f8421g
            r12.a(r11)
            java.util.Map r11 = java.util.Collections.emptyMap()
            goto L_0x0097
        L_0x0023:
            boolean r2 = F3.e.s()
            if (r2 == 0) goto L_0x0038
            b3.C0389s0.l(r6)
            java.lang.String r11 = "Cannot get user properties from main thread"
            b3.W r12 = r6.f8421g
            r12.a(r11)
            java.util.Map r11 = java.util.Collections.emptyMap()
            goto L_0x0097
        L_0x0038:
            java.util.concurrent.atomic.AtomicReference r7 = new java.util.concurrent.atomic.AtomicReference
            r7.<init>()
            b3.p0 r8 = r0.f8738g
            b3.C0389s0.l(r8)
            E2.k r9 = new E2.k
            r0 = r9
            r2 = r7
            r3 = r11
            r4 = r12
            r5 = r13
            r0.<init>((b3.R0) r1, (java.util.concurrent.atomic.AtomicReference) r2, (java.lang.String) r3, (java.lang.String) r4, (boolean) r5)
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.String r4 = "get user properties"
            r0 = r8
            r1 = r7
            r5 = r9
            r0.w(r1, r2, r4, r5)
            java.lang.Object r11 = r7.get()
            java.util.List r11 = (java.util.List) r11
            if (r11 != 0) goto L_0x0071
            b3.C0389s0.l(r6)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r13)
            java.lang.String r12 = "Timed out waiting for handle get user properties, includeInternal"
            b3.W r13 = r6.f8421g
            r13.b(r11, r12)
            java.util.Map r11 = java.util.Collections.emptyMap()
            goto L_0x0097
        L_0x0071:
            u.e r12 = new u.e
            int r13 = r11.size()
            r12.<init>(r13)
            java.util.Iterator r11 = r11.iterator()
        L_0x007e:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L_0x0096
            java.lang.Object r13 = r11.next()
            b3.M1 r13 = (b3.M1) r13
            java.lang.Object r0 = r13.a()
            if (r0 == 0) goto L_0x007e
            java.lang.String r13 = r13.f8281b
            r12.put(r13, r0)
            goto L_0x007e
        L_0x0096:
            r11 = r12
        L_0x0097:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Z2.a.m(java.lang.String, java.lang.String, boolean):java.util.Map");
    }

    public final void n(String str) {
        C0389s0 s0Var = this.f6642a;
        b3.D d9 = s0Var.f8744n;
        C0389s0.i(d9);
        s0Var.f8741k.getClass();
        d9.n(SystemClock.elapsedRealtime(), str);
    }
}
