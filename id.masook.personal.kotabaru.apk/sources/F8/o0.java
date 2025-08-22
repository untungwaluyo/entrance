package f8;

import android.support.v4.media.session.h;
import k8.r;

public final class o0 extends r implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    public final long f16262e;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public o0(long r2, K0.n r4) {
        /*
            r1 = this;
            L7.i r0 = r4.f4370b
            kotlin.jvm.internal.k.c(r0)
            r1.<init>(r4, r0)
            r1.f16262e = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.o0.<init>(long, K0.n):void");
    }

    public final String T() {
        return super.T() + "(timeMillis=" + this.f16262e + ')';
    }

    public final void run() {
        C0966w.k(this.f16223c);
        y(new n0(h.p(new StringBuilder("Timed out waiting for "), this.f16262e, " ms"), this));
    }
}
