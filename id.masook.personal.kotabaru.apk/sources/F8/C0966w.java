package f8;

import H7.r;
import I0.C0053j;
import K0.n;
import K0.o;
import L7.b;
import L7.d;
import L7.f;
import L7.g;
import L7.i;
import L7.j;
import O2.a;
import Q2.e;
import V7.p;
import c1.K;
import com.bumptech.glide.c;
import e8.C0879a;
import e8.C0880b;
import e8.C0881c;
import g8.C1012b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import k8.C1375b;
import k8.C1377d;
import k8.u;
import kotlin.jvm.internal.k;
import l1.C1393f;

/* renamed from: f8.w  reason: case insensitive filesystem */
public abstract class C0966w {

    /* renamed from: a  reason: collision with root package name */
    public static final u f16281a = new u("RESUME_TOKEN", 0);

    /* renamed from: b  reason: collision with root package name */
    public static final u f16282b = new u("REMOVED_TASK", 0);

    /* renamed from: c  reason: collision with root package name */
    public static final u f16283c = new u("CLOSED_EMPTY", 0);

    /* renamed from: d  reason: collision with root package name */
    public static final u f16284d = new u("COMPLETING_ALREADY", 0);

    /* renamed from: e  reason: collision with root package name */
    public static final u f16285e = new u("COMPLETING_WAITING_CHILDREN", 0);

    /* renamed from: f  reason: collision with root package name */
    public static final u f16286f = new u("COMPLETING_RETRY", 0);

    /* renamed from: g  reason: collision with root package name */
    public static final u f16287g = new u("TOO_LATE_TO_CANCEL", 0);

    /* renamed from: h  reason: collision with root package name */
    public static final u f16288h = new u("SEALED", 0);

    /* renamed from: i  reason: collision with root package name */
    public static final I f16289i = new I(false);
    public static final I j = new I(true);

    public static final Object A(long j5, o oVar, n nVar) {
        boolean z9;
        long j9;
        boolean z10;
        long j10 = j5;
        int i6 = C0879a.f15903d;
        if (j10 > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            long n5 = a.n(999999, C0881c.NANOSECONDS);
            if (C0879a.c(j5)) {
                if (C0879a.c(n5) && (n5 ^ j10) < 0) {
                    throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
                }
            } else if (C0879a.c(n5)) {
                j10 = n5;
            } else {
                int i9 = ((int) j10) & 1;
                if (i9 == (((int) n5) & 1)) {
                    long j11 = (j10 >> 1) + (n5 >> 1);
                    if (i9 == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        if (-4611686018426999999L > j11 || j11 >= 4611686018427000000L) {
                            j10 = a.d(j11 / ((long) 1000000));
                        } else {
                            j10 = j11 << 1;
                            int i10 = C0880b.f15905a;
                        }
                    } else if (-4611686018426L > j11 || j11 >= 4611686018427L) {
                        j10 = a.d(C1393f.f(j11, -4611686018427387903L, 4611686018427387903L));
                    } else {
                        j10 = (j11 * ((long) 1000000)) << 1;
                        int i11 = C0880b.f15905a;
                    }
                } else {
                    j10 = i9 == 1 ? C0879a.a(j10 >> 1, n5 >> 1) : C0879a.a(n5 >> 1, j10 >> 1);
                }
            }
            if ((((int) j10) & 1) != 1 || C0879a.c(j10)) {
                j9 = C0879a.d(j10, C0881c.MILLISECONDS);
            } else {
                j9 = j10 >> 1;
            }
        } else if (!z9) {
            j9 = 0;
        } else {
            throw new RuntimeException();
        }
        if (j9 > 0) {
            o0 o0Var = new o0(j9, nVar);
            o(o0Var, true, new C0954j(k(o0Var.f20304d.getContext()).e(o0Var.f16262e, o0Var, o0Var.f16223c), 1));
            return e.A(o0Var, false, o0Var, oVar);
        }
        throw new n0("Timed out immediately", (o0) null);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [f8.e0, f8.n] */
    public static C0958n a() {
        ? e0Var = new e0(true);
        e0Var.N((X) null);
        return e0Var;
    }

    public static final C1377d b(i iVar) {
        if (iVar.u(C0962s.f16272b) == null) {
            iVar = iVar.o(c());
        }
        return new C1377d(iVar);
    }

    public static Z c() {
        return new Z((X) null);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [f8.Z, f8.l0] */
    public static l0 d() {
        return new Z((X) null);
    }

    public static C0969z e(C1377d dVar, p pVar) {
        j jVar = j.f3822a;
        C0965v vVar = C0965v.f16276a;
        C0969z zVar = new C0969z(r(dVar, jVar), true, 0);
        zVar.g0(vVar, zVar, pVar);
        return zVar;
    }

    public static final void f(i iVar, CancellationException cancellationException) {
        X x = (X) iVar.u(C0962s.f16272b);
        if (x != null) {
            x.a(cancellationException);
        }
    }

    public static final Object g(long j5, d dVar) {
        r rVar = r.f2055a;
        if (j5 <= 0) {
            return rVar;
        }
        C0952h hVar = new C0952h(1, K.p(dVar));
        hVar.u();
        if (j5 < Long.MAX_VALUE) {
            k(hVar.f16248e).n(j5, hVar);
        }
        Object t2 = hVar.t();
        if (t2 == M7.a.f4149a) {
            return t2;
        }
        return rVar;
    }

    public static final void h(i iVar) {
        X x = (X) iVar.u(C0962s.f16272b);
        if (x != null && !x.b()) {
            throw x.t();
        }
    }

    public static final i i(i iVar, i iVar2, boolean z9) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) iVar.w(bool, new b(2))).booleanValue();
        boolean booleanValue2 = ((Boolean) iVar2.w(bool, new b(2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return iVar.o(iVar2);
        }
        j jVar = j.f3822a;
        i iVar3 = (i) iVar.w(jVar, new b(3));
        Object obj = iVar2;
        if (booleanValue2) {
            obj = iVar2.w(jVar, new b(4));
        }
        return iVar3.o((i) obj);
    }

    public static final r j(Executor executor) {
        E e9;
        if (executor instanceof E) {
            e9 = (E) executor;
        } else {
            e9 = null;
        }
        if (e9 != null) {
            return e9.f16198a;
        }
        return new Q(executor);
    }

    public static final C0944A k(i iVar) {
        C0944A a3;
        g u9 = iVar.u(L7.e.f3821a);
        if (u9 instanceof C0944A) {
            a3 = (C0944A) u9;
        } else {
            a3 = null;
        }
        if (a3 == null) {
            return C0968y.f16291a;
        }
        return a3;
    }

    public static final String l(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C0952h m(d dVar) {
        C0952h hVar;
        C0952h hVar2;
        if (!(dVar instanceof k8.g)) {
            return new C0952h(1, dVar);
        }
        k8.g gVar = (k8.g) dVar;
        loop0:
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k8.g.f20278h;
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            u uVar = C1375b.f20268c;
            hVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gVar, uVar);
                hVar2 = null;
                break;
            } else if (obj instanceof C0952h) {
                while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, uVar)) {
                    if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                    }
                }
                hVar2 = (C0952h) obj;
                break loop0;
            } else if (obj != uVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (hVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0952h.f16245g;
            Object obj2 = atomicReferenceFieldUpdater2.get(hVar2);
            if (!(obj2 instanceof C0959o) || ((C0959o) obj2).f16260d == null) {
                C0952h.f16244f.set(hVar2, 536870911);
                atomicReferenceFieldUpdater2.set(hVar2, C0946b.f16225a);
                hVar = hVar2;
            } else {
                hVar2.o();
            }
            if (hVar != null) {
                return hVar;
            }
        }
        return new C0952h(2, dVar);
    }

    public static final void n(i iVar, RuntimeException runtimeException) {
        if (runtimeException instanceof B) {
            runtimeException = ((B) runtimeException).f16195a;
        }
        try {
            C1012b bVar = (C1012b) iVar.u(C0962s.f16271a);
            if (bVar != null) {
                bVar.x(runtimeException);
            } else {
                C1375b.d(iVar, runtimeException);
            }
        } catch (Throwable th) {
            if (runtimeException != th) {
                RuntimeException runtimeException2 = new RuntimeException("Exception while trying to handle coroutine exception", th);
                android.support.v4.media.session.i.a(runtimeException2, runtimeException);
                runtimeException = runtimeException2;
            }
            C1375b.d(iVar, runtimeException);
        }
    }

    public static final H o(X x, boolean z9, a0 a0Var) {
        if (x instanceof e0) {
            return ((e0) x).O(z9, a0Var);
        }
        return x.c(a0Var.j(), z9, new C0053j(1, a0Var, a0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 1));
    }

    public static final boolean p(int i6) {
        if (i6 == 1 || i6 == 2) {
            return true;
        }
        return false;
    }

    public static C0969z q(C0964u uVar, i iVar, C0965v vVar, p pVar, int i6) {
        C0969z zVar;
        if ((i6 & 1) != 0) {
            iVar = j.f3822a;
        }
        if ((i6 & 2) != 0) {
            vVar = C0965v.f16276a;
        }
        i r7 = r(uVar, iVar);
        if (vVar == C0965v.f16277b) {
            zVar = new f0(r7, pVar);
        } else {
            zVar = new C0969z(r7, true, 1);
        }
        zVar.g0(vVar, zVar, pVar);
        return zVar;
    }

    public static final i r(C0964u uVar, i iVar) {
        i i6 = i(uVar.n(), iVar, true);
        m8.e eVar = F.f16199a;
        if (i6 == eVar || i6.u(L7.e.f3821a) != null) {
            return i6;
        }
        return i6.o(eVar);
    }

    public static final Object s(Object obj) {
        if (obj instanceof C0960p) {
            return c.f(((C0960p) obj).f16264a);
        }
        return obj;
    }

    public static final void t(C0952h hVar, d dVar, boolean z9) {
        Object obj;
        q0 q0Var;
        Object obj2 = C0952h.f16245g.get(hVar);
        Throwable d9 = hVar.d(obj2);
        if (d9 != null) {
            obj = c.f(d9);
        } else {
            obj = hVar.f(obj2);
        }
        if (z9) {
            k.d(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            k8.g gVar = (k8.g) dVar;
            N7.c cVar = gVar.f20280e;
            i context = cVar.getContext();
            Object n5 = C1375b.n(context, gVar.f20282g);
            if (n5 != C1375b.f20269d) {
                q0Var = y(cVar, context, n5);
            } else {
                q0Var = null;
            }
            try {
                cVar.h(obj);
            } finally {
                if (q0Var == null || q0Var.i0()) {
                    C1375b.g(context, n5);
                }
            }
        } else {
            dVar.h(obj);
        }
    }

    public static final Object u(i iVar, p pVar) {
        i iVar2;
        O o5;
        long j5;
        C0960p pVar2;
        Thread currentThread = Thread.currentThread();
        L7.e eVar = L7.e.f3821a;
        f fVar = (f) iVar.u(eVar);
        j jVar = j.f3822a;
        if (fVar == null) {
            o5 = m0.a();
            iVar2 = i(jVar, iVar.o(o5), true);
            m8.e eVar2 = F.f16199a;
            if (iVar2 != eVar2 && iVar2.u(eVar) == null) {
                iVar2 = iVar2.o(eVar2);
            }
        } else {
            if (fVar instanceof O) {
                O o9 = (O) fVar;
            }
            o5 = (O) m0.f16255a.get();
            iVar2 = i(jVar, iVar, true);
            m8.e eVar3 = F.f16199a;
            if (iVar2 != eVar3 && iVar2.u(eVar) == null) {
                iVar2 = iVar2.o(eVar3);
            }
        }
        C0947c cVar = new C0947c(iVar2, currentThread, o5);
        cVar.g0(C0965v.f16276a, cVar, pVar);
        O o10 = cVar.f16228e;
        if (o10 != null) {
            int i6 = O.f16211f;
            o10.t0(false);
        }
        while (true) {
            if (o10 != null) {
                try {
                    j5 = o10.v0();
                } catch (Throwable th) {
                    if (o10 != null) {
                        int i9 = O.f16211f;
                        o10.q0(false);
                    }
                    throw th;
                }
            } else {
                j5 = Long.MAX_VALUE;
            }
            if (cVar.P()) {
                break;
            }
            LockSupport.parkNanos(cVar, j5);
            if (Thread.interrupted()) {
                cVar.y(new InterruptedException());
            }
        }
        if (o10 != null) {
            int i10 = O.f16211f;
            o10.q0(false);
        }
        Object x = x(e0.f16239a.get(cVar));
        if (x instanceof C0960p) {
            pVar2 = (C0960p) x;
        } else {
            pVar2 = null;
        }
        if (pVar2 == null) {
            return x;
        }
        throw pVar2.f16264a;
    }

    public static final String w(d dVar) {
        String str;
        if (dVar instanceof k8.g) {
            return ((k8.g) dVar).toString();
        }
        try {
            str = dVar + '@' + l(dVar);
        } catch (Throwable th) {
            str = c.f(th);
        }
        Throwable a3 = H7.i.a(str);
        String str2 = str;
        if (a3 != null) {
            str2 = dVar.getClass().getName() + '@' + l(dVar);
        }
        return (String) str2;
    }

    public static final Object x(Object obj) {
        V v9;
        U u9;
        if (obj instanceof V) {
            v9 = (V) obj;
        } else {
            v9 = null;
        }
        if (v9 == null || (u9 = v9.f16218a) == null) {
            return obj;
        }
        return u9;
    }

    public static final q0 y(d dVar, i iVar, Object obj) {
        q0 q0Var = null;
        if (!(dVar instanceof N7.d)) {
            return null;
        }
        if (iVar.u(r0.f16270a) != null) {
            N7.d dVar2 = (N7.d) dVar;
            while (true) {
                if (!(dVar2 instanceof C) && (dVar2 = dVar2.e()) != null) {
                    if (dVar2 instanceof q0) {
                        q0Var = (q0) dVar2;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (q0Var != null) {
                q0Var.k0(iVar, obj);
            }
        }
        return q0Var;
    }

    /* JADX INFO: finally extract failed */
    public static final Object z(i iVar, p pVar, d dVar) {
        i iVar2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        i context = dVar.getContext();
        if (!((Boolean) iVar.w(Boolean.FALSE, new b(2))).booleanValue()) {
            iVar2 = context.o(iVar);
        } else {
            iVar2 = i(context, iVar, false);
        }
        h(iVar2);
        if (iVar2 == context) {
            k8.r rVar = new k8.r(dVar, iVar2);
            return e.A(rVar, true, rVar, pVar);
        }
        L7.e eVar = L7.e.f3821a;
        if (k.a(iVar2.u(eVar), context.u(eVar))) {
            q0 q0Var = new q0(dVar, iVar2);
            i iVar3 = q0Var.f16223c;
            Object n5 = C1375b.n(iVar3, (Object) null);
            try {
                Object A9 = e.A(q0Var, true, q0Var, pVar);
                C1375b.g(iVar3, n5);
                return A9;
            } catch (Throwable th) {
                C1375b.g(iVar3, n5);
                throw th;
            }
        } else {
            k8.r rVar2 = new k8.r(dVar, iVar2);
            try {
                C1375b.h(K.p(((N7.a) pVar).d(rVar2, rVar2)), r.f2055a);
                do {
                    atomicIntegerFieldUpdater = C.f16196e;
                    int i6 = atomicIntegerFieldUpdater.get(rVar2);
                    if (i6 != 0) {
                        if (i6 == 2) {
                            Object x = x(e0.f16239a.get(rVar2));
                            if (!(x instanceof C0960p)) {
                                return x;
                            }
                            throw ((C0960p) x).f16264a;
                        }
                        throw new IllegalStateException("Already suspended");
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(rVar2, 0, 1));
                return M7.a.f4149a;
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof B) {
                    th = ((B) th).f16195a;
                }
                rVar2.h(c.f(th));
                throw th;
            }
        }
    }
}
