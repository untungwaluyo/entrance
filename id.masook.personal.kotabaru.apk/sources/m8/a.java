package m8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import k8.u;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

public final class a extends Thread {

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20615i = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");

    /* renamed from: a  reason: collision with root package name */
    public final m f20616a = new m();

    /* renamed from: b  reason: collision with root package name */
    public final t f20617b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public b f20618c = b.f20627d;

    /* renamed from: d  reason: collision with root package name */
    public long f20619d;

    /* renamed from: e  reason: collision with root package name */
    public long f20620e;

    /* renamed from: f  reason: collision with root package name */
    public int f20621f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f20622g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ c f20623h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker = c.f20632k;
    private volatile /* synthetic */ int workerCtl$volatile;

    /* JADX WARNING: type inference failed for: r3v4, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public a(c cVar, int i6) {
        this.f20623h = cVar;
        setDaemon(true);
        setContextClassLoader(cVar.getClass().getClassLoader());
        int nanoTime = (int) System.nanoTime();
        this.f20621f = nanoTime == 0 ? 42 : nanoTime;
        f(i6);
    }

    public final i a(boolean z9) {
        i e9;
        i e10;
        c cVar;
        long j;
        b bVar = this.f20618c;
        b bVar2 = b.f20624a;
        i iVar = null;
        m mVar = this.f20616a;
        boolean z10 = true;
        c cVar2 = this.f20623h;
        if (bVar != bVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f20631i;
            do {
                cVar = this.f20623h;
                j = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    mVar.getClass();
                    loop1:
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f20655b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 != null && iVar2.f20646b) {
                            while (true) {
                                if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, (Object) null)) {
                                    iVar = iVar2;
                                    break loop1;
                                } else if (atomicReferenceFieldUpdater.get(mVar) != iVar2) {
                                }
                            }
                        }
                    }
                    int i6 = m.f20657d.get(mVar);
                    int i9 = m.f20656c.get(mVar);
                    while (true) {
                        if (i6 != i9 && m.f20658e.get(mVar) != 0) {
                            i9--;
                            i c9 = mVar.c(i9, true);
                            if (c9 != null) {
                                iVar = c9;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar2.f20638f.d();
                    if (iVar3 == null) {
                        return i(1);
                    }
                    return iVar3;
                }
            } while (!c.f20631i.compareAndSet(cVar, j, j - 4398046511104L));
            this.f20618c = bVar2;
        }
        if (z9) {
            if (d(cVar2.f20633a * 2) != 0) {
                z10 = false;
            }
            if (z10 && (e10 = e()) != null) {
                return e10;
            }
            mVar.getClass();
            i iVar4 = (i) m.f20655b.getAndSet(mVar, (Object) null);
            if (iVar4 == null) {
                iVar4 = mVar.b();
            }
            if (iVar4 != null) {
                return iVar4;
            }
            if (!z10 && (e9 = e()) != null) {
                return e9;
            }
        } else {
            i e11 = e();
            if (e11 != null) {
                return e11;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i6) {
        int i9 = this.f20621f;
        int i10 = i9 ^ (i9 << 13);
        int i11 = i10 ^ (i10 >> 17);
        int i12 = i11 ^ (i11 << 5);
        this.f20621f = i12;
        int i13 = i6 - 1;
        if ((i13 & i6) == 0) {
            return i12 & i13;
        }
        return (i12 & Integer.MAX_VALUE) % i6;
    }

    public final i e() {
        int d9 = d(2);
        c cVar = this.f20623h;
        if (d9 == 0) {
            i iVar = (i) cVar.f20637e.d();
            if (iVar != null) {
                return iVar;
            }
            return (i) cVar.f20638f.d();
        }
        i iVar2 = (i) cVar.f20638f.d();
        if (iVar2 != null) {
            return iVar2;
        }
        return (i) cVar.f20637e.d();
    }

    public final void f(int i6) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f20623h.f20636d);
        sb.append("-worker-");
        if (i6 == 0) {
            str = "TERMINATED";
        } else {
            str = String.valueOf(i6);
        }
        sb.append(str);
        setName(sb.toString());
        this.indexInArray = i6;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b bVar) {
        boolean z9;
        b bVar2 = this.f20618c;
        if (bVar2 == b.f20624a) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            c.f20631i.addAndGet(this.f20623h, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.f20618c = bVar;
        }
        return z9;
    }

    public final i i(int i6) {
        i iVar;
        long j;
        long j5;
        int i9;
        boolean z9;
        int i10 = i6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f20631i;
        c cVar = this.f20623h;
        int i11 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        if (i11 < 2) {
            return null;
        }
        int d9 = d(i11);
        long j9 = Long.MAX_VALUE;
        for (int i12 = 0; i12 < i11; i12++) {
            d9++;
            if (d9 > i11) {
                d9 = 1;
            }
            a aVar = (a) cVar.f20639g.b(d9);
            if (!(aVar == null || aVar == this)) {
                m mVar = aVar.f20616a;
                if (i10 == 3) {
                    iVar = mVar.b();
                } else {
                    mVar.getClass();
                    int i13 = m.f20657d.get(mVar);
                    int i14 = m.f20656c.get(mVar);
                    if (i10 == 1) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    while (true) {
                        if (i13 != i14 && (!z9 || m.f20658e.get(mVar) != 0)) {
                            int i15 = i13 + 1;
                            iVar = mVar.c(i13, z9);
                            if (iVar != null) {
                                break;
                            }
                            i13 = i15;
                        } else {
                            iVar = null;
                        }
                    }
                    iVar = null;
                }
                t tVar = this.f20617b;
                if (iVar != null) {
                    tVar.f20330a = iVar;
                    j5 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f20655b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        j = -2;
                        if (iVar2 == null) {
                            break;
                        }
                        if (iVar2.f20646b) {
                            i9 = 1;
                        } else {
                            i9 = 2;
                        }
                        if ((i9 & i10) == 0) {
                            break;
                        }
                        k.f20653f.getClass();
                        long nanoTime = System.nanoTime() - iVar2.f20645a;
                        long j10 = k.f20649b;
                        if (nanoTime < j10) {
                            j = j10 - nanoTime;
                            break;
                        }
                        while (true) {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, (Object) null)) {
                                tVar.f20330a = iVar2;
                                j = -1;
                                break;
                            } else if (atomicReferenceFieldUpdater.get(mVar) != iVar2) {
                            }
                        }
                    }
                    j5 = j;
                }
                if (j5 == -1) {
                    i iVar3 = (i) tVar.f20330a;
                    tVar.f20330a = null;
                    return iVar3;
                } else if (j5 > 0) {
                    j9 = Math.min(j9, j5);
                }
            }
        }
        if (j9 == Long.MAX_VALUE) {
            j9 = 0;
        }
        this.f20620e = j9;
        return null;
    }

    public final void run() {
        b bVar;
        boolean z9;
        b bVar2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        boolean z10;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        int i6;
        boolean z11 = false;
        loop0:
        while (true) {
            boolean z12 = false;
            while (true) {
                c cVar = this.f20623h;
                cVar.getClass();
                if (!(c.j.get(cVar) == 1 || this.f20618c == (bVar = b.f20628e))) {
                    i a3 = a(this.f20622g);
                    if (a3 != null) {
                        this.f20620e = 0;
                        this.f20619d = 0;
                        if (this.f20618c == b.f20626c) {
                            this.f20618c = b.f20625b;
                        }
                        boolean z13 = a3.f20646b;
                        c cVar2 = this.f20623h;
                        if (z13) {
                            if (h(b.f20625b) && !cVar2.p() && !cVar2.n(c.f20631i.get(cVar2))) {
                                cVar2.p();
                            }
                            cVar2.getClass();
                            try {
                                a3.run();
                            } catch (Throwable th) {
                                Throwable th2 = th;
                                Thread currentThread = Thread.currentThread();
                                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
                            }
                            c.f20631i.addAndGet(cVar2, -2097152);
                            if (this.f20618c != bVar) {
                                this.f20618c = b.f20627d;
                            }
                        } else {
                            cVar2.getClass();
                            try {
                                a3.run();
                            } catch (Throwable th3) {
                                Throwable th4 = th3;
                                Thread currentThread2 = Thread.currentThread();
                                currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th4);
                            }
                        }
                    } else {
                        this.f20622g = z11;
                        if (this.f20620e != 0) {
                            if (z12) {
                                h(b.f20626c);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f20620e);
                                this.f20620e = 0;
                                break;
                            }
                            z12 = true;
                        } else {
                            Object obj = this.nextParkedWorker;
                            u uVar = c.f20632k;
                            if (obj != uVar) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (z9) {
                                f20615i.set(this, -1);
                                while (this.nextParkedWorker != c.f20632k) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = f20615i;
                                    if (atomicIntegerFieldUpdater2.get(this) != -1) {
                                        break;
                                    }
                                    c cVar3 = this.f20623h;
                                    cVar3.getClass();
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater3 = c.j;
                                    if (atomicIntegerFieldUpdater3.get(cVar3) == 1 || this.f20618c == (bVar2 = b.f20628e)) {
                                        break;
                                    }
                                    h(b.f20626c);
                                    Thread.interrupted();
                                    if (this.f20619d == 0) {
                                        atomicIntegerFieldUpdater = atomicIntegerFieldUpdater2;
                                        this.f20619d = System.nanoTime() + this.f20623h.f20635c;
                                    } else {
                                        atomicIntegerFieldUpdater = atomicIntegerFieldUpdater2;
                                    }
                                    LockSupport.parkNanos(this.f20623h.f20635c);
                                    if (System.nanoTime() - this.f20619d >= 0) {
                                        this.f20619d = 0;
                                        c cVar4 = this.f20623h;
                                        synchronized (cVar4.f20639g) {
                                            try {
                                                if (atomicIntegerFieldUpdater3.get(cVar4) == 1) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (!z10) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f20631i;
                                                    if (((int) (atomicLongFieldUpdater2.get(cVar4) & 2097151)) > cVar4.f20633a) {
                                                        if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                            int i9 = this.indexInArray;
                                                            f(0);
                                                            cVar4.e(this, i9, 0);
                                                            int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(cVar4) & 2097151);
                                                            if (andDecrement != i9) {
                                                                Object b9 = cVar4.f20639g.b(andDecrement);
                                                                k.c(b9);
                                                                a aVar = (a) b9;
                                                                cVar4.f20639g.c(i9, aVar);
                                                                aVar.f(i9);
                                                                cVar4.e(aVar, andDecrement, i9);
                                                            }
                                                            cVar4.f20639g.c(andDecrement, (a) null);
                                                            this.f20618c = bVar2;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th5) {
                                                throw th5;
                                            }
                                        }
                                    }
                                }
                            } else {
                                c cVar5 = this.f20623h;
                                cVar5.getClass();
                                if (this.nextParkedWorker == uVar) {
                                    do {
                                        atomicLongFieldUpdater = c.f20630h;
                                        j = atomicLongFieldUpdater.get(cVar5);
                                        i6 = this.indexInArray;
                                        this.nextParkedWorker = cVar5.f20639g.b((int) (j & 2097151));
                                    } while (!atomicLongFieldUpdater.compareAndSet(cVar5, j, ((2097152 + j) & -2097152) | ((long) i6)));
                                }
                            }
                            z11 = false;
                        }
                    }
                }
            }
        }
        h(b.f20628e);
    }
}
