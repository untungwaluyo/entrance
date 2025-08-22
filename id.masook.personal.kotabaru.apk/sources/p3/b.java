package P3;

public final class b implements c {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f4543c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile c f4544a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f4545b;

    /* JADX WARNING: type inference failed for: r0v1, types: [P3.b, java.lang.Object, P3.c] */
    public static c b(c cVar) {
        if (cVar instanceof b) {
            return cVar;
        }
        ? obj = new Object();
        obj.f4545b = f4543c;
        obj.f4544a = cVar;
        return obj;
    }

    public final Object a() {
        Object obj = this.f4545b;
        Object obj2 = f4543c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f4545b;
                    if (obj == obj2) {
                        obj = this.f4544a.a();
                        Object obj3 = this.f4545b;
                        if (obj3 != obj2) {
                            if (obj3 != obj) {
                                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                            }
                        }
                        this.f4545b = obj;
                        this.f4544a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
