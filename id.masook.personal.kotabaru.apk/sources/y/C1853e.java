package y;

import com.bumptech.glide.d;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: y.e  reason: case insensitive filesystem */
public final class C1853e extends d {

    /* renamed from: i  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f24343i;
    public final AtomicReferenceFieldUpdater j;

    /* renamed from: k  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f24344k;

    /* renamed from: l  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f24345l;

    /* renamed from: m  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f24346m;

    public C1853e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f24343i = atomicReferenceFieldUpdater;
        this.j = atomicReferenceFieldUpdater2;
        this.f24344k = atomicReferenceFieldUpdater3;
        this.f24345l = atomicReferenceFieldUpdater4;
        this.f24346m = atomicReferenceFieldUpdater5;
    }

    public final boolean c(C1856h hVar, C1852d dVar, C1852d dVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f24345l;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, dVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == dVar);
        return false;
    }

    public final boolean d(C1856h hVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f24346m;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == obj);
        return false;
    }

    public final boolean e(C1856h hVar, C1855g gVar, C1855g gVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f24344k;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, gVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
        return false;
    }

    public final void w(C1855g gVar, C1855g gVar2) {
        this.j.lazySet(gVar, gVar2);
    }

    public final void x(C1855g gVar, Thread thread) {
        this.f24343i.lazySet(gVar, thread);
    }
}
