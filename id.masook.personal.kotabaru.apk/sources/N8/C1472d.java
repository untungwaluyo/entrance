package n8;

import H7.r;
import M7.a;
import N7.c;
import c1.K;
import f8.C0952h;
import f8.C0966w;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.u;

/* renamed from: n8.d  reason: case insensitive filesystem */
public final class C1472d extends h implements C1469a {

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20963h = AtomicReferenceFieldUpdater.newUpdater(C1472d.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public C1472d(boolean z9) {
        super(1, z9 ? 1 : 0);
        u uVar;
        if (z9) {
            uVar = null;
        } else {
            uVar = C1473e.f20964a;
        }
        this.owner$volatile = uVar;
    }

    public final void a(Object obj) {
        while (e()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20963h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            u uVar = C1473e.f20964a;
            if (obj2 != uVar) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, uVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        }
                    }
                    d();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final Object b(c cVar) {
        boolean f9 = f();
        r rVar = r.f2055a;
        if (f9) {
            return rVar;
        }
        C0952h m4 = C0966w.m(K.p(cVar));
        try {
            C1471c cVar2 = new C1471c(this, m4);
            while (true) {
                int andDecrement = h.f20971g.getAndDecrement(this);
                if (andDecrement <= this.f20972a) {
                    if (andDecrement > 0) {
                        cVar2.q(rVar, this.f20973b);
                        break;
                    } else if (c(cVar2)) {
                        break;
                    }
                }
            }
            Object t2 = m4.t();
            a aVar = a.f4149a;
            if (t2 != aVar) {
                t2 = rVar;
            }
            if (t2 == aVar) {
                return t2;
            }
            return rVar;
        } catch (Throwable th) {
            m4.B();
            throw th;
        }
    }

    public final boolean e() {
        if (Math.max(h.f20971g.get(this), 0) == 0) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        boolean z9;
        int i6;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f20971g;
            int i9 = atomicIntegerFieldUpdater.get(this);
            int i10 = this.f20972a;
            if (i9 > i10) {
                do {
                    i6 = atomicIntegerFieldUpdater.get(this);
                    if (i6 <= i10) {
                        break;
                    }
                } while (atomicIntegerFieldUpdater.compareAndSet(this, i6, i10));
            } else if (i9 <= 0) {
                z9 = true;
                break;
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i9, i9 - 1)) {
                f20963h.set(this, (Object) null);
                z9 = false;
                break;
            }
        }
        if (!z9) {
            return true;
        }
        if (z9) {
            return false;
        }
        if (!z9) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
    }

    public final String toString() {
        return "Mutex@" + C0966w.l(this) + "[isLocked=" + e() + ",owner=" + f20963h.get(this) + ']';
    }
}
