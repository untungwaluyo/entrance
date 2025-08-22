package R8;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

public final class U implements GenericArrayType {

    /* renamed from: a  reason: collision with root package name */
    public final Type f5170a;

    public U(Type type) {
        this.f5170a = type;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof GenericArrayType) || !X.e(this, (GenericArrayType) obj)) {
            return false;
        }
        return true;
    }

    public final Type getGenericComponentType() {
        return this.f5170a;
    }

    public final int hashCode() {
        return this.f5170a.hashCode();
    }

    public final String toString() {
        return X.t(this.f5170a) + "[]";
    }
}
