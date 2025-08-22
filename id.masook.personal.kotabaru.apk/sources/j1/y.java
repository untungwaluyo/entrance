package J1;

import C.c;
import e2.C0864b;
import e2.C0866d;
import e2.C0867e;
import z4.d;

public final class y implements z, C0864b {

    /* renamed from: e  reason: collision with root package name */
    public static final c f3101e = C0866d.a(20, new d(6));

    /* renamed from: a  reason: collision with root package name */
    public final C0867e f3102a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public z f3103b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3104c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3105d;

    public final synchronized void a() {
        this.f3102a.a();
        if (this.f3104c) {
            this.f3104c = false;
            if (this.f3105d) {
                e();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    public final C0867e b() {
        return this.f3102a;
    }

    public final int c() {
        return this.f3103b.c();
    }

    public final Class d() {
        return this.f3103b.d();
    }

    public final synchronized void e() {
        this.f3102a.a();
        this.f3105d = true;
        if (!this.f3104c) {
            this.f3103b.e();
            this.f3103b = null;
            f3101e.A(this);
        }
    }

    public final Object get() {
        return this.f3103b.get();
    }
}
