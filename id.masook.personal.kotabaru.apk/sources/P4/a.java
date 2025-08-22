package P4;

public final class a implements G7.a, O4.a {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f4571c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile G7.a f4572a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f4573b = f4571c;

    public a(G7.a aVar) {
        this.f4572a = aVar;
    }

    public static G7.a a(b bVar) {
        if (bVar instanceof a) {
            return bVar;
        }
        return new a(bVar);
    }

    public final Object get() {
        Object obj = this.f4573b;
        Object obj2 = f4571c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f4573b;
                    if (obj == obj2) {
                        obj = this.f4572a.get();
                        Object obj3 = this.f4573b;
                        if (obj3 != obj2) {
                            if (obj3 != obj) {
                                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                            }
                        }
                        this.f4573b = obj;
                        this.f4572a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
