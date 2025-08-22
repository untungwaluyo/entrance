package androidx.lifecycle;

import A6.i;
import D8.a;
import F3.e;
import I7.t;
import J7.g;
import K5.h;
import K5.y;
import P0.b;
import V7.l;
import android.os.Bundle;
import b3.C;
import d4.C0846b;
import f8.C0965v;
import f8.C0966w;
import f8.F;
import f8.l0;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import k8.o;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;
import r.C1666f;
import s0.M;
import w0.C1808a;
import w0.c;
import z4.d;

public abstract class Q {

    /* renamed from: a  reason: collision with root package name */
    public static final d f7589a = new d(18);

    /* renamed from: b  reason: collision with root package name */
    public static final e f7590b = new e(19);

    /* renamed from: c  reason: collision with root package name */
    public static final C0846b f7591c = new C0846b(19);

    /* renamed from: d  reason: collision with root package name */
    public static final C f7592d = new C(29);

    /* renamed from: e  reason: collision with root package name */
    public static final d f7593e = new d(19);

    public static final void a(X x, h hVar, C0324x xVar) {
        k.f(hVar, "registry");
        k.f(xVar, "lifecycle");
        O o5 = (O) x.c("androidx.lifecycle.savedstate.vm.tag");
        if (o5 != null && !o5.f7577c) {
            o5.b(hVar, xVar);
            C0316o oVar = xVar.f7642d;
            if (oVar == C0316o.f7627b || oVar.compareTo(C0316o.f7629d) >= 0) {
                hVar.I();
            } else {
                xVar.a(new C0308g(hVar, xVar));
            }
        }
    }

    /* JADX WARNING: type inference failed for: r4v6, types: [java.lang.Object, androidx.lifecycle.N] */
    /* JADX WARNING: type inference failed for: r3v3, types: [java.lang.Object, androidx.lifecycle.N] */
    public static N b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            ? obj = new Object();
            new LinkedHashMap();
            obj.f7574a = new a((Map) t.f2837a);
            return obj;
        }
        ClassLoader classLoader = N.class.getClassLoader();
        k.c(classLoader);
        bundle.setClassLoader(classLoader);
        g gVar = new g(bundle.size());
        for (String next : bundle.keySet()) {
            k.c(next);
            gVar.put(next, bundle.get(next));
        }
        g b9 = gVar.b();
        ? obj2 = new Object();
        new LinkedHashMap();
        obj2.f7574a = new a((Map) b9);
        return obj2;
    }

    public static final N c(c cVar) {
        S s3;
        d dVar = f7589a;
        LinkedHashMap linkedHashMap = cVar.f23803a;
        P0.e eVar = (P0.e) linkedHashMap.get(dVar);
        if (eVar != null) {
            b0 b0Var = (b0) linkedHashMap.get(f7590b);
            if (b0Var != null) {
                Bundle bundle = (Bundle) linkedHashMap.get(f7591c);
                String str = (String) linkedHashMap.get(f7593e);
                if (str != null) {
                    P0.d y8 = eVar.a().y();
                    Bundle bundle2 = null;
                    if (y8 instanceof S) {
                        s3 = (S) y8;
                    } else {
                        s3 = null;
                    }
                    if (s3 != null) {
                        LinkedHashMap linkedHashMap2 = f(b0Var).f7598b;
                        N n5 = (N) linkedHashMap2.get(str);
                        if (n5 != null) {
                            return n5;
                        }
                        s3.b();
                        Bundle bundle3 = s3.f7596c;
                        if (bundle3 != null && bundle3.containsKey(str)) {
                            Bundle bundle4 = bundle3.getBundle(str);
                            if (bundle4 == null) {
                                bundle4 = com.bumptech.glide.c.c((H7.g[]) Arrays.copyOf(new H7.g[0], 0));
                            }
                            bundle3.remove(str);
                            if (bundle3.isEmpty()) {
                                s3.f7596c = null;
                            }
                            bundle2 = bundle4;
                        }
                        N b9 = b(bundle2, bundle);
                        linkedHashMap2.put(str, b9);
                        return b9;
                    }
                    throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    public static final void d(P0.e eVar) {
        C0316o oVar = eVar.h().f7642d;
        if (oVar != C0316o.f7627b && oVar != C0316o.f7628c) {
            throw new IllegalArgumentException("Failed requirement.");
        } else if (eVar.a().y() == null) {
            S s3 = new S(eVar.a(), (b0) eVar);
            eVar.a().F("androidx.lifecycle.internal.SavedStateHandlesProvider", s3);
            eVar.h().a(new b(s3, 2));
        }
    }

    public static final C0318q e(M m4) {
        C0318q qVar;
        m4.c();
        C0324x xVar = m4.f22975c;
        k.f(xVar, "<this>");
        loop0:
        while (true) {
            K4.c cVar = xVar.f7639a;
            qVar = (C0318q) ((AtomicReference) cVar.f3545b).get();
            if (qVar != null) {
                break;
            }
            l0 d9 = C0966w.d();
            m8.e eVar = F.f16199a;
            qVar = new C0318q(xVar, Q2.e.w(d9, o.f20302a.f16801e));
            AtomicReference atomicReference = (AtomicReference) cVar.f3545b;
            while (true) {
                if (atomicReference.compareAndSet((Object) null, qVar)) {
                    m8.e eVar2 = F.f16199a;
                    C0966w.q(qVar, o.f20302a.f16801e, (C0965v) null, new C0317p(qVar, (L7.d) null), 2);
                    break loop0;
                } else if (atomicReference.get() != null) {
                }
            }
        }
        return qVar;
    }

    public static final T f(b0 b0Var) {
        w0.b bVar;
        P p5 = new P(0);
        if (b0Var instanceof C0311j) {
            bVar = ((C0311j) b0Var).e();
        } else {
            bVar = C1808a.f23802b;
        }
        k.f(bVar, "extras");
        a0 f9 = b0Var.f();
        k.f(f9, "store");
        return (T) new C1613b(f9, p5, bVar).m(u.a(T.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:6|7|8|9|10|11) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x001a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final x0.C1835a g(androidx.lifecycle.X r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.k.f(r4, r0)
            b3.C r0 = f7592d
            monitor-enter(r0)
            java.lang.String r1 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            java.lang.AutoCloseable r1 = r4.c(r1)     // Catch:{ all -> 0x002e }
            x0.a r1 = (x0.C1835a) r1     // Catch:{ all -> 0x002e }
            if (r1 != 0) goto L_0x0030
            L7.j r1 = L7.j.f3822a     // Catch:{ all -> 0x002e }
            m8.e r2 = f8.F.f16199a     // Catch:{ f | IllegalStateException -> 0x001a }
            g8.d r2 = k8.o.f20302a     // Catch:{ f | IllegalStateException -> 0x001a }
            g8.d r1 = r2.f16801e     // Catch:{ f | IllegalStateException -> 0x001a }
        L_0x001a:
            x0.a r2 = new x0.a     // Catch:{ all -> 0x002e }
            f8.l0 r3 = f8.C0966w.d()     // Catch:{ all -> 0x002e }
            L7.i r1 = r1.o(r3)     // Catch:{ all -> 0x002e }
            r2.<init>(r1)     // Catch:{ all -> 0x002e }
            java.lang.String r1 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            r4.a(r1, r2)     // Catch:{ all -> 0x002e }
            r1 = r2
            goto L_0x0030
        L_0x002e:
            r4 = move-exception
            goto L_0x0032
        L_0x0030:
            monitor-exit(r0)
            return r1
        L_0x0032:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.Q.g(androidx.lifecycle.X):x0.a");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r4v4, types: [androidx.lifecycle.E, androidx.lifecycle.C] */
    public static final E h(F f9, l lVar) {
        E e9;
        ? obj = new Object();
        Object obj2 = f9.f7562e;
        Object obj3 = C.f7557k;
        if (obj2 != obj3) {
            Object obj4 = f9.f7562e;
            Object obj5 = null;
            if (obj4 == obj3) {
                obj4 = null;
            }
            C c9 = (C) lVar.invoke(obj4);
            if (c9 == null || c9.f7562e == obj3) {
                e9 = new E();
            } else {
                Object obj6 = c9.f7562e;
                if (obj6 != obj3) {
                    obj5 = obj6;
                }
                ? c10 = new C(obj5);
                c10.f7570l = new C1666f();
                e9 = c10;
            }
        } else {
            e9 = new E();
        }
        e9.l(f9, new i(new y(lVar, obj, e9, 1), 16));
        return e9;
    }
}
