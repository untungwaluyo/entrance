package androidx.datastore.preferences.protobuf;

public final class C implements J {

    /* renamed from: a  reason: collision with root package name */
    public J[] f7349a;

    public final T a(Class cls) {
        for (J j : this.f7349a) {
            if (j.b(cls)) {
                return j.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public final boolean b(Class cls) {
        for (J b9 : this.f7349a) {
            if (b9.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
