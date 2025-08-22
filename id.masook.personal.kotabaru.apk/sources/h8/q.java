package h8;

import L7.i;
import f8.s0;
import java.util.concurrent.atomic.AtomicReferenceArray;
import k8.s;
import k8.u;
import kotlin.jvm.internal.k;

public final class q extends s {

    /* renamed from: e  reason: collision with root package name */
    public final i f17207e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f17208f = new AtomicReferenceArray(k.f17184b * 2);

    public q(long j, q qVar, i iVar, int i6) {
        super(j, qVar, i6);
        this.f17207e = iVar;
    }

    public final int f() {
        return k.f17184b;
    }

    public final void g(int i6, i iVar) {
        boolean z9;
        i iVar2;
        u uVar;
        int i9 = k.f17184b;
        if (i6 >= i9) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            i6 -= i9;
        }
        this.f17208f.get(i6 * 2);
        while (true) {
            Object k2 = k(i6);
            boolean z10 = k2 instanceof s0;
            iVar2 = this.f17207e;
            if (z10 || (k2 instanceof A)) {
                if (z9) {
                    uVar = k.j;
                } else {
                    uVar = k.f17192k;
                }
                if (j(k2, uVar, i6)) {
                    m(i6, (Object) null);
                    l(i6, !z9);
                    if (z9) {
                        k.c(iVar2);
                        return;
                    }
                    return;
                }
            } else if (k2 == k.j || k2 == k.f17192k) {
                m(i6, (Object) null);
            } else if (!(k2 == k.f17189g || k2 == k.f17188f)) {
                if (k2 != k.f17191i && k2 != k.f17186d && k2 != k.f17193l) {
                    throw new IllegalStateException(("unexpected state: " + k2).toString());
                }
                return;
            }
        }
        m(i6, (Object) null);
        if (z9) {
            k.c(iVar2);
        }
    }

    public final boolean j(Object obj, Object obj2, int i6) {
        AtomicReferenceArray atomicReferenceArray = this.f17208f;
        int i9 = (i6 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i9, obj, obj2)) {
            if (atomicReferenceArray.get(i9) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i6) {
        return this.f17208f.get((i6 * 2) + 1);
    }

    public final void l(int i6, boolean z9) {
        if (z9) {
            i iVar = this.f17207e;
            k.c(iVar);
            iVar.N((this.f20306c * ((long) k.f17184b)) + ((long) i6));
        }
        h();
    }

    public final void m(int i6, Object obj) {
        this.f17208f.set(i6 * 2, obj);
    }

    public final void n(int i6, u uVar) {
        this.f17208f.set((i6 * 2) + 1, uVar);
    }
}
