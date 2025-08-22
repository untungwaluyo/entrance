package J1;

import d2.f;

public final class t implements z {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3083a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3084b;

    /* renamed from: c  reason: collision with root package name */
    public final z f3085c;

    /* renamed from: d  reason: collision with root package name */
    public final n f3086d;

    /* renamed from: e  reason: collision with root package name */
    public final s f3087e;

    /* renamed from: f  reason: collision with root package name */
    public int f3088f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3089g;

    public t(z zVar, boolean z9, boolean z10, s sVar, n nVar) {
        f.c(zVar, "Argument must not be null");
        this.f3085c = zVar;
        this.f3083a = z9;
        this.f3084b = z10;
        this.f3087e = sVar;
        f.c(nVar, "Argument must not be null");
        this.f3086d = nVar;
    }

    public final synchronized void a() {
        if (!this.f3089g) {
            this.f3088f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    public final void b() {
        boolean z9;
        synchronized (this) {
            int i6 = this.f3088f;
            if (i6 > 0) {
                z9 = true;
                int i9 = i6 - 1;
                this.f3088f = i9;
                if (i9 != 0) {
                    z9 = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z9) {
            this.f3086d.e(this.f3087e, this);
        }
    }

    public final int c() {
        return this.f3085c.c();
    }

    public final Class d() {
        return this.f3085c.d();
    }

    public final synchronized void e() {
        if (this.f3088f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f3089g) {
            this.f3089g = true;
            if (this.f3084b) {
                this.f3085c.e();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    public final Object get() {
        return this.f3085c.get();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f3083a + ", listener=" + this.f3086d + ", key=" + this.f3087e + ", acquired=" + this.f3088f + ", isRecycled=" + this.f3089g + ", resource=" + this.f3085c + '}';
    }
}
