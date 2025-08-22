package y;

import U3.b;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: y.l  reason: case insensitive filesystem */
public final class C1860l implements b {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f24362a;

    /* renamed from: b  reason: collision with root package name */
    public final C1859k f24363b = new C1859k(this);

    public C1860l(C1857i iVar) {
        this.f24362a = new WeakReference(iVar);
    }

    public final void b(Runnable runnable, Executor executor) {
        this.f24363b.b(runnable, executor);
    }

    public final boolean cancel(boolean z9) {
        C1857i iVar = (C1857i) this.f24362a.get();
        boolean cancel = this.f24363b.cancel(z9);
        if (cancel && iVar != null) {
            iVar.f24357a = null;
            iVar.f24358b = null;
            iVar.f24359c.j((Object) null);
        }
        return cancel;
    }

    public final Object get() {
        return this.f24363b.get();
    }

    public final boolean isCancelled() {
        return this.f24363b.f24354a instanceof C1849a;
    }

    public final boolean isDone() {
        return this.f24363b.isDone();
    }

    public final String toString() {
        return this.f24363b.toString();
    }

    public final Object get(long j, TimeUnit timeUnit) {
        return this.f24363b.get(j, timeUnit);
    }
}
