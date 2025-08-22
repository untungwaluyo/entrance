package m8;

import android.support.v4.media.session.h;
import f8.C0966w;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import k8.l;
import k8.q;
import k8.u;
import kotlin.jvm.internal.k;

public final class c implements Executor, Closeable {

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f20630h;

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f20631i;
    public static final /* synthetic */ AtomicIntegerFieldUpdater j;

    /* renamed from: k  reason: collision with root package name */
    public static final u f20632k = new u("NOT_IN_STACK", 0);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* renamed from: a  reason: collision with root package name */
    public final int f20633a;

    /* renamed from: b  reason: collision with root package name */
    public final int f20634b;

    /* renamed from: c  reason: collision with root package name */
    public final long f20635c;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: d  reason: collision with root package name */
    public final String f20636d;

    /* renamed from: e  reason: collision with root package name */
    public final f f20637e;

    /* renamed from: f  reason: collision with root package name */
    public final f f20638f;

    /* renamed from: g  reason: collision with root package name */
    public final q f20639g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    static {
        Class<c> cls = c.class;
        f20630h = AtomicLongFieldUpdater.newUpdater(cls, "parkedWorkersStack$volatile");
        f20631i = AtomicLongFieldUpdater.newUpdater(cls, "controlState$volatile");
        j = AtomicIntegerFieldUpdater.newUpdater(cls, "_isTerminated$volatile");
    }

    /* JADX WARNING: type inference failed for: r4v9, types: [m8.f, k8.l] */
    /* JADX WARNING: type inference failed for: r4v10, types: [m8.f, k8.l] */
    public c(int i6, int i9, long j5, String str) {
        this.f20633a = i6;
        this.f20634b = i9;
        this.f20635c = j5;
        this.f20636d = str;
        if (i6 < 1) {
            throw new IllegalArgumentException(A1.c.g(i6, "Core pool size ", " should be at least 1").toString());
        } else if (i9 < i6) {
            throw new IllegalArgumentException(h.m(i9, i6, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        } else if (i9 > 2097150) {
            throw new IllegalArgumentException(A1.c.g(i9, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        } else if (j5 > 0) {
            this.f20637e = new l();
            this.f20638f = new l();
            this.f20639g = new q((i6 + 1) * 2);
            this.controlState$volatile = ((long) i6) << 42;
        } else {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j5 + " must be positive").toString());
        }
    }

    public static /* synthetic */ void d(c cVar, Runnable runnable, int i6) {
        boolean z9;
        if ((i6 & 4) != 0) {
            z9 = false;
        } else {
            z9 = true;
        }
        cVar.c(false, runnable, z9);
    }

    public final int b() {
        boolean z9;
        synchronized (this.f20639g) {
            try {
                if (j.get(this) == 1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f20631i;
                long j5 = atomicLongFieldUpdater.get(this);
                int i6 = (int) (j5 & 2097151);
                int i9 = i6 - ((int) ((j5 & 4398044413952L) >> 21));
                if (i9 < 0) {
                    i9 = 0;
                }
                if (i9 >= this.f20633a) {
                    return 0;
                }
                if (i6 >= this.f20634b) {
                    return 0;
                }
                int i10 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i10 <= 0 || this.f20639g.b(i10) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                a aVar = new a(this, i10);
                this.f20639g.c(i10, aVar);
                if (i10 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    int i11 = i9 + 1;
                    aVar.start();
                    return i11;
                }
                throw new IllegalArgumentException("Failed requirement.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(boolean z9, Runnable runnable, boolean z10) {
        i iVar;
        long j5;
        a aVar;
        boolean z11;
        b bVar;
        k.f20653f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof i) {
            iVar = (i) runnable;
            iVar.f20645a = nanoTime;
            iVar.f20646b = z9;
        } else {
            iVar = new j(runnable, nanoTime, z9);
        }
        boolean z12 = iVar.f20646b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f20631i;
        if (z12) {
            j5 = atomicLongFieldUpdater.addAndGet(this, 2097152);
        } else {
            j5 = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof a) {
            aVar = (a) currentThread;
        } else {
            aVar = null;
        }
        if (aVar == null || !k.a(aVar.f20623h, this)) {
            aVar = null;
        }
        if (!(aVar == null || (bVar = aVar.f20618c) == b.f20628e || (!iVar.f20646b && bVar == b.f20625b))) {
            aVar.f20622g = true;
            m mVar = aVar.f20616a;
            if (z10) {
                iVar = mVar.a(iVar);
            } else {
                mVar.getClass();
                i iVar2 = (i) m.f20655b.getAndSet(mVar, iVar);
                if (iVar2 == null) {
                    iVar = null;
                } else {
                    iVar = mVar.a(iVar2);
                }
            }
        }
        if (iVar != null) {
            if (iVar.f20646b) {
                z11 = this.f20638f.a(iVar);
            } else {
                z11 = this.f20637e.a(iVar);
            }
            if (!z11) {
                throw new RejectedExecutionException(A1.c.n(new StringBuilder(), this.f20636d, " was terminated"));
            }
        }
        if (z12) {
            if (!p() && !n(j5)) {
                p();
            }
        } else if (!p() && !n(atomicLongFieldUpdater.get(this))) {
            p();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0089, code lost:
        if (r1 == null) goto L_0x008b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = j
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto L_0x000c
            goto L_0x00b2
        L_0x000c:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof m8.a
            r3 = 0
            if (r1 == 0) goto L_0x0018
            m8.a r0 = (m8.a) r0
            goto L_0x0019
        L_0x0018:
            r0 = r3
        L_0x0019:
            if (r0 == 0) goto L_0x0024
            m8.c r1 = r0.f20623h
            boolean r1 = kotlin.jvm.internal.k.a(r1, r8)
            if (r1 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r0 = r3
        L_0x0025:
            k8.q r1 = r8.f20639g
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = f20631i     // Catch:{ all -> 0x00c4 }
            long r4 = r4.get(r8)     // Catch:{ all -> 0x00c4 }
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r5 = (int) r4
            monitor-exit(r1)
            if (r2 > r5) goto L_0x0079
            r1 = 1
        L_0x0037:
            k8.q r4 = r8.f20639g
            java.lang.Object r4 = r4.b(r1)
            kotlin.jvm.internal.k.c(r4)
            m8.a r4 = (m8.a) r4
            if (r4 == r0) goto L_0x0074
        L_0x0044:
            java.lang.Thread$State r6 = r4.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L_0x0055
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r6 = 10000(0x2710, double:4.9407E-320)
            r4.join(r6)
            goto L_0x0044
        L_0x0055:
            m8.m r4 = r4.f20616a
            m8.f r6 = r8.f20638f
            r4.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = m8.m.f20655b
            java.lang.Object r7 = r7.getAndSet(r4, r3)
            m8.i r7 = (m8.i) r7
            if (r7 == 0) goto L_0x0069
            r6.a(r7)
        L_0x0069:
            m8.i r7 = r4.b()
            if (r7 != 0) goto L_0x0070
            goto L_0x0074
        L_0x0070:
            r6.a(r7)
            goto L_0x0069
        L_0x0074:
            if (r1 == r5) goto L_0x0079
            int r1 = r1 + 1
            goto L_0x0037
        L_0x0079:
            m8.f r1 = r8.f20638f
            r1.b()
            m8.f r1 = r8.f20637e
            r1.b()
        L_0x0083:
            if (r0 == 0) goto L_0x008b
            m8.i r1 = r0.a(r2)
            if (r1 != 0) goto L_0x00b3
        L_0x008b:
            m8.f r1 = r8.f20637e
            java.lang.Object r1 = r1.d()
            m8.i r1 = (m8.i) r1
            if (r1 != 0) goto L_0x00b3
            m8.f r1 = r8.f20638f
            java.lang.Object r1 = r1.d()
            m8.i r1 = (m8.i) r1
            if (r1 != 0) goto L_0x00b3
            if (r0 == 0) goto L_0x00a6
            m8.b r1 = m8.b.f20628e
            r0.h(r1)
        L_0x00a6:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f20630h
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f20631i
            r0.set(r8, r1)
        L_0x00b2:
            return
        L_0x00b3:
            r1.run()     // Catch:{ all -> 0x00b7 }
            goto L_0x0083
        L_0x00b7:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L_0x0083
        L_0x00c4:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m8.c.close():void");
    }

    public final void e(a aVar, int i6, int i9) {
        while (true) {
            long j5 = f20630h.get(this);
            int i10 = (int) (2097151 & j5);
            long j9 = (2097152 + j5) & -2097152;
            if (i10 == i6) {
                if (i9 == 0) {
                    Object c9 = aVar.c();
                    while (true) {
                        if (c9 == f20632k) {
                            i10 = -1;
                            break;
                        } else if (c9 == null) {
                            i10 = 0;
                            break;
                        } else {
                            a aVar2 = (a) c9;
                            i10 = aVar2.b();
                            if (i10 != 0) {
                                break;
                            }
                            c9 = aVar2.c();
                        }
                    }
                } else {
                    i10 = i9;
                }
            }
            if (i10 >= 0) {
                if (f20630h.compareAndSet(this, j5, j9 | ((long) i10))) {
                    return;
                }
            }
        }
    }

    public final void execute(Runnable runnable) {
        d(this, runnable, 6);
    }

    public final boolean n(long j5) {
        int i6 = ((int) (2097151 & j5)) - ((int) ((j5 & 4398044413952L) >> 21));
        if (i6 < 0) {
            i6 = 0;
        }
        int i9 = this.f20633a;
        if (i6 < i9) {
            int b9 = b();
            if (b9 == 1 && i9 > 1) {
                b();
            }
            if (b9 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean p() {
        u uVar;
        int i6;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f20630h;
            long j5 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f20639g.b((int) (2097151 & j5));
            if (aVar == null) {
                aVar = null;
            } else {
                long j9 = (2097152 + j5) & -2097152;
                Object c9 = aVar.c();
                while (true) {
                    uVar = f20632k;
                    if (c9 == uVar) {
                        i6 = -1;
                        break;
                    } else if (c9 == null) {
                        i6 = 0;
                        break;
                    } else {
                        a aVar2 = (a) c9;
                        i6 = aVar2.b();
                        if (i6 != 0) {
                            break;
                        }
                        c9 = aVar2.c();
                    }
                }
                if (i6 >= 0) {
                    if (atomicLongFieldUpdater.compareAndSet(this, j5, j9 | ((long) i6))) {
                        aVar.g(uVar);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f20615i.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    public final String toString() {
        int i6;
        ArrayList arrayList = new ArrayList();
        q qVar = this.f20639g;
        int a3 = qVar.a();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i14 < a3; i14++) {
            a aVar = (a) qVar.b(i14);
            if (aVar != null) {
                m mVar = aVar.f20616a;
                mVar.getClass();
                if (m.f20655b.get(mVar) != null) {
                    i6 = (m.f20656c.get(mVar) - m.f20657d.get(mVar)) + 1;
                } else {
                    i6 = m.f20656c.get(mVar) - m.f20657d.get(mVar);
                }
                int ordinal = aVar.f20618c.ordinal();
                if (ordinal == 0) {
                    i9++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i6);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i10++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i6);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i11++;
                } else if (ordinal == 3) {
                    i12++;
                    if (i6 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i6);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (ordinal == 4) {
                    i13++;
                } else {
                    throw new RuntimeException();
                }
            }
        }
        long j5 = f20631i.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f20636d);
        sb4.append('@');
        sb4.append(C0966w.l(this));
        sb4.append("[Pool Size {core = ");
        int i15 = this.f20633a;
        sb4.append(i15);
        sb4.append(", max = ");
        sb4.append(this.f20634b);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i9);
        sb4.append(", blocking = ");
        sb4.append(i10);
        sb4.append(", parked = ");
        sb4.append(i11);
        sb4.append(", dormant = ");
        sb4.append(i12);
        sb4.append(", terminated = ");
        sb4.append(i13);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f20637e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f20638f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j5));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j5) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i15 - ((int) ((j5 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
