package R8;

import A8.c;
import L8.h;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import y1.C1868e;

/* renamed from: R8.i  reason: case insensitive filesystem */
public final class C0173i extends C0169e {
    public final C0170f a(Type type, Annotation[] annotationArr) {
        if (X.h(type) != c.k()) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type g5 = X.g(0, (ParameterizedType) type);
            if (X.h(g5) != P.class) {
                return new h((Object) g5, 13);
            }
            if (g5 instanceof ParameterizedType) {
                return new C1868e(X.g(0, (ParameterizedType) g5), 13);
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
