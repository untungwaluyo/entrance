package androidx.datastore.preferences.protobuf;

public final class r implements J {

    /* renamed from: b  reason: collision with root package name */
    public static final r f7491b = new r(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7492a;

    public /* synthetic */ r(int i6) {
        this.f7492a = i6;
    }

    public final T a(Class cls) {
        switch (this.f7492a) {
            case 0:
                Class<C0296u> cls2 = C0296u.class;
                if (cls2.isAssignableFrom(cls)) {
                    try {
                        return (T) C0296u.f(cls.asSubclass(cls2)).e(3);
                    } catch (Exception e9) {
                        throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e9);
                    }
                } else {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    public final boolean b(Class cls) {
        switch (this.f7492a) {
            case 0:
                return C0296u.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
