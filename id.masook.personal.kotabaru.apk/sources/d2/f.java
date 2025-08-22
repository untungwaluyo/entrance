package d2;

import V2.d;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final d f15660a = new d(2);

    /* renamed from: b  reason: collision with root package name */
    public static final d f15661b = new d(3);

    public static void a(String str, boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void b(Object obj) {
        c(obj, "Argument must not be null");
    }

    public static void c(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }
}
