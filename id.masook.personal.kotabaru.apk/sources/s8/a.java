package S8;

import K4.c;
import R8.C0174j;
import R8.C0175k;
import S4.n;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

public final class a extends C0174j {

    /* renamed from: a  reason: collision with root package name */
    public final n f5396a;

    public a(n nVar) {
        this.f5396a = nVar;
    }

    public final C0175k a(Type type) {
        Z4.a aVar = new Z4.a(type);
        n nVar = this.f5396a;
        return new b(nVar, nVar.c(aVar));
    }

    public final C0175k b(Type type, Annotation[] annotationArr, D8.a aVar) {
        Z4.a aVar2 = new Z4.a(type);
        n nVar = this.f5396a;
        return new c(nVar, nVar.c(aVar2));
    }
}
