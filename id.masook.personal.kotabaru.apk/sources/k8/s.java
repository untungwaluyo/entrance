package k8;

import L7.i;
import f8.j0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public abstract class s extends C1376c implements j0 {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20305d = AtomicIntegerFieldUpdater.newUpdater(s.class, "cleanedAndPointers$volatile");

    /* renamed from: c  reason: collision with root package name */
    public final long f20306c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public s(long j, s sVar, int i6) {
        super(sVar);
        this.f20306c = j;
        this.cleanedAndPointers$volatile = i6 << 16;
    }

    public final boolean c() {
        if (f20305d.get(this) != f() || b() == null) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        if (f20305d.addAndGet(this, -65536) != f() || b() == null) {
            return false;
        }
        return true;
    }

    public abstract int f();

    public abstract void g(int i6, i iVar);

    public final void h() {
        if (f20305d.incrementAndGet(this) == f()) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        do {
            atomicIntegerFieldUpdater = f20305d;
            i6 = atomicIntegerFieldUpdater.get(this);
            if (i6 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 65536 + i6));
        return true;
    }
}
