package P4;

import O4.a;

public final class c implements b, a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4574a;

    public c(Object obj) {
        this.f4574a = obj;
    }

    public static c a(Object obj) {
        if (obj != null) {
            return new c(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    public final Object get() {
        return this.f4574a;
    }
}
