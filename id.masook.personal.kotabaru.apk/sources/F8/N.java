package f8;

import I7.j;
import L7.i;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import k8.n;
import k8.u;
import k8.y;

public abstract class N extends O implements C0944A {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16208g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16209h;

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f16210i;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Class<N> cls = N.class;
        Class<Object> cls2 = Object.class;
        f16208g = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_queue$volatile");
        f16209h = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_delayed$volatile");
        f16210i = AtomicIntegerFieldUpdater.newUpdater(cls, "_isCompleted$volatile");
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003f A[LOOP:2: B:21:0x003f->B:24:0x004a, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean A0(java.lang.Runnable r7) {
        /*
            r6 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f16208g
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = f16210i
            int r2 = r2.get(r6)
            r3 = 0
            r4 = 1
            if (r2 != r4) goto L_0x0012
            r2 = 1
            goto L_0x0013
        L_0x0012:
            r2 = 0
        L_0x0013:
            if (r2 == 0) goto L_0x0016
            return r3
        L_0x0016:
            if (r1 != 0) goto L_0x0027
        L_0x0018:
            r1 = 0
            boolean r1 = r0.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L_0x0020
            return r4
        L_0x0020:
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L_0x0018
            goto L_0x0000
        L_0x0027:
            boolean r2 = r1 instanceof k8.n
            if (r2 == 0) goto L_0x004e
            r2 = r1
            k8.n r2 = (k8.n) r2
            int r5 = r2.a(r7)
            if (r5 == 0) goto L_0x004d
            if (r5 == r4) goto L_0x003b
            r0 = 2
            if (r5 == r0) goto L_0x003a
            goto L_0x0000
        L_0x003a:
            return r3
        L_0x003b:
            k8.n r2 = r2.c()
        L_0x003f:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L_0x0046
            goto L_0x0000
        L_0x0046:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L_0x003f
            goto L_0x0000
        L_0x004d:
            return r4
        L_0x004e:
            k8.u r2 = f8.C0966w.f16283c
            if (r1 != r2) goto L_0x0053
            return r3
        L_0x0053:
            k8.n r2 = new k8.n
            r3 = 8
            r2.<init>(r3, r4)
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.a(r3)
            r2.a(r7)
        L_0x0063:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L_0x006a
            return r4
        L_0x006a:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L_0x0063
            goto L_0x0000
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.N.A0(java.lang.Runnable):boolean");
    }

    public final boolean B0() {
        boolean z9;
        j jVar = this.f16214e;
        if (jVar != null) {
            z9 = jVar.isEmpty();
        } else {
            z9 = true;
        }
        if (!z9) {
            return false;
        }
        M m4 = (M) f16209h.get(this);
        if (m4 != null && y.f20315b.get(m4) != 0) {
            return false;
        }
        Object obj = f16208g.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof n) {
            long j = n.f20296f.get((n) obj);
            if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == C0966w.f16283c) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, f8.M] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023 A[LOOP:0: B:10:0x0023->B:13:0x002e, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C0(long r7, f8.L r9) {
        /*
            r6 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = f16210i
            int r0 = r0.get(r6)
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L_0x000c
            r0 = 1
            goto L_0x000d
        L_0x000c:
            r0 = 0
        L_0x000d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = f16209h
            r4 = 0
            if (r0 == 0) goto L_0x0014
            r0 = 1
            goto L_0x003d
        L_0x0014:
            java.lang.Object r0 = r3.get(r6)
            f8.M r0 = (f8.M) r0
            if (r0 != 0) goto L_0x0039
            f8.M r5 = new f8.M
            r5.<init>()
            r5.f16207c = r7
        L_0x0023:
            boolean r0 = r3.compareAndSet(r6, r4, r5)
            if (r0 == 0) goto L_0x002a
            goto L_0x0030
        L_0x002a:
            java.lang.Object r0 = r3.get(r6)
            if (r0 == 0) goto L_0x0023
        L_0x0030:
            java.lang.Object r0 = r3.get(r6)
            kotlin.jvm.internal.k.c(r0)
            f8.M r0 = (f8.M) r0
        L_0x0039:
            int r0 = r9.c(r7, r0, r6)
        L_0x003d:
            if (r0 == 0) goto L_0x0051
            if (r0 == r2) goto L_0x004d
            r7 = 2
            if (r0 != r7) goto L_0x0045
            goto L_0x0074
        L_0x0045:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "unexpected result"
            r7.<init>(r8)
            throw r7
        L_0x004d:
            r6.x0(r7, r9)
            goto L_0x0074
        L_0x0051:
            java.lang.Object r7 = r3.get(r6)
            f8.M r7 = (f8.M) r7
            if (r7 == 0) goto L_0x0065
            monitor-enter(r7)
            f8.L[] r8 = r7.f20316a     // Catch:{ all -> 0x0062 }
            if (r8 == 0) goto L_0x0060
            r4 = r8[r1]     // Catch:{ all -> 0x0062 }
        L_0x0060:
            monitor-exit(r7)
            goto L_0x0065
        L_0x0062:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        L_0x0065:
            if (r4 != r9) goto L_0x0074
            java.lang.Thread r7 = r6.s0()
            java.lang.Thread r8 = java.lang.Thread.currentThread()
            if (r8 == r7) goto L_0x0074
            java.util.concurrent.locks.LockSupport.unpark(r7)
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.N.C0(long, f8.L):void");
    }

    public H e(long j, o0 o0Var, i iVar) {
        return C0968y.f16291a.e(j, o0Var, iVar);
    }

    public final void n(long j, C0952h hVar) {
        long j5 = 0;
        if (j > 0) {
            if (j >= 9223372036854L) {
                j5 = Long.MAX_VALUE;
            } else {
                j5 = 1000000 * j;
            }
        }
        if (j5 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            J j9 = new J(this, j5 + nanoTime, hVar);
            C0(nanoTime, j9);
            hVar.x(new C0949e(j9, 2));
        }
    }

    public void shutdown() {
        L l5;
        m0.f16255a.set((Object) null);
        f16210i.set(this, 1);
        loop0:
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16208g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            u uVar = C0966w.f16283c;
            if (obj != null) {
                if (!(obj instanceof n)) {
                    if (obj != uVar) {
                        n nVar = new n(8, true);
                        nVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((n) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, uVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                }
            }
            break loop0;
        }
        do {
        } while (v0() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            M m4 = (M) f16209h.get(this);
            if (m4 != null) {
                synchronized (m4) {
                    if (y.f20315b.get(m4) > 0) {
                        l5 = m4.c(0);
                    } else {
                        l5 = null;
                    }
                }
                if (l5 != null) {
                    x0(nanoTime, l5);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002f A[LOOP:1: B:13:0x002f->B:16:0x003a, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long v0() {
        /*
            r10 = this;
            boolean r0 = r10.w0()
            r1 = 0
            if (r0 == 0) goto L_0x0009
            return r1
        L_0x0009:
            r10.z0()
        L_0x000c:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f16208g
            java.lang.Object r3 = r0.get(r10)
            k8.u r4 = f8.C0966w.f16283c
            r5 = 0
            if (r3 != 0) goto L_0x0019
        L_0x0017:
            r7 = r5
            goto L_0x0049
        L_0x0019:
            boolean r6 = r3 instanceof k8.n
            if (r6 == 0) goto L_0x003d
            r6 = r3
            k8.n r6 = (k8.n) r6
            java.lang.Object r7 = r6.d()
            k8.u r8 = k8.n.f20297g
            if (r7 == r8) goto L_0x002b
            java.lang.Runnable r7 = (java.lang.Runnable) r7
            goto L_0x0049
        L_0x002b:
            k8.n r6 = r6.c()
        L_0x002f:
            boolean r4 = r0.compareAndSet(r10, r3, r6)
            if (r4 == 0) goto L_0x0036
            goto L_0x000c
        L_0x0036:
            java.lang.Object r4 = r0.get(r10)
            if (r4 == r3) goto L_0x002f
            goto L_0x000c
        L_0x003d:
            if (r3 != r4) goto L_0x0040
            goto L_0x0017
        L_0x0040:
            boolean r6 = r0.compareAndSet(r10, r3, r5)
            if (r6 == 0) goto L_0x00b7
            r7 = r3
            java.lang.Runnable r7 = (java.lang.Runnable) r7
        L_0x0049:
            if (r7 == 0) goto L_0x004f
            r7.run()
            return r1
        L_0x004f:
            I7.j r3 = r10.f16214e
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 != 0) goto L_0x005a
        L_0x0058:
            r8 = r6
            goto L_0x0062
        L_0x005a:
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0061
            goto L_0x0058
        L_0x0061:
            r8 = r1
        L_0x0062:
            int r3 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x0067
            goto L_0x00b6
        L_0x0067:
            java.lang.Object r0 = r0.get(r10)
            if (r0 == 0) goto L_0x008f
            boolean r3 = r0 instanceof k8.n
            if (r3 == 0) goto L_0x008b
            k8.n r0 = (k8.n) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = k8.n.f20296f
            long r3 = r3.get(r0)
            r8 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r8 = r8 & r3
            int r0 = (int) r8
            r8 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r8
            r8 = 30
            long r3 = r3 >> r8
            int r4 = (int) r3
            if (r0 != r4) goto L_0x00b6
            goto L_0x008f
        L_0x008b:
            if (r0 != r4) goto L_0x00b6
        L_0x008d:
            r1 = r6
            goto L_0x00b6
        L_0x008f:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f16209h
            java.lang.Object r0 = r0.get(r10)
            f8.M r0 = (f8.M) r0
            if (r0 == 0) goto L_0x008d
            monitor-enter(r0)
            f8.L[] r3 = r0.f20316a     // Catch:{ all -> 0x00b3 }
            if (r3 == 0) goto L_0x00a1
            r4 = 0
            r5 = r3[r4]     // Catch:{ all -> 0x00b3 }
        L_0x00a1:
            monitor-exit(r0)
            if (r5 != 0) goto L_0x00a5
            goto L_0x008d
        L_0x00a5:
            long r3 = r5.f16205a
            long r5 = java.lang.System.nanoTime()
            long r3 = r3 - r5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x00b1
            goto L_0x00b6
        L_0x00b1:
            r1 = r3
            goto L_0x00b6
        L_0x00b3:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L_0x00b6:
            return r1
        L_0x00b7:
            java.lang.Object r6 = r0.get(r10)
            if (r6 == r3) goto L_0x0040
            goto L_0x000c
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.N.v0():long");
    }

    public final void x(i iVar, Runnable runnable) {
        y0(runnable);
    }

    public void y0(Runnable runnable) {
        z0();
        if (A0(runnable)) {
            Thread s02 = s0();
            if (Thread.currentThread() != s02) {
                LockSupport.unpark(s02);
                return;
            }
            return;
        }
        C0967x.j.y0(runnable);
    }

    public final void z0() {
        L l5;
        L l7;
        boolean z9;
        M m4 = (M) f16209h.get(this);
        if (m4 != null && y.f20315b.get(m4) != 0) {
            long nanoTime = System.nanoTime();
            do {
                synchronized (m4) {
                    try {
                        L[] lArr = m4.f20316a;
                        l5 = null;
                        if (lArr != null) {
                            l7 = lArr[0];
                        } else {
                            l7 = null;
                        }
                        if (l7 == null) {
                            continue;
                        } else {
                            if (nanoTime - l7.f16205a >= 0) {
                                z9 = A0(l7);
                            } else {
                                z9 = false;
                            }
                            if (z9) {
                                l5 = m4.c(0);
                            }
                            continue;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (l5 != null);
        }
    }
}
