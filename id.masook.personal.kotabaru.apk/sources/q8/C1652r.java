package q8;

import I8.C0110j;
import a.C0252a;
import d8.k;
import java.util.ArrayList;
import java.util.List;
import r8.C1683e;

/* renamed from: q8.r  reason: case insensitive filesystem */
public final class C1652r extends C1625I {

    /* renamed from: d  reason: collision with root package name */
    public static final C1659y f22606d = C0252a.r("application/x-www-form-urlencoded");

    /* renamed from: b  reason: collision with root package name */
    public final List f22607b;

    /* renamed from: c  reason: collision with root package name */
    public final List f22608c;

    static {
        k kVar = C1659y.f22632e;
    }

    public C1652r(ArrayList arrayList, ArrayList arrayList2) {
        kotlin.jvm.internal.k.f(arrayList, "encodedNames");
        kotlin.jvm.internal.k.f(arrayList2, "encodedValues");
        this.f22607b = C1683e.k(arrayList);
        this.f22608c = C1683e.k(arrayList2);
    }

    public final long a() {
        return e((C0110j) null, true);
    }

    public final C1659y b() {
        return f22606d;
    }

    public final void d(C0110j jVar) {
        e(jVar, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: I8.i} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long e(I8.C0110j r5, boolean r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L_0x0008
            I8.i r5 = new I8.i
            r5.<init>()
            goto L_0x000f
        L_0x0008:
            kotlin.jvm.internal.k.c(r5)
            I8.i r5 = r5.F()
        L_0x000f:
            java.util.List r0 = r4.f22607b
            int r1 = r0.size()
            r2 = 0
        L_0x0016:
            if (r2 >= r1) goto L_0x003b
            if (r2 <= 0) goto L_0x001f
            r3 = 38
            r5.H0(r3)
        L_0x001f:
            java.lang.Object r3 = r0.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            r5.L0(r3)
            r3 = 61
            r5.H0(r3)
            java.util.List r3 = r4.f22608c
            java.lang.Object r3 = r3.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            r5.L0(r3)
            int r2 = r2 + 1
            goto L_0x0016
        L_0x003b:
            if (r6 == 0) goto L_0x0043
            long r0 = r5.f2893b
            r5.b()
            goto L_0x0045
        L_0x0043:
            r0 = 0
        L_0x0045:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.C1652r.e(I8.j, boolean):long");
    }
}
