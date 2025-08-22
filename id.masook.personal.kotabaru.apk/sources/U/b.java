package U;

import java.util.Objects;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5512a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f5513b;

    public b(Object obj, Object obj2) {
        this.f5512a = obj;
        this.f5513b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!Objects.equals(bVar.f5512a, this.f5512a) || !Objects.equals(bVar.f5513b, this.f5513b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        Object obj = this.f5512a;
        if (obj == null) {
            i6 = 0;
        } else {
            i6 = obj.hashCode();
        }
        Object obj2 = this.f5513b;
        if (obj2 != null) {
            i9 = obj2.hashCode();
        }
        return i9 ^ i6;
    }

    public final String toString() {
        return "Pair{" + this.f5512a + " " + this.f5513b + "}";
    }
}
