package Z4;

import U4.h;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Objects;

public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Class f6647a;

    /* renamed from: b  reason: collision with root package name */
    public final Type f6648b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6649c;

    public a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        Class<a> cls = a.class;
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == cls) {
                Type a3 = h.a(parameterizedType.getActualTypeArguments()[0]);
                if (!Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true")) {
                    a(a3);
                }
                this.f6648b = a3;
                this.f6647a = h.h(a3);
                this.f6649c = a3.hashCode();
                return;
            }
        } else if (genericSuperclass == cls) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("type-token-raw"));
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public static void a(Type type) {
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            throw new IllegalArgumentException("TypeToken type argument must not contain a type variable; captured type variable " + typeVariable.getName() + " declared by " + typeVariable.getGenericDeclaration() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("typetoken-type-variable"));
        } else if (type instanceof GenericArrayType) {
            a(((GenericArrayType) type).getGenericComponentType());
        } else {
            int i6 = 0;
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type ownerType = parameterizedType.getOwnerType();
                if (ownerType != null) {
                    a(ownerType);
                }
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                int length = actualTypeArguments.length;
                while (i6 < length) {
                    a(actualTypeArguments[i6]);
                    i6++;
                }
            } else if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                for (Type a3 : wildcardType.getLowerBounds()) {
                    a(a3);
                }
                Type[] upperBounds = wildcardType.getUpperBounds();
                int length2 = upperBounds.length;
                while (i6 < length2) {
                    a(upperBounds[i6]);
                    i6++;
                }
            } else if (type == null) {
                throw new IllegalArgumentException("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (h.e(this.f6648b, ((a) obj).f6648b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6649c;
    }

    public final String toString() {
        return h.l(this.f6648b);
    }

    public a(Type type) {
        Objects.requireNonNull(type);
        Type a3 = h.a(type);
        this.f6648b = a3;
        this.f6647a = h.h(a3);
        this.f6649c = a3.hashCode();
    }
}
