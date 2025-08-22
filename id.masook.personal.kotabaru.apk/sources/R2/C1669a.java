package r2;

import G7.a;

/* renamed from: r2.a  reason: case insensitive filesystem */
public final class C1669a implements a {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f22795c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile C1670b f22796a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f22797b;

    /* JADX WARNING: type inference failed for: r0v1, types: [G7.a, r2.a, java.lang.Object] */
    public static a a(C1670b bVar) {
        if (bVar instanceof C1669a) {
            return bVar;
        }
        ? obj = new Object();
        obj.f22797b = f22795c;
        obj.f22796a = bVar;
        return obj;
    }

    public final Object get() {
        Object obj = this.f22797b;
        Object obj2 = f22795c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f22797b;
                    if (obj == obj2) {
                        obj = this.f22796a.get();
                        Object obj3 = this.f22797b;
                        if (obj3 != obj2) {
                            if (obj3 != obj) {
                                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                            }
                        }
                        this.f22797b = obj;
                        this.f22796a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
