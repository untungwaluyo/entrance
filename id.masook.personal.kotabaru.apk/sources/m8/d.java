package m8;

import L7.i;
import L7.j;
import f8.P;
import f8.r;
import java.util.concurrent.Executor;
import k8.C1375b;
import k8.v;

public final class d extends P implements Executor {

    /* renamed from: c  reason: collision with root package name */
    public static final d f20640c = new r();

    /* renamed from: d  reason: collision with root package name */
    public static final r f20641d;

    /* JADX WARNING: type inference failed for: r0v0, types: [m8.d, f8.r] */
    static {
        l lVar = l.f20654c;
        int i6 = v.f20310a;
        if (64 >= i6) {
            i6 = 64;
        }
        f20641d = lVar.p0(C1375b.l("kotlinx.coroutines.io.parallelism", i6, 12));
    }

    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    public final void execute(Runnable runnable) {
        x(j.f3822a, runnable);
    }

    public final r p0(int i6) {
        return l.f20654c.p0(1);
    }

    public final String toString() {
        return "Dispatchers.IO";
    }

    public final void x(i iVar, Runnable runnable) {
        f20641d.x(iVar, runnable);
    }

    public final void y(i iVar, Runnable runnable) {
        f20641d.y(iVar, runnable);
    }

    public final Executor q0() {
        return this;
    }
}
