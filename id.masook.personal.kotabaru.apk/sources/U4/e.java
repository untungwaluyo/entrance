package U4;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

public final class e implements GenericArrayType, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Type f5585a;

    public e(Type type) {
        Objects.requireNonNull(type);
        this.f5585a = h.a(type);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof GenericArrayType) || !h.e(this, (GenericArrayType) obj)) {
            return false;
        }
        return true;
    }

    public final Type getGenericComponentType() {
        return this.f5585a;
    }

    public final int hashCode() {
        return this.f5585a.hashCode();
    }

    public final String toString() {
        return h.l(this.f5585a) + "[]";
    }
}
