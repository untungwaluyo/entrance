package R8;

import java.util.concurrent.CompletableFuture;

/* renamed from: R8.h  reason: case insensitive filesystem */
public final class C0172h extends CompletableFuture {

    /* renamed from: a  reason: collision with root package name */
    public final C0187x f5187a;

    public C0172h(C0187x xVar) {
        this.f5187a = xVar;
    }

    public final boolean cancel(boolean z9) {
        if (z9) {
            this.f5187a.cancel();
        }
        return super.cancel(z9);
    }
}
