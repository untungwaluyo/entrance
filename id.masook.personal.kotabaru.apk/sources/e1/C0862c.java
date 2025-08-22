package e1;

import D8.a;
import I4.C0094h;
import I4.w;
import L1.c;
import L8.h;
import O3.b;
import V2.n;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import b3.C0367k1;
import c1.C0433b;
import c1.C0436e;
import c1.G;
import c1.I;
import d1.C0834a;
import d1.C0836c;
import d1.C0838e;
import d1.i;
import f8.X;
import f8.r;
import h1.C1026a;
import h1.C1027b;
import h1.C1028c;
import h1.C1034i;
import h1.p;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import l1.j;
import l1.q;

/* renamed from: e1.c  reason: case insensitive filesystem */
public final class C0862c implements C0838e, C1034i, C0834a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15835a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f15836b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final C0860a f15837c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f15838d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f15839e = new Object();

    /* renamed from: f  reason: collision with root package name */
    public final n f15840f = new n(new h((byte) 0, 26));

    /* renamed from: g  reason: collision with root package name */
    public final C0836c f15841g;

    /* renamed from: h  reason: collision with root package name */
    public final n f15842h;

    /* renamed from: i  reason: collision with root package name */
    public final C0433b f15843i;
    public final HashMap j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    public Boolean f15844k;

    /* renamed from: l  reason: collision with root package name */
    public final h1.n f15845l;

    /* renamed from: m  reason: collision with root package name */
    public final w f15846m;

    /* renamed from: n  reason: collision with root package name */
    public final c f15847n;

    static {
        G.c("GreedyScheduler");
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [L1.c, java.lang.Object] */
    public C0862c(Context context, C0433b bVar, a aVar, C0836c cVar, n nVar, w wVar) {
        this.f15835a = context;
        G g5 = bVar.f9006d;
        K4.c cVar2 = bVar.f9009g;
        this.f15837c = new C0860a(this, cVar2, g5);
        k.f(cVar2, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90);
        ? obj = new Object();
        obj.f3689b = cVar2;
        obj.f3690c = nVar;
        obj.f3688a = millis;
        obj.f3691d = new Object();
        obj.f3692e = new LinkedHashMap();
        this.f15847n = obj;
        this.f15846m = wVar;
        this.f15845l = new h1.n(aVar);
        this.f15843i = bVar;
        this.f15841g = cVar;
        this.f15842h = nVar;
    }

    public final void a(j jVar, boolean z9) {
        i w7 = this.f15840f.w(jVar);
        if (w7 != null) {
            this.f15847n.a(w7);
        }
        f(jVar);
        if (!z9) {
            synchronized (this.f15839e) {
                this.j.remove(jVar);
            }
        }
    }

    public final void b(String str) {
        Runnable runnable;
        if (this.f15844k == null) {
            this.f15844k = Boolean.valueOf(m1.i.a(this.f15835a, this.f15843i));
        }
        if (!this.f15844k.booleanValue()) {
            G.b().getClass();
            return;
        }
        if (!this.f15838d) {
            this.f15841g.a(this);
            this.f15838d = true;
        }
        G.b().getClass();
        C0860a aVar = this.f15837c;
        if (!(aVar == null || (runnable = (Runnable) aVar.f15832d.remove(str)) == null)) {
            ((Handler) aVar.f15830b.f3545b).removeCallbacks(runnable);
        }
        for (i iVar : this.f15840f.x(str)) {
            this.f15847n.a(iVar);
            n nVar = this.f15842h;
            nVar.getClass();
            nVar.A(iVar, -512);
        }
    }

    public final void c(q... qVarArr) {
        if (this.f15844k == null) {
            this.f15844k = Boolean.valueOf(m1.i.a(this.f15835a, this.f15843i));
        }
        if (!this.f15844k.booleanValue()) {
            G.b().getClass();
            return;
        }
        if (!this.f15838d) {
            this.f15841g.a(this);
            this.f15838d = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (q qVar : qVarArr) {
            if (!this.f15840f.d(b.l(qVar))) {
                long max = Math.max(qVar.a(), g(qVar));
                this.f15843i.f9006d.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (qVar.f20385b == I.f8974a) {
                    if (currentTimeMillis < max) {
                        C0860a aVar = this.f15837c;
                        if (aVar != null) {
                            HashMap hashMap = aVar.f15832d;
                            Runnable runnable = (Runnable) hashMap.remove(qVar.f20384a);
                            K4.c cVar = aVar.f15830b;
                            if (runnable != null) {
                                ((Handler) cVar.f3545b).removeCallbacks(runnable);
                            }
                            C0367k1 k1Var = new C0367k1((Object) aVar, (Object) qVar, 5);
                            hashMap.put(qVar.f20384a, k1Var);
                            aVar.f15831c.getClass();
                            ((Handler) cVar.f3545b).postDelayed(k1Var, max - System.currentTimeMillis());
                        }
                    } else if (qVar.c()) {
                        C0436e eVar = qVar.j;
                        int i6 = Build.VERSION.SDK_INT;
                        if (i6 >= 23 && eVar.f9021d) {
                            G b9 = G.b();
                            qVar.toString();
                            b9.getClass();
                        } else if (i6 < 24 || !eVar.a()) {
                            hashSet.add(qVar);
                            hashSet2.add(qVar.f20384a);
                        } else {
                            G b10 = G.b();
                            qVar.toString();
                            b10.getClass();
                        }
                    } else if (!this.f15840f.d(b.l(qVar))) {
                        G.b().getClass();
                        n nVar = this.f15840f;
                        nVar.getClass();
                        i B9 = nVar.B(b.l(qVar));
                        this.f15847n.c(B9);
                        n nVar2 = this.f15842h;
                        nVar2.getClass();
                        ((w) nVar2.f5931c).i(new C0094h(nVar2, B9, (Object) null, 6));
                    }
                }
            }
        }
        synchronized (this.f15839e) {
            try {
                if (!hashSet.isEmpty()) {
                    TextUtils.join(",", hashSet2);
                    G.b().getClass();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        q qVar2 = (q) it.next();
                        j l5 = b.l(qVar2);
                        if (!this.f15836b.containsKey(l5)) {
                            this.f15836b.put(l5, p.a(this.f15845l, qVar2, (r) this.f15846m.f2684c, this));
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final void d(q qVar, C1028c cVar) {
        j l5 = b.l(qVar);
        boolean z9 = cVar instanceof C1026a;
        n nVar = this.f15842h;
        c cVar2 = this.f15847n;
        n nVar2 = this.f15840f;
        if (!z9) {
            G b9 = G.b();
            l5.toString();
            b9.getClass();
            i w7 = nVar2.w(l5);
            if (w7 != null) {
                cVar2.a(w7);
                int i6 = ((C1027b) cVar).f16872a;
                nVar.getClass();
                nVar.A(w7, i6);
            }
        } else if (!nVar2.d(l5)) {
            G b10 = G.b();
            l5.toString();
            b10.getClass();
            i B9 = nVar2.B(l5);
            cVar2.c(B9);
            nVar.getClass();
            ((w) nVar.f5931c).i(new C0094h(nVar, B9, (Object) null, 6));
        }
    }

    public final boolean e() {
        return false;
    }

    public final void f(j jVar) {
        X x;
        synchronized (this.f15839e) {
            x = (X) this.f15836b.remove(jVar);
        }
        if (x != null) {
            G b9 = G.b();
            Objects.toString(jVar);
            b9.getClass();
            x.a((CancellationException) null);
        }
    }

    public final long g(q qVar) {
        long max;
        synchronized (this.f15839e) {
            try {
                j l5 = b.l(qVar);
                C0861b bVar = (C0861b) this.j.get(l5);
                if (bVar == null) {
                    int i6 = qVar.f20393k;
                    this.f15843i.f9006d.getClass();
                    bVar = new C0861b(i6, System.currentTimeMillis());
                    this.j.put(l5, bVar);
                }
                max = (((long) Math.max((qVar.f20393k - bVar.f15833a) - 5, 0)) * 30000) + bVar.f15834b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return max;
    }
}
