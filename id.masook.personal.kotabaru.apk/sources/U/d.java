package U;

import kotlin.jvm.internal.k;

public final class d extends c {

    /* renamed from: c  reason: collision with root package name */
    public final Object f5516c = new Object();

    public d(int i6) {
        super(i6);
    }

    public final Object a() {
        Object a3;
        synchronized (this.f5516c) {
            a3 = super.a();
        }
        return a3;
    }

    public final boolean c(Object obj) {
        boolean c9;
        k.f(obj, "instance");
        synchronized (this.f5516c) {
            c9 = super.c(obj);
        }
        return c9;
    }
}
