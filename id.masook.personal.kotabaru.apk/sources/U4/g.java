package U4;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

public final class g implements WildcardType, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Type f5589a;

    /* renamed from: b  reason: collision with root package name */
    public final Type f5590b;

    public g(Type[] typeArr, Type[] typeArr2) {
        boolean z9;
        boolean z10;
        boolean z11 = true;
        if (typeArr2.length <= 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        h.b(z9);
        if (typeArr.length == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        h.b(z10);
        if (typeArr2.length == 1) {
            Objects.requireNonNull(typeArr2[0]);
            h.c(typeArr2[0]);
            Class<Object> cls = Object.class;
            h.b(typeArr[0] != cls ? false : z11);
            this.f5590b = h.a(typeArr2[0]);
            this.f5589a = cls;
            return;
        }
        Objects.requireNonNull(typeArr[0]);
        h.c(typeArr[0]);
        this.f5590b = null;
        this.f5589a = h.a(typeArr[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof WildcardType) || !h.e(this, (WildcardType) obj)) {
            return false;
        }
        return true;
    }

    public final Type[] getLowerBounds() {
        Type type = this.f5590b;
        if (type == null) {
            return h.f5591a;
        }
        return new Type[]{type};
    }

    public final Type[] getUpperBounds() {
        return new Type[]{this.f5589a};
    }

    public final int hashCode() {
        int i6;
        Type type = this.f5590b;
        if (type != null) {
            i6 = type.hashCode() + 31;
        } else {
            i6 = 1;
        }
        return i6 ^ (this.f5589a.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f5590b;
        if (type != null) {
            return "? super " + h.l(type);
        }
        Class<Object> cls = Object.class;
        Type type2 = this.f5589a;
        if (type2 == cls) {
            return "?";
        }
        return "? extends " + h.l(type2);
    }
}
