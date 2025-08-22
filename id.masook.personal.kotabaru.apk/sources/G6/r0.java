package g6;

import d0.g;

public final class r0 extends g {

    /* renamed from: t  reason: collision with root package name */
    public long f16722t;

    public final void A() {
        synchronized (this) {
            this.f16722t = 2;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16722t = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16722t != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
