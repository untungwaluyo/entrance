package p1;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: p1.A  reason: case insensitive filesystem */
public final class C1569A extends FutureTask {

    /* renamed from: a  reason: collision with root package name */
    public C1570B f21964a;

    public final void done() {
        try {
            if (isCancelled()) {
                this.f21964a = null;
                return;
            }
            this.f21964a.f((z) get());
            this.f21964a = null;
        } catch (InterruptedException | ExecutionException e9) {
            this.f21964a.f(new z(e9));
        } catch (Throwable th) {
            this.f21964a = null;
            throw th;
        }
    }
}
