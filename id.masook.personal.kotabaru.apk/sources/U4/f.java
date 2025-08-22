package U4;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

public final class f implements ParameterizedType, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Type f5586a;

    /* renamed from: b  reason: collision with root package name */
    public final Type f5587b;

    /* renamed from: c  reason: collision with root package name */
    public final Type[] f5588c;

    public f(Type type, Class cls, Type... typeArr) {
        Type type2;
        Objects.requireNonNull(cls);
        if (type != null || Modifier.isStatic(cls.getModifiers()) || cls.getDeclaringClass() == null) {
            if (type == null) {
                type2 = null;
            } else {
                type2 = h.a(type);
            }
            this.f5586a = type2;
            this.f5587b = h.a(cls);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f5588c = typeArr2;
            int length = typeArr2.length;
            for (int i6 = 0; i6 < length; i6++) {
                Objects.requireNonNull(this.f5588c[i6]);
                h.c(this.f5588c[i6]);
                Type[] typeArr3 = this.f5588c;
                typeArr3[i6] = h.a(typeArr3[i6]);
            }
            return;
        }
        throw new IllegalArgumentException("Must specify owner type for " + cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType) || !h.e(this, (ParameterizedType) obj)) {
            return false;
        }
        return true;
    }

    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f5588c.clone();
    }

    public final Type getOwnerType() {
        return this.f5586a;
    }

    public final Type getRawType() {
        return this.f5587b;
    }

    public final int hashCode() {
        int i6;
        int hashCode = Arrays.hashCode(this.f5588c) ^ this.f5587b.hashCode();
        Type type = this.f5586a;
        if (type != null) {
            i6 = type.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        Type[] typeArr = this.f5588c;
        int length = typeArr.length;
        Type type = this.f5587b;
        if (length == 0) {
            return h.l(type);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(h.l(type));
        sb.append("<");
        sb.append(h.l(typeArr[0]));
        for (int i6 = 1; i6 < length; i6++) {
            sb.append(", ");
            sb.append(h.l(typeArr[i6]));
        }
        sb.append(">");
        return sb.toString();
    }
}
