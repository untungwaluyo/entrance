package com.facetec.sdk;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;

public class gj<T> {

    /* renamed from: b  reason: collision with root package name */
    public static int f11696b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11697e;

    /* renamed from: a  reason: collision with root package name */
    private final Type f11698a;

    /* renamed from: c  reason: collision with root package name */
    private final Class<? super T> f11699c;

    /* renamed from: d  reason: collision with root package name */
    private final int f11700d;

    public gj() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        Class<gj> cls = gj.class;
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == cls) {
                Type a3 = fd.a(parameterizedType.getActualTypeArguments()[0]);
                this.f11698a = a3;
                this.f11699c = fd.c(a3);
                this.f11700d = a3.hashCode();
                return;
            }
        } else if (genericSuperclass == cls) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public static int b() {
        int i6 = f11696b;
        int i9 = i6 % 6727619;
        f11696b = i6 + 1;
        if (i9 != 0) {
            return f11697e;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f11697e = maxMemory;
        return maxMemory;
    }

    public final Type a() {
        return this.f11698a;
    }

    public final Class<? super T> d() {
        return this.f11699c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gj) || !fd.a(this.f11698a, ((gj) obj).f11698a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f11700d;
    }

    public final String toString() {
        return fd.d(this.f11698a);
    }

    public static <T> gj<T> a(Class<T> cls) {
        return new gj<>(cls);
    }

    public static gj<?> d(Type type) {
        return new gj<>(type);
    }

    private gj(Type type) {
        Objects.requireNonNull(type);
        Type a3 = fd.a(type);
        this.f11698a = a3;
        this.f11699c = fd.c(a3);
        this.f11700d = a3.hashCode();
    }
}
