package f8;

import I0.C0053j;
import L7.a;
import V7.l;
import java.util.concurrent.CancellationException;

public final class h0 extends a implements X {

    /* renamed from: b  reason: collision with root package name */
    public static final h0 f16249b = new a(C0962s.f16272b);

    public final boolean b() {
        return true;
    }

    public final H c(boolean z9, boolean z10, C0053j jVar) {
        return i0.f16251a;
    }

    public final H d(l lVar) {
        return i0.f16251a;
    }

    public final boolean isCancelled() {
        return false;
    }

    public final C0955k p(e0 e0Var) {
        return i0.f16251a;
    }

    public final boolean start() {
        return false;
    }

    public final CancellationException t() {
        throw new IllegalStateException("This job is always active");
    }

    public final String toString() {
        return "NonCancellable";
    }

    public final void a(CancellationException cancellationException) {
    }
}
