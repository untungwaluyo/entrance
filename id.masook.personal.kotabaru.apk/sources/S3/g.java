package S3;

import java.io.Serializable;
import java.util.Arrays;

public final class g implements d, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5284a;

    public g(Object obj) {
        this.f5284a = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        Object obj2 = this.f5284a;
        Object obj3 = ((g) obj).f5284a;
        if (obj2 == obj3 || obj2.equals(obj3)) {
            return true;
        }
        return false;
    }

    public final Object get() {
        return this.f5284a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5284a});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f5284a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 22);
        sb.append("Suppliers.ofInstance(");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
