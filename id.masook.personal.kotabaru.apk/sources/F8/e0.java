package f8;

import A1.a;
import I0.C0053j;
import L7.g;
import L7.h;
import L7.i;
import Q2.e;
import V7.l;
import V7.p;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.k;

public class e0 implements X, k0 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16239a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16240b;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Class<e0> cls = e0.class;
        Class<Object> cls2 = Object.class;
        f16239a = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_state$volatile");
        f16240b = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_parentHandle$volatile");
    }

    public e0(boolean z9) {
        I i6;
        if (z9) {
            i6 = C0966w.j;
        } else {
            i6 = C0966w.f16289i;
        }
        this._state$volatile = i6;
    }

    public static C0956l U(k kVar) {
        while (kVar.h()) {
            k e9 = kVar.e();
            if (e9 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.f20291b;
                Object obj = atomicReferenceFieldUpdater.get(kVar);
                while (true) {
                    kVar = (k) obj;
                    if (!kVar.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVar);
                }
            } else {
                kVar = e9;
            }
        }
        while (true) {
            kVar = kVar.g();
            if (!kVar.h()) {
                if (kVar instanceof C0956l) {
                    return (C0956l) kVar;
                }
                if (kVar instanceof g0) {
                    return null;
                }
            }
        }
    }

    public static String b0(Object obj) {
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            if (d0Var.e()) {
                return "Cancelling";
            }
            if (d0.f16233b.get(d0Var) == 1) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof U) {
            if (((U) obj).b()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof C0960p) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public final boolean A(Throwable th) {
        if (Q()) {
            return true;
        }
        boolean z9 = th instanceof CancellationException;
        C0955k kVar = (C0955k) f16240b.get(this);
        if (kVar == null || kVar == i0.f16251a) {
            return z9;
        }
        if (kVar.a(th) || z9) {
            return true;
        }
        return false;
    }

    public String B() {
        return "Job was cancelled";
    }

    public boolean C(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        if (!y(th) || !I()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.RuntimeException] */
    /* JADX WARNING: type inference failed for: r0v10, types: [java.lang.RuntimeException, A1.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D(f8.U r7, java.lang.Object r8) {
        /*
            r6 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f16240b
            java.lang.Object r1 = r0.get(r6)
            f8.k r1 = (f8.C0955k) r1
            if (r1 == 0) goto L_0x0012
            r1.dispose()
            f8.i0 r1 = f8.i0.f16251a
            r0.set(r6, r1)
        L_0x0012:
            boolean r0 = r8 instanceof f8.C0960p
            r1 = 0
            if (r0 == 0) goto L_0x001a
            f8.p r8 = (f8.C0960p) r8
            goto L_0x001b
        L_0x001a:
            r8 = r1
        L_0x001b:
            if (r8 == 0) goto L_0x0020
            java.lang.Throwable r8 = r8.f16264a
            goto L_0x0021
        L_0x0020:
            r8 = r1
        L_0x0021:
            boolean r0 = r7 instanceof f8.a0
            java.lang.String r2 = " for "
            java.lang.String r3 = "Exception in completion handler "
            if (r0 == 0) goto L_0x004d
            r0 = r7
            f8.a0 r0 = (f8.a0) r0     // Catch:{ all -> 0x0031 }
            r0.k(r8)     // Catch:{ all -> 0x0031 }
            goto L_0x00a5
        L_0x0031:
            r8 = move-exception
            A1.a r0 = new A1.a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r7)
            r1.append(r2)
            r1.append(r6)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7, r8)
            r6.M(r0)
            goto L_0x00a5
        L_0x004d:
            f8.g0 r7 = r7.c()
            if (r7 == 0) goto L_0x00a5
            k8.i r0 = new k8.i
            r4 = 1
            r0.<init>(r4)
            r7.d(r0, r4)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = k8.k.f20290a
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.k.d(r0, r4)
            k8.k r0 = (k8.k) r0
        L_0x0069:
            boolean r4 = r0.equals(r7)
            if (r4 != 0) goto L_0x00a0
            boolean r4 = r0 instanceof f8.a0
            if (r4 == 0) goto L_0x009b
            r4 = r0
            f8.a0 r4 = (f8.a0) r4
            r4 = r0
            f8.a0 r4 = (f8.a0) r4     // Catch:{ all -> 0x007d }
            r4.k(r8)     // Catch:{ all -> 0x007d }
            goto L_0x009b
        L_0x007d:
            r4 = move-exception
            if (r1 == 0) goto L_0x0084
            android.support.v4.media.session.i.a(r1, r4)
            goto L_0x009b
        L_0x0084:
            A1.a r1 = new A1.a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r3)
            r5.append(r0)
            r5.append(r2)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5, r4)
        L_0x009b:
            k8.k r0 = r0.g()
            goto L_0x0069
        L_0x00a0:
            if (r1 == 0) goto L_0x00a5
            r6.M(r1)
        L_0x00a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.e0.D(f8.U, java.lang.Object):void");
    }

    public final Throwable E(Object obj) {
        Throwable th;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        e0 e0Var = (e0) ((k0) obj);
        Object obj2 = f16239a.get(e0Var);
        CancellationException cancellationException = null;
        if (obj2 instanceof d0) {
            th = ((d0) obj2).d();
        } else if (obj2 instanceof C0960p) {
            th = ((C0960p) obj2).f16264a;
        } else if (!(obj2 instanceof U)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        }
        if (cancellationException == null) {
            cancellationException = new Y("Parent job is ".concat(b0(obj2)), th, e0Var);
        }
        return cancellationException;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x008e A[LOOP:1: B:39:0x008e->B:42:0x0099, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object F(f8.d0 r8, java.lang.Object r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof f8.C0960p
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r0 = r9
            f8.p r0 = (f8.C0960p) r0
            goto L_0x000a
        L_0x0009:
            r0 = r1
        L_0x000a:
            if (r0 == 0) goto L_0x000e
            java.lang.Throwable r1 = r0.f16264a
        L_0x000e:
            monitor-enter(r8)
            r8.e()     // Catch:{ all -> 0x009f }
            java.util.ArrayList r0 = r8.f(r1)     // Catch:{ all -> 0x009f }
            java.lang.Throwable r2 = r7.H(r8, r0)     // Catch:{ all -> 0x009f }
            r3 = 1
            if (r2 == 0) goto L_0x0053
            int r4 = r0.size()     // Catch:{ all -> 0x009f }
            if (r4 > r3) goto L_0x0024
            goto L_0x0053
        L_0x0024:
            int r4 = r0.size()     // Catch:{ all -> 0x009f }
            java.util.IdentityHashMap r5 = new java.util.IdentityHashMap     // Catch:{ all -> 0x009f }
            r5.<init>(r4)     // Catch:{ all -> 0x009f }
            java.util.Set r4 = java.util.Collections.newSetFromMap(r5)     // Catch:{ all -> 0x009f }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x009f }
        L_0x0035:
            boolean r5 = r0.hasNext()     // Catch:{ all -> 0x009f }
            if (r5 == 0) goto L_0x0053
            java.lang.Object r5 = r0.next()     // Catch:{ all -> 0x009f }
            java.lang.Throwable r5 = (java.lang.Throwable) r5     // Catch:{ all -> 0x009f }
            if (r5 == r2) goto L_0x0035
            if (r5 == r2) goto L_0x0035
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException     // Catch:{ all -> 0x009f }
            if (r6 != 0) goto L_0x0035
            boolean r6 = r4.add(r5)     // Catch:{ all -> 0x009f }
            if (r6 == 0) goto L_0x0035
            android.support.v4.media.session.i.a(r2, r5)     // Catch:{ all -> 0x009f }
            goto L_0x0035
        L_0x0053:
            monitor-exit(r8)
            r0 = 0
            if (r2 != 0) goto L_0x0058
            goto L_0x0060
        L_0x0058:
            if (r2 != r1) goto L_0x005b
            goto L_0x0060
        L_0x005b:
            f8.p r9 = new f8.p
            r9.<init>(r2, r0)
        L_0x0060:
            if (r2 == 0) goto L_0x007b
            boolean r1 = r7.A(r2)
            if (r1 != 0) goto L_0x006e
            boolean r1 = r7.L(r2)
            if (r1 == 0) goto L_0x007b
        L_0x006e:
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally"
            kotlin.jvm.internal.k.d(r9, r1)
            r1 = r9
            f8.p r1 = (f8.C0960p) r1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = f8.C0960p.f16263b
            r2.compareAndSet(r1, r0, r3)
        L_0x007b:
            r7.W(r9)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f16239a
            boolean r1 = r9 instanceof f8.U
            if (r1 == 0) goto L_0x008d
            f8.V r1 = new f8.V
            r2 = r9
            f8.U r2 = (f8.U) r2
            r1.<init>(r2)
            goto L_0x008e
        L_0x008d:
            r1 = r9
        L_0x008e:
            boolean r2 = r0.compareAndSet(r7, r8, r1)
            if (r2 == 0) goto L_0x0095
            goto L_0x009b
        L_0x0095:
            java.lang.Object r2 = r0.get(r7)
            if (r2 == r8) goto L_0x008e
        L_0x009b:
            r7.D(r8, r9)
            return r9
        L_0x009f:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.e0.F(f8.d0, java.lang.Object):java.lang.Object");
    }

    public final Object G() {
        Object obj = f16239a.get(this);
        if (obj instanceof U) {
            throw new IllegalStateException("This job has not completed yet");
        } else if (!(obj instanceof C0960p)) {
            return C0966w.x(obj);
        } else {
            throw ((C0960p) obj).f16264a;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Throwable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Throwable H(f8.d0 r4, java.util.ArrayList r5) {
        /*
            r3 = this;
            boolean r0 = r5.isEmpty()
            r1 = 0
            if (r0 == 0) goto L_0x0018
            boolean r4 = r4.e()
            if (r4 == 0) goto L_0x0017
            f8.Y r4 = new f8.Y
            java.lang.String r5 = r3.B()
            r4.<init>(r5, r1, r3)
            return r4
        L_0x0017:
            return r1
        L_0x0018:
            java.util.Iterator r4 = r5.iterator()
        L_0x001c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x002e
            java.lang.Object r0 = r4.next()
            r2 = r0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            boolean r2 = r2 instanceof java.util.concurrent.CancellationException
            if (r2 != 0) goto L_0x001c
            goto L_0x002f
        L_0x002e:
            r0 = r1
        L_0x002f:
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == 0) goto L_0x0034
            return r0
        L_0x0034:
            r4 = 0
            java.lang.Object r4 = r5.get(r4)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r0 = r4 instanceof f8.n0
            if (r0 == 0) goto L_0x005c
            java.util.Iterator r5 = r5.iterator()
        L_0x0043:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0057
            java.lang.Object r0 = r5.next()
            r2 = r0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            if (r2 == r4) goto L_0x0043
            boolean r2 = r2 instanceof f8.n0
            if (r2 == 0) goto L_0x0043
            r1 = r0
        L_0x0057:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            if (r1 == 0) goto L_0x005c
            return r1
        L_0x005c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.e0.H(f8.d0, java.util.ArrayList):java.lang.Throwable");
    }

    public boolean I() {
        return true;
    }

    public boolean J() {
        return this instanceof C0958n;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [f8.g0, k8.k] */
    public final g0 K(U u9) {
        g0 c9 = u9.c();
        if (c9 != null) {
            return c9;
        }
        if (u9 instanceof I) {
            return new k();
        }
        if (u9 instanceof a0) {
            Z((a0) u9);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + u9).toString());
    }

    public boolean L(Throwable th) {
        return false;
    }

    public final void N(X x) {
        i0 i0Var = i0.f16251a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16240b;
        if (x == null) {
            atomicReferenceFieldUpdater.set(this, i0Var);
            return;
        }
        x.start();
        C0955k p5 = x.p(this);
        atomicReferenceFieldUpdater.set(this, p5);
        if (P()) {
            p5.dispose();
            atomicReferenceFieldUpdater.set(this, i0Var);
        }
    }

    public final H O(boolean z9, a0 a0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        i0 i0Var;
        boolean z10;
        Throwable th;
        C0960p pVar;
        boolean z11;
        d0 d0Var;
        Throwable th2;
        a0Var.f16224d = this;
        loop0:
        while (true) {
            atomicReferenceFieldUpdater = f16239a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z12 = obj instanceof I;
            i0Var = i0.f16251a;
            z10 = true;
            th = null;
            if (!z12) {
                if (!(obj instanceof U)) {
                    z10 = false;
                    break;
                }
                U u9 = (U) obj;
                g0 c9 = u9.c();
                if (c9 == null) {
                    kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    Z((a0) obj);
                } else {
                    if (a0Var.j()) {
                        if (u9 instanceof d0) {
                            d0Var = (d0) u9;
                        } else {
                            d0Var = null;
                        }
                        if (d0Var != null) {
                            th2 = d0Var.d();
                        } else {
                            th2 = null;
                        }
                        if (th2 == null) {
                            z11 = c9.d(a0Var, 5);
                        } else {
                            if (z9) {
                                a0Var.k(th2);
                            }
                            return i0Var;
                        }
                    } else {
                        z11 = c9.d(a0Var, 1);
                    }
                    if (z11) {
                        break;
                    }
                }
            } else {
                I i6 = (I) obj;
                if (i6.f16201a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a0Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                Y(i6);
            }
        }
        if (z10) {
            return a0Var;
        }
        if (z9) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C0960p) {
                pVar = (C0960p) obj2;
            } else {
                pVar = null;
            }
            if (pVar != null) {
                th = pVar.f16264a;
            }
            a0Var.k(th);
        }
        return i0Var;
    }

    public final boolean P() {
        return !(f16239a.get(this) instanceof U);
    }

    public boolean Q() {
        return this instanceof C0947c;
    }

    public final boolean R(Object obj) {
        Object c02;
        do {
            c02 = c0(f16239a.get(this), obj);
            if (c02 == C0966w.f16284d) {
                return false;
            }
            if (c02 == C0966w.f16285e) {
                return true;
            }
        } while (c02 == C0966w.f16286f);
        v(c02);
        return true;
    }

    public final Object S(Object obj) {
        Object c02;
        C0960p pVar;
        do {
            c02 = c0(f16239a.get(this), obj);
            if (c02 == C0966w.f16284d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof C0960p) {
                    pVar = (C0960p) obj;
                } else {
                    pVar = null;
                }
                if (pVar != null) {
                    th = pVar.f16264a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (c02 == C0966w.f16286f);
        return c02;
    }

    public String T() {
        return getClass().getSimpleName();
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.RuntimeException] */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0053, code lost:
        r1 = r1;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void V(f8.g0 r6, java.lang.Throwable r7) {
        /*
            r5 = this;
            k8.i r0 = new k8.i
            r1 = 4
            r0.<init>(r1)
            r6.d(r0, r1)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = k8.k.f20290a
            java.lang.Object r0 = r0.get(r6)
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.k.d(r0, r1)
            k8.k r0 = (k8.k) r0
            r1 = 0
        L_0x0017:
            boolean r2 = r0.equals(r6)
            if (r2 != 0) goto L_0x0058
            boolean r2 = r0 instanceof f8.a0
            if (r2 == 0) goto L_0x0053
            r2 = r0
            f8.a0 r2 = (f8.a0) r2
            boolean r2 = r2.j()
            if (r2 == 0) goto L_0x0053
            r2 = r0
            f8.a0 r2 = (f8.a0) r2     // Catch:{ all -> 0x0031 }
            r2.k(r7)     // Catch:{ all -> 0x0031 }
            goto L_0x0053
        L_0x0031:
            r2 = move-exception
            if (r1 == 0) goto L_0x0038
            android.support.v4.media.session.i.a(r1, r2)
            goto L_0x0053
        L_0x0038:
            A1.a r1 = new A1.a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Exception in completion handler "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r4 = " for "
            r3.append(r4)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r1.<init>(r3, r2)
        L_0x0053:
            k8.k r0 = r0.g()
            goto L_0x0017
        L_0x0058:
            if (r1 == 0) goto L_0x005d
            r5.M(r1)
        L_0x005d:
            r5.A(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.e0.V(f8.g0, java.lang.Throwable):void");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [f8.g0, k8.k] */
    public final void Y(I i6) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ? kVar = new k();
        T t2 = kVar;
        if (!i6.f16201a) {
            t2 = new T(kVar);
        }
        do {
            atomicReferenceFieldUpdater = f16239a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, i6, t2) || atomicReferenceFieldUpdater.get(this) != i6) {
            }
            atomicReferenceFieldUpdater = f16239a;
            return;
        } while (atomicReferenceFieldUpdater.get(this) != i6);
    }

    public final void Z(a0 a0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        k kVar = new k();
        a0Var.getClass();
        k.f20291b.set(kVar, a0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k.f20290a;
        atomicReferenceFieldUpdater2.set(kVar, a0Var);
        loop0:
        while (true) {
            if (atomicReferenceFieldUpdater2.get(a0Var) != a0Var) {
                break;
            }
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(a0Var, a0Var, kVar)) {
                    kVar.f(a0Var);
                    break loop0;
                } else if (atomicReferenceFieldUpdater2.get(a0Var) != a0Var) {
                }
            }
        }
        k g5 = a0Var.g();
        do {
            atomicReferenceFieldUpdater = f16239a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, a0Var, g5) || atomicReferenceFieldUpdater.get(this) != a0Var) {
            }
            atomicReferenceFieldUpdater = f16239a;
            return;
        } while (atomicReferenceFieldUpdater.get(this) != a0Var);
    }

    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new Y(B(), (Throwable) null, this);
        }
        z(cancellationException);
    }

    public final int a0(Object obj) {
        boolean z9 = obj instanceof I;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16239a;
        if (z9) {
            if (((I) obj).f16201a) {
                return 0;
            }
            I i6 = C0966w.j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, i6)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            X();
            return 1;
        } else if (!(obj instanceof T)) {
            return 0;
        } else {
            g0 g0Var = ((T) obj).f16217a;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, g0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            X();
            return 1;
        }
    }

    public boolean b() {
        Object obj = f16239a.get(this);
        if (!(obj instanceof U) || !((U) obj).b()) {
            return false;
        }
        return true;
    }

    public final H c(boolean z9, boolean z10, C0053j jVar) {
        a0 a0Var;
        if (z9) {
            a0Var = new W(jVar);
        } else {
            a0Var = new C0954j(jVar, 2);
        }
        return O(z10, a0Var);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00a8, code lost:
        if (r2 == null) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00aa, code lost:
        V(r0, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00ad, code lost:
        r7 = U(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00b1, code lost:
        if (r7 == null) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00b7, code lost:
        if (d0(r1, r7, r8) == false) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00bc, code lost:
        r0.d(new k8.i(2), 2);
        r7 = U(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00c9, code lost:
        if (r7 == null) goto L_0x00d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00cf, code lost:
        if (d0(r1, r7, r8) == false) goto L_0x00d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        return F(r1, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:?, code lost:
        return f8.C0966w.f16285e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:?, code lost:
        return f8.C0966w.f16285e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c0(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof f8.U
            if (r0 != 0) goto L_0x0007
            k8.u r7 = f8.C0966w.f16284d
            return r7
        L_0x0007:
            boolean r0 = r7 instanceof f8.I
            if (r0 != 0) goto L_0x000f
            boolean r0 = r7 instanceof f8.a0
            if (r0 == 0) goto L_0x0041
        L_0x000f:
            boolean r0 = r7 instanceof f8.C0956l
            if (r0 != 0) goto L_0x0041
            boolean r0 = r8 instanceof f8.C0960p
            if (r0 != 0) goto L_0x0041
            r0 = r7
            f8.U r0 = (f8.U) r0
            boolean r7 = r8 instanceof f8.U
            if (r7 == 0) goto L_0x0028
            f8.V r7 = new f8.V
            r1 = r8
            f8.U r1 = (f8.U) r1
            r7.<init>(r1)
            r1 = r7
            goto L_0x0029
        L_0x0028:
            r1 = r8
        L_0x0029:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = f16239a
            boolean r2 = r7.compareAndSet(r6, r0, r1)
            if (r2 == 0) goto L_0x0038
            r6.W(r8)
            r6.D(r0, r8)
            return r8
        L_0x0038:
            java.lang.Object r7 = r7.get(r6)
            if (r7 == r0) goto L_0x0029
            k8.u r7 = f8.C0966w.f16286f
            return r7
        L_0x0041:
            f8.U r7 = (f8.U) r7
            f8.g0 r0 = r6.K(r7)
            if (r0 != 0) goto L_0x004d
            k8.u r7 = f8.C0966w.f16286f
            goto L_0x00d8
        L_0x004d:
            boolean r1 = r7 instanceof f8.d0
            r2 = 0
            if (r1 == 0) goto L_0x0056
            r1 = r7
            f8.d0 r1 = (f8.d0) r1
            goto L_0x0057
        L_0x0056:
            r1 = r2
        L_0x0057:
            if (r1 != 0) goto L_0x005e
            f8.d0 r1 = new f8.d0
            r1.<init>(r0, r2)
        L_0x005e:
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = f8.d0.f16233b     // Catch:{ all -> 0x0096 }
            int r4 = r3.get(r1)     // Catch:{ all -> 0x0096 }
            r5 = 1
            if (r4 != r5) goto L_0x006a
            r4 = 1
            goto L_0x006b
        L_0x006a:
            r4 = 0
        L_0x006b:
            if (r4 == 0) goto L_0x0072
            k8.u r7 = f8.C0966w.f16284d     // Catch:{ all -> 0x0096 }
            monitor-exit(r1)
            goto L_0x00d8
        L_0x0072:
            r3.set(r1, r5)     // Catch:{ all -> 0x0096 }
            if (r1 == r7) goto L_0x008a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = f16239a     // Catch:{ all -> 0x0096 }
        L_0x0079:
            boolean r4 = r3.compareAndSet(r6, r7, r1)     // Catch:{ all -> 0x0096 }
            if (r4 == 0) goto L_0x0080
            goto L_0x008a
        L_0x0080:
            java.lang.Object r4 = r3.get(r6)     // Catch:{ all -> 0x0096 }
            if (r4 == r7) goto L_0x0079
            k8.u r7 = f8.C0966w.f16286f     // Catch:{ all -> 0x0096 }
            monitor-exit(r1)
            goto L_0x00d8
        L_0x008a:
            boolean r7 = r1.e()     // Catch:{ all -> 0x0096 }
            boolean r3 = r8 instanceof f8.C0960p     // Catch:{ all -> 0x0096 }
            if (r3 == 0) goto L_0x0098
            r3 = r8
            f8.p r3 = (f8.C0960p) r3     // Catch:{ all -> 0x0096 }
            goto L_0x0099
        L_0x0096:
            r7 = move-exception
            goto L_0x00d9
        L_0x0098:
            r3 = r2
        L_0x0099:
            if (r3 == 0) goto L_0x00a0
            java.lang.Throwable r3 = r3.f16264a     // Catch:{ all -> 0x0096 }
            r1.a(r3)     // Catch:{ all -> 0x0096 }
        L_0x00a0:
            java.lang.Throwable r3 = r1.d()     // Catch:{ all -> 0x0096 }
            if (r7 != 0) goto L_0x00a7
            r2 = r3
        L_0x00a7:
            monitor-exit(r1)
            if (r2 == 0) goto L_0x00ad
            r6.V(r0, r2)
        L_0x00ad:
            f8.l r7 = U(r0)
            if (r7 == 0) goto L_0x00bc
            boolean r7 = r6.d0(r1, r7, r8)
            if (r7 == 0) goto L_0x00bc
            k8.u r7 = f8.C0966w.f16285e
            goto L_0x00d8
        L_0x00bc:
            k8.i r7 = new k8.i
            r2 = 2
            r7.<init>(r2)
            r0.d(r7, r2)
            f8.l r7 = U(r0)
            if (r7 == 0) goto L_0x00d4
            boolean r7 = r6.d0(r1, r7, r8)
            if (r7 == 0) goto L_0x00d4
            k8.u r7 = f8.C0966w.f16285e
            goto L_0x00d8
        L_0x00d4:
            java.lang.Object r7 = r6.F(r1, r8)
        L_0x00d8:
            return r7
        L_0x00d9:
            monitor-exit(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.e0.c0(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final H d(l lVar) {
        return O(true, new C0954j(lVar, 2));
    }

    public final boolean d0(d0 d0Var, C0956l lVar, Object obj) {
        while (C0966w.o(lVar.f16254e, false, new c0(this, d0Var, lVar, obj)) == i0.f16251a) {
            lVar = U(lVar);
            if (lVar == null) {
                return false;
            }
        }
        return true;
    }

    public final h getKey() {
        return C0962s.f16272b;
    }

    public final boolean isCancelled() {
        Object obj = f16239a.get(this);
        if ((obj instanceof C0960p) || ((obj instanceof d0) && ((d0) obj).e())) {
            return true;
        }
        return false;
    }

    public final i o(i iVar) {
        return e.w(this, iVar);
    }

    public final C0955k p(e0 e0Var) {
        C0960p pVar;
        C0960p pVar2;
        C0956l lVar = new C0956l(e0Var);
        lVar.f16224d = this;
        loop0:
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16239a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof I) {
                I i6 = (I) obj;
                if (i6.f16201a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                Y(i6);
            } else {
                boolean z9 = obj instanceof U;
                i0 i0Var = i0.f16251a;
                Throwable th = null;
                if (z9) {
                    g0 c9 = ((U) obj).c();
                    if (c9 == null) {
                        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                        Z((a0) obj);
                    } else if (!c9.d(lVar, 7)) {
                        boolean d9 = c9.d(lVar, 3);
                        Object obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof d0) {
                            th = ((d0) obj2).d();
                        } else {
                            if (obj2 instanceof C0960p) {
                                pVar2 = (C0960p) obj2;
                            } else {
                                pVar2 = null;
                            }
                            if (pVar2 != null) {
                                th = pVar2.f16264a;
                            }
                        }
                        lVar.k(th);
                        if (d9) {
                            return lVar;
                        }
                        return i0Var;
                    }
                } else {
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof C0960p) {
                        pVar = (C0960p) obj3;
                    } else {
                        pVar = null;
                    }
                    if (pVar != null) {
                        th = pVar.f16264a;
                    }
                    lVar.k(th);
                    return i0Var;
                }
            }
        }
        return lVar;
    }

    public final i r(h hVar) {
        return e.s(this, hVar);
    }

    public final boolean start() {
        int a02;
        do {
            a02 = a0(f16239a.get(this));
            if (a02 == 0) {
                return false;
            }
        } while (a02 != 1);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.util.concurrent.CancellationException} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.concurrent.CancellationException t() {
        /*
            r4 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f16239a
            java.lang.Object r0 = r0.get(r4)
            boolean r1 = r0 instanceof f8.d0
            r2 = 0
            java.lang.String r3 = "Job is still new or active: "
            if (r1 == 0) goto L_0x004e
            f8.d0 r0 = (f8.d0) r0
            java.lang.Throwable r0 = r0.d()
            if (r0 == 0) goto L_0x0038
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " is cancelling"
            java.lang.String r1 = r1.concat(r3)
            boolean r3 = r0 instanceof java.util.concurrent.CancellationException
            if (r3 == 0) goto L_0x002a
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L_0x002a:
            if (r2 != 0) goto L_0x0082
            f8.Y r2 = new f8.Y
            if (r1 != 0) goto L_0x0034
            java.lang.String r1 = r4.B()
        L_0x0034:
            r2.<init>(r1, r0, r4)
            goto L_0x0082
        L_0x0038:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x004e:
            boolean r1 = r0 instanceof f8.U
            if (r1 != 0) goto L_0x0083
            boolean r1 = r0 instanceof f8.C0960p
            if (r1 == 0) goto L_0x006e
            f8.p r0 = (f8.C0960p) r0
            java.lang.Throwable r0 = r0.f16264a
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L_0x0061
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L_0x0061:
            if (r2 != 0) goto L_0x0082
            f8.Y r1 = new f8.Y
            java.lang.String r2 = r4.B()
            r1.<init>(r2, r0, r4)
            r2 = r1
            goto L_0x0082
        L_0x006e:
            f8.Y r0 = new f8.Y
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " has completed normally"
            java.lang.String r1 = r1.concat(r3)
            r0.<init>(r1, r2, r4)
            r2 = r0
        L_0x0082:
            return r2
        L_0x0083:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.e0.t():java.util.concurrent.CancellationException");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(T() + '{' + b0(f16239a.get(this)) + '}');
        sb.append('@');
        sb.append(C0966w.l(this));
        return sb.toString();
    }

    public final g u(h hVar) {
        return e.f(this, hVar);
    }

    public final Object w(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }

    public void x(Object obj) {
        v(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0039, code lost:
        r0 = f8.C0966w.f16284d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0069, code lost:
        r0 = r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean y(java.lang.Object r10) {
        /*
            r9 = this;
            k8.u r0 = f8.C0966w.f16284d
            boolean r1 = r9.J()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0040
        L_0x000a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f16239a
            java.lang.Object r0 = r0.get(r9)
            boolean r1 = r0 instanceof f8.U
            if (r1 == 0) goto L_0x0039
            boolean r1 = r0 instanceof f8.d0
            if (r1 == 0) goto L_0x0027
            r1 = r0
            f8.d0 r1 = (f8.d0) r1
            r1.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = f8.d0.f16233b
            int r1 = r4.get(r1)
            if (r1 != r3) goto L_0x0027
            goto L_0x0039
        L_0x0027:
            f8.p r1 = new f8.p
            java.lang.Throwable r4 = r9.E(r10)
            r1.<init>(r4, r2)
            java.lang.Object r0 = r9.c0(r0, r1)
            k8.u r1 = f8.C0966w.f16286f
            if (r0 == r1) goto L_0x000a
            goto L_0x003b
        L_0x0039:
            k8.u r0 = f8.C0966w.f16284d
        L_0x003b:
            k8.u r1 = f8.C0966w.f16285e
            if (r0 != r1) goto L_0x0040
            return r3
        L_0x0040:
            k8.u r1 = f8.C0966w.f16284d
            if (r0 != r1) goto L_0x00ff
            r0 = 0
            r1 = r0
        L_0x0046:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f16239a
            java.lang.Object r4 = r4.get(r9)
            boolean r5 = r4 instanceof f8.d0
            if (r5 == 0) goto L_0x009b
            monitor-enter(r4)
            r5 = r4
            f8.d0 r5 = (f8.d0) r5     // Catch:{ all -> 0x007a }
            r5.getClass()     // Catch:{ all -> 0x007a }
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = f8.d0.f16235d     // Catch:{ all -> 0x007a }
            java.lang.Object r5 = r6.get(r5)     // Catch:{ all -> 0x007a }
            k8.u r6 = f8.C0966w.f16288h     // Catch:{ all -> 0x007a }
            if (r5 != r6) goto L_0x0063
            r5 = 1
            goto L_0x0064
        L_0x0063:
            r5 = 0
        L_0x0064:
            if (r5 == 0) goto L_0x006c
            k8.u r10 = f8.C0966w.f16287g     // Catch:{ all -> 0x007a }
            monitor-exit(r4)
        L_0x0069:
            r0 = r10
            goto L_0x00ff
        L_0x006c:
            r5 = r4
            f8.d0 r5 = (f8.d0) r5     // Catch:{ all -> 0x007a }
            boolean r5 = r5.e()     // Catch:{ all -> 0x007a }
            if (r1 != 0) goto L_0x007c
            java.lang.Throwable r1 = r9.E(r10)     // Catch:{ all -> 0x007a }
            goto L_0x007c
        L_0x007a:
            r10 = move-exception
            goto L_0x0099
        L_0x007c:
            r10 = r4
            f8.d0 r10 = (f8.d0) r10     // Catch:{ all -> 0x007a }
            r10.a(r1)     // Catch:{ all -> 0x007a }
            r10 = r4
            f8.d0 r10 = (f8.d0) r10     // Catch:{ all -> 0x007a }
            java.lang.Throwable r10 = r10.d()     // Catch:{ all -> 0x007a }
            if (r5 != 0) goto L_0x008c
            r0 = r10
        L_0x008c:
            monitor-exit(r4)
            if (r0 == 0) goto L_0x0096
            f8.d0 r4 = (f8.d0) r4
            f8.g0 r10 = r4.f16236a
            r9.V(r10, r0)
        L_0x0096:
            k8.u r10 = f8.C0966w.f16284d
            goto L_0x0069
        L_0x0099:
            monitor-exit(r4)
            throw r10
        L_0x009b:
            boolean r5 = r4 instanceof f8.U
            if (r5 == 0) goto L_0x00fb
            if (r1 != 0) goto L_0x00a5
            java.lang.Throwable r1 = r9.E(r10)
        L_0x00a5:
            r5 = r4
            f8.U r5 = (f8.U) r5
            boolean r6 = r5.b()
            if (r6 == 0) goto L_0x00d0
            f8.g0 r6 = r9.K(r5)
            if (r6 != 0) goto L_0x00b5
            goto L_0x0046
        L_0x00b5:
            f8.d0 r7 = new f8.d0
            r7.<init>(r6, r1)
        L_0x00ba:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f16239a
            boolean r8 = r4.compareAndSet(r9, r5, r7)
            if (r8 == 0) goto L_0x00c8
            r9.V(r6, r1)
            k8.u r10 = f8.C0966w.f16284d
            goto L_0x0069
        L_0x00c8:
            java.lang.Object r4 = r4.get(r9)
            if (r4 == r5) goto L_0x00ba
            goto L_0x0046
        L_0x00d0:
            f8.p r5 = new f8.p
            r5.<init>(r1, r2)
            java.lang.Object r5 = r9.c0(r4, r5)
            k8.u r6 = f8.C0966w.f16284d
            if (r5 == r6) goto L_0x00e3
            k8.u r4 = f8.C0966w.f16286f
            if (r5 == r4) goto L_0x0046
            r0 = r5
            goto L_0x00ff
        L_0x00e3:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot happen in "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L_0x00fb:
            k8.u r10 = f8.C0966w.f16287g
            goto L_0x0069
        L_0x00ff:
            k8.u r10 = f8.C0966w.f16284d
            if (r0 != r10) goto L_0x0105
        L_0x0103:
            r2 = 1
            goto L_0x0113
        L_0x0105:
            k8.u r10 = f8.C0966w.f16285e
            if (r0 != r10) goto L_0x010a
            goto L_0x0103
        L_0x010a:
            k8.u r10 = f8.C0966w.f16287g
            if (r0 != r10) goto L_0x010f
            goto L_0x0113
        L_0x010f:
            r9.v(r0)
            goto L_0x0103
        L_0x0113:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.e0.y(java.lang.Object):boolean");
    }

    public void z(CancellationException cancellationException) {
        y(cancellationException);
    }

    public void X() {
    }

    public void M(a aVar) {
        throw aVar;
    }

    public void W(Object obj) {
    }

    public void v(Object obj) {
    }
}
