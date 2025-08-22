package R8;

import H0.C0007e;
import K5.h;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: R8.m  reason: case insensitive filesystem */
public final class C0177m extends C0169e {

    /* renamed from: a  reason: collision with root package name */
    public final C0007e f5190a;

    public C0177m(C0007e eVar) {
        this.f5190a = eVar;
    }

    public final C0170f a(Type type, Annotation[] annotationArr) {
        C0007e eVar = null;
        if (X.h(type) != C0168d.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type g5 = X.g(0, (ParameterizedType) type);
            if (!X.l(annotationArr, S.class)) {
                eVar = this.f5190a;
            }
            return new h((Object) g5, (Object) eVar, 20);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
