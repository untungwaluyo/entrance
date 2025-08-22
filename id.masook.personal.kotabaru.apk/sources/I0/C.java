package I0;

import L7.d;
import L7.i;
import L7.j;
import V7.l;
import com.google.android.gms.internal.measurement.C0540e2;
import f8.C0965v;
import f8.C0966w;
import io.sentry.internal.debugmeta.c;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import k8.C1377d;
import kotlin.jvm.internal.k;

public final class C extends androidx.lifecycle.C {

    /* renamed from: l  reason: collision with root package name */
    public final L f2153l;

    /* renamed from: m  reason: collision with root package name */
    public final c f2154m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f2155n;

    /* renamed from: o  reason: collision with root package name */
    public final T f2156o;

    /* renamed from: p  reason: collision with root package name */
    public final AtomicBoolean f2157p;

    /* renamed from: q  reason: collision with root package name */
    public final AtomicBoolean f2158q;

    /* renamed from: r  reason: collision with root package name */
    public final AtomicBoolean f2159r;

    /* renamed from: s  reason: collision with root package name */
    public final i f2160s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f2161t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f2162u;

    public C(L l5, c cVar, boolean z9, String[] strArr) {
        i iVar;
        this.f2153l = l5;
        this.f2154m = cVar;
        this.f2155n = z9;
        this.f2156o = new T(strArr, this);
        this.f2157p = new AtomicBoolean(true);
        this.f2158q = new AtomicBoolean(false);
        this.f2159r = new AtomicBoolean(false);
        if (!l5.n()) {
            iVar = j.f3822a;
        } else if (z9) {
            iVar = l5.f2200b;
            if (iVar == null) {
                k.m("transactionContext");
                throw null;
            }
        } else {
            C1377d dVar = l5.f2199a;
            if (dVar != null) {
                iVar = dVar.f20275a;
            } else {
                k.m("coroutineScope");
                throw null;
            }
        }
        this.f2160s = iVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0091, code lost:
        if (r7 == 0) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0093, code lost:
        r2.h(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0096, code lost:
        r2.f2158q.set(false);
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0087 A[LOOP:0: B:24:0x0072->B:30:0x0087, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b2 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0091 A[EDGE_INSN: B:46:0x0091->B:34:0x0091 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object l(I0.C r7, N7.c r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof I0.V
            if (r0 == 0) goto L_0x0016
            r0 = r8
            I0.V r0 = (I0.V) r0
            int r1 = r0.f2244h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f2244h = r1
            goto L_0x001b
        L_0x0016:
            I0.V r0 = new I0.V
            r0.<init>(r7, r8)
        L_0x001b:
            java.lang.Object r8 = r0.f2242f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f2244h
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r5) goto L_0x0034
            int r7 = r0.f2241e
            I0.C r2 = r0.f2240d
            com.bumptech.glide.c.p(r8)     // Catch:{ Exception -> 0x0032 }
            goto L_0x0072
        L_0x0030:
            r7 = move-exception
            goto L_0x009c
        L_0x0032:
            r7 = move-exception
            goto L_0x0089
        L_0x0034:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003c:
            com.bumptech.glide.c.p(r8)
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.f2159r
            boolean r8 = r8.compareAndSet(r4, r5)
            if (r8 == 0) goto L_0x0067
            I0.L r8 = r7.f2153l
            I0.n r8 = r8.j()
            java.lang.String r2 = "observer"
            I0.T r6 = r7.f2156o
            kotlin.jvm.internal.k.f(r6, r2)
            I0.r0 r2 = new I0.r0
            r2.<init>(r8, r6)
            boolean r2 = r8.a(r2)
            if (r2 == 0) goto L_0x0067
            I0.i r2 = new I0.i
            r2.<init>(r8, r3)
            v7.C1806a.l(r2)
        L_0x0067:
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.f2158q
            boolean r8 = r8.compareAndSet(r4, r5)
            r2 = r7
            if (r8 == 0) goto L_0x00a2
            r8 = r3
            r7 = 0
        L_0x0072:
            java.util.concurrent.atomic.AtomicBoolean r6 = r2.f2157p     // Catch:{ all -> 0x0030 }
            boolean r6 = r6.compareAndSet(r5, r4)     // Catch:{ all -> 0x0030 }
            if (r6 == 0) goto L_0x0091
            r0.f2240d = r2     // Catch:{ Exception -> 0x0032 }
            r0.f2241e = r5     // Catch:{ Exception -> 0x0032 }
            r0.f2244h = r5     // Catch:{ Exception -> 0x0032 }
            java.lang.Object r8 = r2.m(r0)     // Catch:{ Exception -> 0x0032 }
            if (r8 != r1) goto L_0x0087
            goto L_0x00b2
        L_0x0087:
            r7 = 1
            goto L_0x0072
        L_0x0089:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch:{ all -> 0x0030 }
            java.lang.String r0 = "Exception while computing database live data."
            r8.<init>(r0, r7)     // Catch:{ all -> 0x0030 }
            throw r8     // Catch:{ all -> 0x0030 }
        L_0x0091:
            if (r7 == 0) goto L_0x0096
            r2.h(r8)     // Catch:{ all -> 0x0030 }
        L_0x0096:
            java.util.concurrent.atomic.AtomicBoolean r8 = r2.f2158q
            r8.set(r4)
            goto L_0x00a3
        L_0x009c:
            java.util.concurrent.atomic.AtomicBoolean r8 = r2.f2158q
            r8.set(r4)
            throw r7
        L_0x00a2:
            r7 = 0
        L_0x00a3:
            if (r7 == 0) goto L_0x00b0
            java.util.concurrent.atomic.AtomicBoolean r7 = r2.f2157p
            boolean r7 = r7.get()
            if (r7 != 0) goto L_0x00ae
            goto L_0x00b0
        L_0x00ae:
            r7 = r2
            goto L_0x0067
        L_0x00b0:
            H7.r r1 = H7.r.f2055a
        L_0x00b2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.C.l(I0.C, N7.c):java.lang.Object");
    }

    public final void f() {
        c cVar = this.f2154m;
        cVar.getClass();
        ((Set) cVar.f18996c).add(this);
        C0966w.q(this.f2153l.i(), this.f2160s, (C0965v) null, new U(this, (d) null), 2);
    }

    public final void g() {
        c cVar = this.f2154m;
        cVar.getClass();
        ((Set) cVar.f18996c).remove(this);
    }

    public final Object m(V v9) {
        switch (this.f2161t) {
            case 0:
                return ((Callable) this.f2162u).call();
            default:
                return C0540e2.y(this.f2153l, v9, (l) this.f2162u, true, this.f2155n);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C(L l5, c cVar, boolean z9, String[] strArr, Callable callable) {
        this(l5, cVar, z9, strArr);
        this.f2161t = 0;
        k.f(cVar, "container");
        this.f2162u = callable;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C(L l5, c cVar, String[] strArr, l lVar) {
        this(l5, cVar, false, strArr);
        this.f2161t = 1;
        k.f(cVar, "container");
        this.f2162u = lVar;
    }
}
