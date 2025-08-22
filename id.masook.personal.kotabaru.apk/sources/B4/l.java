package b4;

import B4.b;

public final class l implements b {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f8875c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f8876a = f8875c;

    /* renamed from: b  reason: collision with root package name */
    public volatile b f8877b;

    public l(b bVar) {
        this.f8877b = bVar;
    }

    public final Object get() {
        Object obj = this.f8876a;
        Object obj2 = f8875c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f8876a;
                    if (obj == obj2) {
                        obj = this.f8877b.get();
                        this.f8876a = obj;
                        this.f8877b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
