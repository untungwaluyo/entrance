package kotlin.jvm.internal;

public final class n implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Class f20325a;

    public n(Class cls, String str) {
        k.f(cls, "jClass");
        this.f20325a = cls;
    }

    public final Class a() {
        return this.f20325a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            if (k.a(this.f20325a, ((n) obj).f20325a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f20325a.hashCode();
    }

    public final String toString() {
        return this.f20325a + " (Kotlin reflection is not available)";
    }
}
