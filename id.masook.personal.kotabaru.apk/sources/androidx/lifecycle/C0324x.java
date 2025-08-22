package androidx.lifecycle;

import K4.c;
import P0.b;
import android.os.Looper;
import i8.C1127F;
import j8.C1305c;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import q.a;
import r.C1661a;
import r.C1662b;
import r.C1663c;
import r.C1664d;

/* renamed from: androidx.lifecycle.x  reason: case insensitive filesystem */
public final class C0324x {

    /* renamed from: a  reason: collision with root package name */
    public c f7639a = new c(20);

    /* renamed from: b  reason: collision with root package name */
    public final boolean f7640b = true;

    /* renamed from: c  reason: collision with root package name */
    public C1661a f7641c = new C1661a();

    /* renamed from: d  reason: collision with root package name */
    public C0316o f7642d;

    /* renamed from: e  reason: collision with root package name */
    public final WeakReference f7643e;

    /* renamed from: f  reason: collision with root package name */
    public int f7644f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f7645g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f7646h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f7647i;
    public final C1127F j;

    public C0324x(C0322v vVar) {
        C0316o oVar = C0316o.f7627b;
        this.f7642d = oVar;
        this.f7647i = new ArrayList();
        this.f7643e = new WeakReference(vVar);
        this.j = new C1127F(oVar);
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [androidx.lifecycle.w, java.lang.Object] */
    public final void a(C0321u uVar) {
        C0320t tVar;
        C0322v vVar;
        ArrayList arrayList = this.f7647i;
        Object obj = null;
        k.f(uVar, "observer");
        c("addObserver");
        C0316o oVar = this.f7642d;
        C0316o oVar2 = C0316o.f7626a;
        if (oVar != oVar2) {
            oVar2 = C0316o.f7627b;
        }
        ? obj2 = new Object();
        HashMap hashMap = C0325y.f7648a;
        boolean z9 = uVar instanceof C0320t;
        boolean z10 = uVar instanceof DefaultLifecycleObserver;
        boolean z11 = false;
        if (z9 && z10) {
            tVar = new C0308g((DefaultLifecycleObserver) uVar, (C0320t) uVar);
        } else if (z10) {
            tVar = new C0308g((DefaultLifecycleObserver) uVar, (C0320t) null);
        } else if (z9) {
            tVar = (C0320t) uVar;
        } else {
            Class<?> cls = uVar.getClass();
            if (C0325y.b(cls) == 2) {
                Object obj3 = C0325y.f7649b.get(cls);
                k.c(obj3);
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    C0310i[] iVarArr = new C0310i[size];
                    if (size <= 0) {
                        tVar = new b(iVarArr, 1);
                    } else {
                        C0325y.a((Constructor) list.get(0), uVar);
                        throw null;
                    }
                } else {
                    C0325y.a((Constructor) list.get(0), uVar);
                    throw null;
                }
            } else {
                tVar = new C0308g(uVar);
            }
        }
        obj2.f7638b = tVar;
        obj2.f7637a = oVar2;
        C1661a aVar = this.f7641c;
        C1663c a3 = aVar.a(uVar);
        if (a3 != null) {
            obj = a3.f22645b;
        } else {
            HashMap hashMap2 = aVar.f22640e;
            C1663c cVar = new C1663c(uVar, obj2);
            aVar.f22654d++;
            C1663c cVar2 = aVar.f22652b;
            if (cVar2 == null) {
                aVar.f22651a = cVar;
                aVar.f22652b = cVar;
            } else {
                cVar2.f22646c = cVar;
                cVar.f22647d = cVar2;
                aVar.f22652b = cVar;
            }
            hashMap2.put(uVar, cVar);
        }
        if (((C0323w) obj) == null && (vVar = (C0322v) this.f7643e.get()) != null) {
            if (this.f7644f != 0 || this.f7645g) {
                z11 = true;
            }
            C0316o b9 = b(uVar);
            this.f7644f++;
            while (obj2.f7637a.compareTo(b9) < 0 && this.f7641c.f22640e.containsKey(uVar)) {
                arrayList.add(obj2.f7637a);
                C0313l lVar = C0315n.Companion;
                C0316o oVar3 = obj2.f7637a;
                lVar.getClass();
                C0315n a7 = C0313l.a(oVar3);
                if (a7 != null) {
                    obj2.a(vVar, a7);
                    arrayList.remove(arrayList.size() - 1);
                    b9 = b(uVar);
                } else {
                    throw new IllegalStateException("no event up from " + obj2.f7637a);
                }
            }
            if (!z11) {
                h();
            }
            this.f7644f--;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: androidx.lifecycle.o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.lifecycle.C0316o b(androidx.lifecycle.C0321u r4) {
        /*
            r3 = this;
            r.a r0 = r3.f7641c
            java.util.HashMap r0 = r0.f22640e
            boolean r1 = r0.containsKey(r4)
            r2 = 0
            if (r1 == 0) goto L_0x0014
            java.lang.Object r4 = r0.get(r4)
            r.c r4 = (r.C1663c) r4
            r.c r4 = r4.f22647d
            goto L_0x0015
        L_0x0014:
            r4 = r2
        L_0x0015:
            if (r4 == 0) goto L_0x001e
            java.lang.Object r4 = r4.f22645b
            androidx.lifecycle.w r4 = (androidx.lifecycle.C0323w) r4
            androidx.lifecycle.o r4 = r4.f7637a
            goto L_0x001f
        L_0x001e:
            r4 = r2
        L_0x001f:
            java.util.ArrayList r0 = r3.f7647i
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0034
            int r1 = r0.size()
            int r1 = r1 + -1
            java.lang.Object r0 = r0.get(r1)
            r2 = r0
            androidx.lifecycle.o r2 = (androidx.lifecycle.C0316o) r2
        L_0x0034:
            androidx.lifecycle.o r0 = r3.f7642d
            java.lang.String r1 = "state1"
            kotlin.jvm.internal.k.f(r0, r1)
            if (r4 == 0) goto L_0x0044
            int r1 = r4.compareTo(r0)
            if (r1 >= 0) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r4 = r0
        L_0x0045:
            if (r2 == 0) goto L_0x004e
            int r0 = r2.compareTo(r4)
            if (r0 >= 0) goto L_0x004e
            goto L_0x004f
        L_0x004e:
            r2 = r4
        L_0x004f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0324x.b(androidx.lifecycle.u):androidx.lifecycle.o");
    }

    public final void c(String str) {
        if (this.f7640b) {
            a.q().f22242a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(A1.c.k("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(C0315n nVar) {
        k.f(nVar, "event");
        c("handleLifecycleEvent");
        e(nVar.a());
    }

    public final void e(C0316o oVar) {
        if (this.f7642d != oVar) {
            C0322v vVar = (C0322v) this.f7643e.get();
            C0316o oVar2 = this.f7642d;
            k.f(oVar2, "current");
            C0316o oVar3 = C0316o.f7627b;
            C0316o oVar4 = C0316o.f7626a;
            if (oVar2 == oVar3 && oVar == oVar4) {
                throw new IllegalStateException(("State must be at least '" + C0316o.f7628c + "' to be moved to '" + oVar + "' in component " + vVar).toString());
            } else if (oVar2 != oVar4 || oVar2 == oVar) {
                this.f7642d = oVar;
                if (this.f7645g || this.f7644f != 0) {
                    this.f7646h = true;
                    return;
                }
                this.f7645g = true;
                h();
                this.f7645g = false;
                if (this.f7642d == oVar4) {
                    this.f7641c = new C1661a();
                }
            } else {
                throw new IllegalStateException(("State is '" + oVar4 + "' and cannot be moved to `" + oVar + "` in component " + vVar).toString());
            }
        }
    }

    public final void f(C0321u uVar) {
        k.f(uVar, "observer");
        c("removeObserver");
        this.f7641c.b(uVar);
    }

    public final void g() {
        C0316o oVar = C0316o.f7628c;
        c("setCurrentState");
        e(oVar);
    }

    public final void h() {
        C0315n nVar;
        C0322v vVar = (C0322v) this.f7643e.get();
        if (vVar != null) {
            while (true) {
                C1661a aVar = this.f7641c;
                if (aVar.f22654d != 0) {
                    C1663c cVar = aVar.f22651a;
                    k.c(cVar);
                    C0316o oVar = ((C0323w) cVar.f22645b).f7637a;
                    C1663c cVar2 = this.f7641c.f22652b;
                    k.c(cVar2);
                    C0316o oVar2 = ((C0323w) cVar2.f22645b).f7637a;
                    if (oVar == oVar2 && this.f7642d == oVar2) {
                        break;
                    }
                    this.f7646h = false;
                    C0316o oVar3 = this.f7642d;
                    C1663c cVar3 = this.f7641c.f22651a;
                    k.c(cVar3);
                    if (oVar3.compareTo(((C0323w) cVar3.f22645b).f7637a) < 0) {
                        C1661a aVar2 = this.f7641c;
                        C1662b bVar = new C1662b(aVar2.f22652b, aVar2.f22651a, 1);
                        aVar2.f22653c.put(bVar, Boolean.FALSE);
                        while (bVar.hasNext() && !this.f7646h) {
                            Map.Entry entry = (Map.Entry) bVar.next();
                            k.c(entry);
                            C0321u uVar = (C0321u) entry.getKey();
                            C0323w wVar = (C0323w) entry.getValue();
                            while (wVar.f7637a.compareTo(this.f7642d) > 0 && !this.f7646h && this.f7641c.f22640e.containsKey(uVar)) {
                                C0313l lVar = C0315n.Companion;
                                C0316o oVar4 = wVar.f7637a;
                                lVar.getClass();
                                k.f(oVar4, "state");
                                int ordinal = oVar4.ordinal();
                                if (ordinal == 2) {
                                    nVar = C0315n.ON_DESTROY;
                                } else if (ordinal == 3) {
                                    nVar = C0315n.ON_STOP;
                                } else if (ordinal != 4) {
                                    nVar = null;
                                } else {
                                    nVar = C0315n.ON_PAUSE;
                                }
                                if (nVar != null) {
                                    this.f7647i.add(nVar.a());
                                    wVar.a(vVar, nVar);
                                    ArrayList arrayList = this.f7647i;
                                    arrayList.remove(arrayList.size() - 1);
                                } else {
                                    throw new IllegalStateException("no event down from " + wVar.f7637a);
                                }
                            }
                        }
                    }
                    C1663c cVar4 = this.f7641c.f22652b;
                    if (!this.f7646h && cVar4 != null && this.f7642d.compareTo(((C0323w) cVar4.f22645b).f7637a) > 0) {
                        C1661a aVar3 = this.f7641c;
                        aVar3.getClass();
                        C1664d dVar = new C1664d(aVar3);
                        aVar3.f22653c.put(dVar, Boolean.FALSE);
                        while (dVar.hasNext() && !this.f7646h) {
                            Map.Entry entry2 = (Map.Entry) dVar.next();
                            C0321u uVar2 = (C0321u) entry2.getKey();
                            C0323w wVar2 = (C0323w) entry2.getValue();
                            while (wVar2.f7637a.compareTo(this.f7642d) < 0 && !this.f7646h && this.f7641c.f22640e.containsKey(uVar2)) {
                                this.f7647i.add(wVar2.f7637a);
                                C0313l lVar2 = C0315n.Companion;
                                C0316o oVar5 = wVar2.f7637a;
                                lVar2.getClass();
                                C0315n a3 = C0313l.a(oVar5);
                                if (a3 != null) {
                                    wVar2.a(vVar, a3);
                                    ArrayList arrayList2 = this.f7647i;
                                    arrayList2.remove(arrayList2.size() - 1);
                                } else {
                                    throw new IllegalStateException("no event up from " + wVar2.f7637a);
                                }
                            }
                        }
                    }
                } else {
                    break;
                }
            }
            this.f7646h = false;
            Object obj = this.f7642d;
            C1127F f9 = this.j;
            f9.getClass();
            if (obj == null) {
                obj = C1305c.f19737b;
            }
            f9.i((Object) null, obj);
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
    }
}
