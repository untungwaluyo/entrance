package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.c  reason: case insensitive filesystem */
public abstract class C0279c {

    /* renamed from: a  reason: collision with root package name */
    public static final Class f7416a;

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f7417b;

    static {
        Class<?> cls;
        boolean z9;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f7416a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        if (cls2 != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        f7417b = z9;
    }

    public static boolean a() {
        if (f7416a == null || f7417b) {
            return false;
        }
        return true;
    }
}
