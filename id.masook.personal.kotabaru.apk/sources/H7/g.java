package H7;

import java.io.Serializable;
import kotlin.jvm.internal.k;

public final class g implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Object f2047a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2048b;

    public g(Object obj, Object obj2) {
        this.f2047a = obj;
        this.f2048b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (k.a(this.f2047a, gVar.f2047a) && k.a(this.f2048b, gVar.f2048b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        Object obj = this.f2047a;
        if (obj == null) {
            i6 = 0;
        } else {
            i6 = obj.hashCode();
        }
        int i10 = i6 * 31;
        Object obj2 = this.f2048b;
        if (obj2 != null) {
            i9 = obj2.hashCode();
        }
        return i10 + i9;
    }

    public final String toString() {
        return "(" + this.f2047a + ", " + this.f2048b + ')';
    }
}
