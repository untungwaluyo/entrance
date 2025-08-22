package H1;

import A1.c;
import android.text.TextUtils;
import z4.d;

public final class g {

    /* renamed from: e  reason: collision with root package name */
    public static final d f1875e = new d(3);

    /* renamed from: a  reason: collision with root package name */
    public final Object f1876a;

    /* renamed from: b  reason: collision with root package name */
    public final f f1877b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1878c;

    /* renamed from: d  reason: collision with root package name */
    public volatile byte[] f1879d;

    public g(String str, Object obj, f fVar) {
        if (!TextUtils.isEmpty(str)) {
            this.f1878c = str;
            this.f1876a = obj;
            this.f1877b = fVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    public static g a(Object obj, String str) {
        return new g(str, obj, f1875e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f1878c.equals(((g) obj).f1878c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1878c.hashCode();
    }

    public final String toString() {
        return c.n(new StringBuilder("Option{key='"), this.f1878c, "'}");
    }
}
