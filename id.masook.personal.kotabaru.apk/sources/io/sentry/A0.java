package io.sentry;

import V1.c;
import com.google.android.gms.internal.measurement.A1;
import g6.C1006w;
import io.sentry.exception.a;
import io.sentry.hints.d;
import io.sentry.protocol.A;
import io.sentry.protocol.C1241d;
import io.sentry.protocol.E;
import io.sentry.protocol.r;
import io.sentry.protocol.s;
import java.io.Closeable;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import k4.u0;

public final class A0 implements A, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final m2 f17959a;

    /* renamed from: b  reason: collision with root package name */
    public final C1219j1 f17960b;

    /* renamed from: c  reason: collision with root package name */
    public final C1006w f17961c;

    /* renamed from: d  reason: collision with root package name */
    public volatile I f17962d = null;

    public A0(m2 m2Var) {
        u0.y(m2Var, "The SentryOptions is required.");
        this.f17959a = m2Var;
        B0 b02 = new B0(m2Var);
        this.f17961c = new C1006w((Object) b02);
        this.f17960b = new C1219j1(b02, m2Var);
    }

    public final o2 a(o2 o2Var, F f9) {
        if (o2Var.f17970h == null) {
            o2Var.f17970h = "java";
        }
        if (e(o2Var, f9)) {
            d(o2Var);
            r rVar = this.f17959a.getSessionReplay().f19316k;
            if (rVar != null) {
                o2Var.f17965c = rVar;
            }
        }
        return o2Var;
    }

    public final A b(A a3, F f9) {
        if (a3.f17970h == null) {
            a3.f17970h = "java";
        }
        C1241d a7 = C1241d.a(a3.f17975n, this.f17959a);
        if (a7 != null) {
            a3.f17975n = a7;
        }
        if (e(a3, f9)) {
            d(a3);
        }
        return a3;
    }

    public final M1 c(M1 m12, F f9) {
        ArrayList arrayList;
        ArrayList<s> arrayList2;
        ArrayList arrayList3;
        if (m12.f17970h == null) {
            m12.f17970h = "java";
        }
        a aVar = m12.j;
        if (aVar != null) {
            C1006w wVar = this.f17961c;
            wVar.getClass();
            AtomicInteger atomicInteger = new AtomicInteger(-1);
            HashSet hashSet = new HashSet();
            ArrayDeque arrayDeque = new ArrayDeque();
            wVar.h(aVar, atomicInteger, hashSet, arrayDeque, (String) null);
            m12.f18123t = new c((List) new ArrayList(arrayDeque));
        }
        C1241d dVar = m12.f17975n;
        m2 m2Var = this.f17959a;
        C1241d a3 = C1241d.a(dVar, m2Var);
        if (a3 != null) {
            m12.f17975n = a3;
        }
        Map a7 = m2Var.getModulesLoader().a();
        if (a7 != null) {
            AbstractMap abstractMap = m12.f18127y;
            if (abstractMap == null) {
                m12.f18127y = new HashMap(a7);
            } else {
                abstractMap.putAll(a7);
            }
        }
        if (e(m12, f9)) {
            d(m12);
            c cVar = m12.f18122s;
            if (cVar != null) {
                arrayList = cVar.f5900a;
            } else {
                arrayList = null;
            }
            if (arrayList == null) {
                c cVar2 = m12.f18123t;
                if (cVar2 == null) {
                    arrayList2 = null;
                } else {
                    arrayList2 = cVar2.f5900a;
                }
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    arrayList3 = null;
                } else {
                    arrayList3 = null;
                    for (s sVar : arrayList2) {
                        if (!(sVar.f19247f == null || sVar.f19245d == null)) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(sVar.f19245d);
                        }
                    }
                }
                boolean isAttachThreads = m2Var.isAttachThreads();
                boolean z9 = false;
                C1219j1 j1Var = this.f17960b;
                if (!isAttachThreads) {
                    if (!io.sentry.hints.a.class.isInstance(A1.m(f9))) {
                        if (m2Var.isAttachStacktrace() && (arrayList2 == null || arrayList2.isEmpty())) {
                            if (!d.class.isInstance(A1.m(f9))) {
                                j1Var.getClass();
                                HashMap hashMap = new HashMap();
                                Thread currentThread = Thread.currentThread();
                                hashMap.put(currentThread, currentThread.getStackTrace());
                                m12.f18122s = new c((List) j1Var.G(hashMap, (ArrayList) null, false));
                            }
                        }
                    }
                }
                Object m4 = A1.m(f9);
                if (m4 instanceof io.sentry.hints.a) {
                    z9 = ((io.sentry.hints.a) m4).c();
                }
                j1Var.getClass();
                m12.f18122s = new c((List) j1Var.G(Thread.getAllStackTraces(), arrayList3, z9));
            }
        }
        return m12;
    }

    public final void close() {
        if (this.f17962d != null) {
            this.f17962d.f18086f.shutdown();
        }
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [io.sentry.protocol.E, java.lang.Object] */
    public final void d(A1 a12) {
        if (a12.f17968f == null) {
            a12.f17968f = this.f17959a.getRelease();
        }
        if (a12.f17969g == null) {
            a12.f17969g = this.f17959a.getEnvironment();
        }
        if (a12.f17972k == null) {
            a12.f17972k = this.f17959a.getServerName();
        }
        if (this.f17959a.isAttachServerName() && a12.f17972k == null) {
            if (this.f17962d == null) {
                if (I.f18080i == null) {
                    C1245q a3 = I.j.a();
                    try {
                        if (I.f18080i == null) {
                            I.f18080i = new I();
                        }
                        a3.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                }
                this.f17962d = I.f18080i;
            }
            if (this.f17962d != null) {
                I i6 = this.f17962d;
                if (i6.f18083c < System.currentTimeMillis() && i6.f18084d.compareAndSet(false, true)) {
                    i6.a();
                }
                a12.f17972k = i6.f18082b;
            }
        }
        if (a12.f17973l == null) {
            a12.f17973l = this.f17959a.getDist();
        }
        if (a12.f17965c == null) {
            a12.f17965c = this.f17959a.getSdkVersion();
        }
        AbstractMap abstractMap = a12.f17967e;
        m2 m2Var = this.f17959a;
        if (abstractMap == null) {
            a12.f17967e = new HashMap(new HashMap(m2Var.getTags()));
        } else {
            for (Map.Entry next : m2Var.getTags().entrySet()) {
                if (!a12.f17967e.containsKey(next.getKey())) {
                    a12.b((String) next.getKey(), (String) next.getValue());
                }
            }
        }
        E e9 = a12.f17971i;
        E e10 = e9;
        if (e9 == null) {
            ? obj = new Object();
            a12.f17971i = obj;
            e10 = obj;
        }
        if (e10.f19097d == null && this.f17959a.isSendDefaultPii()) {
            e10.f19097d = "{{auto}}";
            return;
        }
        return;
        throw th;
    }

    public final boolean e(A1 a12, F f9) {
        if (A1.E(f9)) {
            return true;
        }
        this.f17959a.getLogger().h(S1.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", a12.f17963a);
        return false;
    }
}
