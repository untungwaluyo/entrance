package k8;

import L7.i;
import b3.C0367k1;
import f8.C0944A;
import f8.C0952h;
import f8.C0968y;
import f8.H;
import f8.o0;
import f8.r;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class h extends r implements C0944A {

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20283h = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers$volatile");

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0944A f20284c;

    /* renamed from: d  reason: collision with root package name */
    public final r f20285d;

    /* renamed from: e  reason: collision with root package name */
    public final int f20286e;

    /* renamed from: f  reason: collision with root package name */
    public final l f20287f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f20288g;
    private volatile /* synthetic */ int runningWorkers$volatile;

    public h(r rVar, int i6) {
        C0944A a3;
        if (rVar instanceof C0944A) {
            a3 = (C0944A) rVar;
        } else {
            a3 = null;
        }
        this.f20284c = a3 == null ? C0968y.f16291a : a3;
        this.f20285d = rVar;
        this.f20286e = i6;
        this.f20287f = new l();
        this.f20288g = new Object();
    }

    public final H e(long j, o0 o0Var, i iVar) {
        return this.f20284c.e(j, o0Var, iVar);
    }

    public final void n(long j, C0952h hVar) {
        this.f20284c.n(j, hVar);
    }

    public final r p0(int i6) {
        C1375b.a(1);
        if (1 >= this.f20286e) {
            return this;
        }
        return super.p0(1);
    }

    public final Runnable q0() {
        while (true) {
            Runnable runnable = (Runnable) this.f20287f.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f20288g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f20283h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f20287f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean r0() {
        synchronized (this.f20288g) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f20283h;
            if (atomicIntegerFieldUpdater.get(this) >= this.f20286e) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f20285d);
        sb.append(".limitedParallelism(");
        return android.support.v4.media.session.h.o(sb, this.f20286e, ')');
    }

    public final void x(i iVar, Runnable runnable) {
        Runnable q02;
        this.f20287f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f20283h;
        if (atomicIntegerFieldUpdater.get(this) < this.f20286e && r0() && (q02 = q0()) != null) {
            try {
                C1375b.i(this.f20285d, this, new C0367k1((Object) this, (Object) q02, 17));
            } catch (Throwable th) {
                atomicIntegerFieldUpdater.decrementAndGet(this);
                throw th;
            }
        }
    }

    public final void y(i iVar, Runnable runnable) {
        Runnable q02;
        this.f20287f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f20283h;
        if (atomicIntegerFieldUpdater.get(this) < this.f20286e && r0() && (q02 = q0()) != null) {
            try {
                this.f20285d.y(this, new C0367k1((Object) this, (Object) q02, 17));
            } catch (Throwable th) {
                atomicIntegerFieldUpdater.decrementAndGet(this);
                throw th;
            }
        }
    }
}
