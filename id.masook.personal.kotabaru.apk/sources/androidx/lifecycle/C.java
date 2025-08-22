package androidx.lifecycle;

import A1.c;
import E2.e;
import android.os.Looper;
import java.util.Iterator;
import java.util.Map;
import q.a;
import r.C1662b;
import r.C1663c;
import r.C1664d;
import r.C1666f;

public abstract class C {

    /* renamed from: k  reason: collision with root package name */
    public static final Object f7557k = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Object f7558a;

    /* renamed from: b  reason: collision with root package name */
    public final C1666f f7559b;

    /* renamed from: c  reason: collision with root package name */
    public int f7560c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7561d;

    /* renamed from: e  reason: collision with root package name */
    public volatile Object f7562e;

    /* renamed from: f  reason: collision with root package name */
    public volatile Object f7563f;

    /* renamed from: g  reason: collision with root package name */
    public int f7564g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f7565h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f7566i;
    public final e j;

    public C(Object obj) {
        this.f7558a = new Object();
        this.f7559b = new C1666f();
        this.f7560c = 0;
        this.f7563f = f7557k;
        this.j = new e((Object) this, 11);
        this.f7562e = obj;
        this.f7564g = 0;
    }

    public static void a(String str) {
        a.q().f22242a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(c.k("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(B b9) {
        if (b9.f7554b) {
            if (!b9.e()) {
                b9.b(false);
                return;
            }
            int i6 = b9.f7555c;
            int i9 = this.f7564g;
            if (i6 < i9) {
                b9.f7555c = i9;
                b9.f7553a.a(this.f7562e);
            }
        }
    }

    public final void c(B b9) {
        if (this.f7565h) {
            this.f7566i = true;
            return;
        }
        this.f7565h = true;
        do {
            this.f7566i = false;
            if (b9 == null) {
                C1666f fVar = this.f7559b;
                fVar.getClass();
                C1664d dVar = new C1664d(fVar);
                fVar.f22653c.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((B) ((Map.Entry) dVar.next()).getValue());
                    if (this.f7566i) {
                        break;
                    }
                }
            } else {
                b(b9);
                b9 = null;
            }
        } while (this.f7566i);
        this.f7565h = false;
    }

    public final void d(C0322v vVar, G g5) {
        Object obj;
        a("observe");
        if (vVar.h().f7642d != C0316o.f7626a) {
            A a3 = new A(this, vVar, g5);
            C1666f fVar = this.f7559b;
            C1663c a7 = fVar.a(g5);
            if (a7 != null) {
                obj = a7.f22645b;
            } else {
                C1663c cVar = new C1663c(g5, a3);
                fVar.f22654d++;
                C1663c cVar2 = fVar.f22652b;
                if (cVar2 == null) {
                    fVar.f22651a = cVar;
                    fVar.f22652b = cVar;
                } else {
                    cVar2.f22646c = cVar;
                    cVar.f22647d = cVar2;
                    fVar.f22652b = cVar;
                }
                obj = null;
            }
            B b9 = (B) obj;
            if (b9 != null && !b9.d(vVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (b9 == null) {
                vVar.h().a(a3);
            }
        }
    }

    public final void e(G g5) {
        Object obj;
        a("observeForever");
        B b9 = new B(this, g5);
        C1666f fVar = this.f7559b;
        C1663c a3 = fVar.a(g5);
        if (a3 != null) {
            obj = a3.f22645b;
        } else {
            C1663c cVar = new C1663c(g5, b9);
            fVar.f22654d++;
            C1663c cVar2 = fVar.f22652b;
            if (cVar2 == null) {
                fVar.f22651a = cVar;
                fVar.f22652b = cVar;
            } else {
                cVar2.f22646c = cVar;
                cVar.f22647d = cVar2;
                fVar.f22652b = cVar;
            }
            obj = null;
        }
        B b10 = (B) obj;
        if (b10 instanceof A) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (b10 == null) {
            b9.b(true);
        }
    }

    public void f() {
    }

    public void g() {
    }

    public void h(Object obj) {
        boolean z9;
        synchronized (this.f7558a) {
            if (this.f7563f == f7557k) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.f7563f = obj;
        }
        if (z9) {
            a.q().r(this.j);
        }
    }

    public final void i(G g5) {
        a("removeObserver");
        B b9 = (B) this.f7559b.b(g5);
        if (b9 != null) {
            b9.c();
            b9.b(false);
        }
    }

    public final void j(C0322v vVar) {
        a("removeObservers");
        Iterator it = this.f7559b.iterator();
        while (true) {
            C1662b bVar = (C1662b) it;
            if (bVar.hasNext()) {
                Map.Entry entry = (Map.Entry) bVar.next();
                if (((B) entry.getValue()).d(vVar)) {
                    i((G) entry.getKey());
                }
            } else {
                return;
            }
        }
    }

    public void k(Object obj) {
        a("setValue");
        this.f7564g++;
        this.f7562e = obj;
        c((B) null);
    }

    public C() {
        this.f7558a = new Object();
        this.f7559b = new C1666f();
        this.f7560c = 0;
        Object obj = f7557k;
        this.f7563f = obj;
        this.j = new e((Object) this, 11);
        this.f7562e = obj;
        this.f7564g = -1;
    }
}
