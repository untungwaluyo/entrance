package androidx.lifecycle;

import x0.C1836b;

public abstract class X {

    /* renamed from: a  reason: collision with root package name */
    public final C1836b f7609a = new C1836b();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        C1836b bVar = this.f7609a;
        if (bVar == null) {
            return;
        }
        if (bVar.f23958d) {
            C1836b.a(autoCloseable);
            return;
        }
        synchronized (bVar.f23955a) {
            autoCloseable2 = (AutoCloseable) bVar.f23956b.put(str, autoCloseable);
        }
        C1836b.a(autoCloseable2);
    }

    public final void b() {
        C1836b bVar = this.f7609a;
        if (bVar != null && !bVar.f23958d) {
            bVar.f23958d = true;
            synchronized (bVar.f23955a) {
                try {
                    for (AutoCloseable a3 : bVar.f23956b.values()) {
                        C1836b.a(a3);
                    }
                    for (AutoCloseable a7 : bVar.f23957c) {
                        C1836b.a(a7);
                    }
                    bVar.f23957c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        C1836b bVar = this.f7609a;
        if (bVar == null) {
            return null;
        }
        synchronized (bVar.f23955a) {
            autoCloseable = (AutoCloseable) bVar.f23956b.get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
