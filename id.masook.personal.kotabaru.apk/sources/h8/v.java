package h8;

import H7.r;
import L7.d;
import L7.i;
import f8.C0945a;
import f8.C0966w;
import f8.Y;
import j8.n;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.u;

public final class v extends C0945a implements w, m {

    /* renamed from: d  reason: collision with root package name */
    public final i f17215d;

    public v(i iVar, i iVar2) {
        super(iVar, true);
        this.f17215d = iVar2;
    }

    public final void a(CancellationException cancellationException) {
        if (!isCancelled()) {
            if (cancellationException == null) {
                cancellationException = new Y(B(), (Throwable) null, this);
            }
            z(cancellationException);
        }
    }

    public final void e0(Throwable th, boolean z9) {
        if (!this.f17215d.f(th) && !z9) {
            C0966w.n(this.f16223c, th);
        }
    }

    public final boolean f(Throwable th) {
        return this.f17215d.f(th);
    }

    public final void f0(Object obj) {
        r rVar = (r) obj;
        this.f17215d.f((Throwable) null);
    }

    public final Object g(n nVar) {
        i iVar = this.f17215d;
        iVar.getClass();
        return i.E(iVar, nVar);
    }

    public final void h0(u uVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        i iVar = this.f17215d;
        iVar.getClass();
        do {
            atomicReferenceFieldUpdater = i.j;
            if (atomicReferenceFieldUpdater.compareAndSet(iVar, (Object) null, uVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(iVar) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(iVar);
            u uVar2 = k.f17198q;
            if (obj == uVar2) {
                u uVar3 = k.f17199r;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(iVar, uVar2, uVar3)) {
                        uVar.invoke(iVar.s());
                        return;
                    } else if (atomicReferenceFieldUpdater.get(iVar) != uVar2) {
                    }
                }
            } else if (obj == k.f17199r) {
                throw new IllegalStateException("Another handler was already registered and successfully invoked");
            } else {
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        }
    }

    public final Object i() {
        return this.f17215d.i();
    }

    public final e iterator() {
        i iVar = this.f17215d;
        iVar.getClass();
        return new e(iVar);
    }

    public final Object j(d dVar, Object obj) {
        return this.f17215d.j(dVar, obj);
    }

    public final Object k(Object obj) {
        return this.f17215d.k(obj);
    }

    public final boolean m() {
        return this.f17215d.m();
    }

    public final void z(CancellationException cancellationException) {
        this.f17215d.l(cancellationException);
        y(cancellationException);
    }
}
