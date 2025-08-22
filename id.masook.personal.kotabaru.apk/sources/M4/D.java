package M4;

import kotlin.jvm.internal.k;

public final class D {

    /* renamed from: a  reason: collision with root package name */
    public final String f3936a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3937b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3938c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3939d;

    public D(String str, int i6, int i9, boolean z9) {
        this.f3936a = str;
        this.f3937b = i6;
        this.f3938c = i9;
        this.f3939d = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d9 = (D) obj;
        if (k.a(this.f3936a, d9.f3936a) && this.f3937b == d9.f3937b && this.f3938c == d9.f3938c && this.f3939d == d9.f3939d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((this.f3936a.hashCode() * 31) + this.f3937b) * 31) + this.f3938c) * 31;
        boolean z9 = this.f3939d;
        if (z9) {
            z9 = true;
        }
        return hashCode + (z9 ? 1 : 0);
    }

    public final String toString() {
        return "ProcessDetails(processName=" + this.f3936a + ", pid=" + this.f3937b + ", importance=" + this.f3938c + ", isDefaultProcess=" + this.f3939d + ')';
    }
}
