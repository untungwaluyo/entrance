package n8;

import H7.r;
import f8.C0950f;
import f8.C0951g;
import f8.s0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.C1375b;
import k8.s;
import k8.u;
import kotlin.jvm.internal.j;

public class h {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20967c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f20968d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20969e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f20970f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20971g;
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a  reason: collision with root package name */
    public final int f20972a;

    /* renamed from: b  reason: collision with root package name */
    public final C0951g f20973b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Class<h> cls = h.class;
        Class<Object> cls2 = Object.class;
        f20967c = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "head$volatile");
        f20968d = AtomicLongFieldUpdater.newUpdater(cls, "deqIdx$volatile");
        f20969e = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "tail$volatile");
        f20970f = AtomicLongFieldUpdater.newUpdater(cls, "enqIdx$volatile");
        f20971g = AtomicIntegerFieldUpdater.newUpdater(cls, "_availablePermits$volatile");
    }

    public h(int i6, int i9) {
        this.f20972a = i6;
        if (i6 <= 0) {
            throw new IllegalArgumentException(j.e(i6, "Semaphore should have at least 1 permit, but had ").toString());
        } else if (i9 < 0 || i9 > i6) {
            throw new IllegalArgumentException(j.e(i6, "The number of acquired permits should be in 0..").toString());
        } else {
            k kVar = new k(0, (k) null, 2);
            this.head$volatile = kVar;
            this.tail$volatile = kVar;
            this._availablePermits$volatile = i6 - i9;
            this.f20973b = new C0951g(this, 1);
        }
    }

    public final boolean c(s0 s0Var) {
        Object b9;
        s0 s0Var2 = s0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20969e;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f20970f.getAndIncrement(this);
        f fVar = f.f20965a;
        long j = andIncrement / ((long) j.f20979f);
        loop0:
        while (true) {
            b9 = C1375b.b(kVar, j, fVar);
            if (C1375b.e(b9)) {
                break;
            }
            s c9 = C1375b.c(b9);
            while (true) {
                s sVar = (s) atomicReferenceFieldUpdater.get(this);
                if (sVar.f20306c >= c9.f20306c) {
                    break loop0;
                } else if (c9.i()) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, c9)) {
                        if (atomicReferenceFieldUpdater.get(this) != sVar) {
                            if (c9.e()) {
                                c9.d();
                            }
                        }
                    }
                    if (sVar.e()) {
                        sVar.d();
                    }
                }
            }
        }
        k kVar2 = (k) C1375b.c(b9);
        int i6 = (int) (andIncrement % ((long) j.f20979f));
        AtomicReferenceArray atomicReferenceArray = kVar2.f20980e;
        while (!atomicReferenceArray.compareAndSet(i6, (Object) null, s0Var2)) {
            if (atomicReferenceArray.get(i6) != null) {
                u uVar = j.f20975b;
                u uVar2 = j.f20976c;
                while (!atomicReferenceArray.compareAndSet(i6, uVar, uVar2)) {
                    if (atomicReferenceArray.get(i6) != uVar) {
                        return false;
                    }
                }
                if (s0Var2 instanceof C0950f) {
                    ((C0950f) s0Var2).q(r.f2055a, this.f20973b);
                    return true;
                }
                throw new IllegalStateException(("unexpected: " + s0Var2).toString());
            }
        }
        s0Var2.a(kVar2, i6);
        return true;
    }

    public final void d() {
        int i6;
        Object b9;
        boolean z9;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f20971g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i9 = this.f20972a;
            if (andIncrement >= i9) {
                do {
                    i6 = atomicIntegerFieldUpdater.get(this);
                    if (i6 <= i9 || atomicIntegerFieldUpdater.compareAndSet(this, i6, i9)) {
                    }
                    i6 = atomicIntegerFieldUpdater.get(this);
                    break;
                } while (atomicIntegerFieldUpdater.compareAndSet(this, i6, i9));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i9).toString());
            } else if (andIncrement < 0) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20967c;
                k kVar = (k) atomicReferenceFieldUpdater.get(this);
                long andIncrement2 = f20968d.getAndIncrement(this);
                long j = andIncrement2 / ((long) j.f20979f);
                g gVar = g.f20966a;
                while (true) {
                    b9 = C1375b.b(kVar, j, gVar);
                    if (C1375b.e(b9)) {
                        break;
                    }
                    s c9 = C1375b.c(b9);
                    while (true) {
                        s sVar = (s) atomicReferenceFieldUpdater.get(this);
                        if (sVar.f20306c >= c9.f20306c) {
                            break;
                        } else if (c9.i()) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, c9)) {
                                if (atomicReferenceFieldUpdater.get(this) != sVar) {
                                    if (c9.e()) {
                                        c9.d();
                                    }
                                }
                            }
                            if (sVar.e()) {
                                sVar.d();
                            }
                        }
                    }
                }
                k kVar2 = (k) C1375b.c(b9);
                kVar2.a();
                z9 = false;
                if (kVar2.f20306c <= j) {
                    int i10 = (int) (andIncrement2 % ((long) j.f20979f));
                    u uVar = j.f20975b;
                    AtomicReferenceArray atomicReferenceArray = kVar2.f20980e;
                    Object andSet = atomicReferenceArray.getAndSet(i10, uVar);
                    if (andSet == null) {
                        int i11 = j.f20974a;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= i11) {
                                u uVar2 = j.f20975b;
                                u uVar3 = j.f20977d;
                                while (true) {
                                    if (!atomicReferenceArray.compareAndSet(i10, uVar2, uVar3)) {
                                        if (atomicReferenceArray.get(i10) != uVar2) {
                                            break;
                                        }
                                    } else {
                                        z9 = true;
                                        break;
                                    }
                                }
                                z9 = !z9;
                                continue;
                            } else if (atomicReferenceArray.get(i10) == j.f20976c) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                    } else if (andSet == j.f20978e) {
                        continue;
                    } else if (andSet instanceof C0950f) {
                        C0950f fVar = (C0950f) andSet;
                        u l5 = fVar.l(r.f2055a, this.f20973b);
                        if (l5 != null) {
                            fVar.s(l5);
                        } else {
                            continue;
                        }
                    } else {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    z9 = true;
                    continue;
                }
            } else {
                return;
            }
        } while (!z9);
    }
}
