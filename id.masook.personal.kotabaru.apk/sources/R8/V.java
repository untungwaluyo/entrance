package R8;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

public final class V implements ParameterizedType {

    /* renamed from: a  reason: collision with root package name */
    public final Type f5171a;

    /* renamed from: b  reason: collision with root package name */
    public final Type f5172b;

    /* renamed from: c  reason: collision with root package name */
    public final Type[] f5173c;

    public V(Type type, Type type2, Type... typeArr) {
        boolean z9;
        if (type2 instanceof Class) {
            boolean z10 = true;
            if (type == null) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9 != (((Class) type2).getEnclosingClass() != null ? false : z10)) {
                throw new IllegalArgumentException();
            }
        }
        for (Type type3 : typeArr) {
            Objects.requireNonNull(type3, "typeArgument == null");
            X.d(type3);
        }
        this.f5171a = type;
        this.f5172b = type2;
        this.f5173c = (Type[]) typeArr.clone();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType) || !X.e(this, (ParameterizedType) obj)) {
            return false;
        }
        return true;
    }

    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f5173c.clone();
    }

    public final Type getOwnerType() {
        return this.f5171a;
    }

    public final Type getRawType() {
        return this.f5172b;
    }

    public final int hashCode() {
        int i6;
        int hashCode = Arrays.hashCode(this.f5173c) ^ this.f5172b.hashCode();
        Type type = this.f5171a;
        if (type != null) {
            i6 = type.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        Type[] typeArr = this.f5173c;
        int length = typeArr.length;
        Type type = this.f5172b;
        if (length == 0) {
            return X.t(type);
        }
        StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
        sb.append(X.t(type));
        sb.append("<");
        sb.append(X.t(typeArr[0]));
        for (int i6 = 1; i6 < typeArr.length; i6++) {
            sb.append(", ");
            sb.append(X.t(typeArr[i6]));
        }
        sb.append(">");
        return sb.toString();
    }
}
