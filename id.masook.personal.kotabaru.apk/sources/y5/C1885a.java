package y5;

/* renamed from: y5.a  reason: case insensitive filesystem */
public final class C1885a implements C1887c {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f24528c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile C1886b f24529a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f24530b;

    public final Object get() {
        Object obj = this.f24530b;
        Object obj2 = f24528c;
        if (obj == obj2) {
            synchronized (this) {
                obj = this.f24530b;
                if (obj == obj2) {
                    obj = this.f24529a.get();
                    Object obj3 = this.f24530b;
                    if (obj3 != obj2) {
                        if (obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                    }
                    this.f24530b = obj;
                    this.f24529a = null;
                }
            }
        }
        return obj;
    }
}
