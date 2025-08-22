package f8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.k;
import k8.p;

public abstract class a0 extends k implements H, U {

    /* renamed from: d  reason: collision with root package name */
    public e0 f16224d;

    public final boolean b() {
        return true;
    }

    public final g0 c() {
        return null;
    }

    public final void dispose() {
        e0 i6 = i();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e0.f16239a;
            Object obj = atomicReferenceFieldUpdater.get(i6);
            if (obj instanceof a0) {
                if (obj == this) {
                    I i9 = C0966w.j;
                    while (true) {
                        if (!atomicReferenceFieldUpdater.compareAndSet(i6, obj, i9)) {
                            if (atomicReferenceFieldUpdater.get(i6) != obj) {
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else if ((obj instanceof U) && ((U) obj).c() != null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k.f20290a;
                    Object obj2 = atomicReferenceFieldUpdater2.get(this);
                    if (obj2 instanceof p) {
                        k kVar = ((p) obj2).f20303a;
                        return;
                    } else if (obj2 == this) {
                        k kVar2 = (k) obj2;
                        return;
                    } else {
                        kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        k kVar3 = (k) obj2;
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = k.f20292c;
                        p pVar = (p) atomicReferenceFieldUpdater3.get(kVar3);
                        if (pVar == null) {
                            pVar = new p(kVar3);
                            atomicReferenceFieldUpdater3.set(kVar3, pVar);
                        }
                        while (true) {
                            if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, pVar)) {
                                kVar3.e();
                                return;
                            } else if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                            }
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    public X getParent() {
        return i();
    }

    public final e0 i() {
        e0 e0Var = this.f16224d;
        if (e0Var != null) {
            return e0Var;
        }
        kotlin.jvm.internal.k.m("job");
        throw null;
    }

    public abstract boolean j();

    public abstract void k(Throwable th);

    public final String toString() {
        return getClass().getSimpleName() + '@' + C0966w.l(this) + "[job@" + C0966w.l(i()) + ']';
    }
}
