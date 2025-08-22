package V4;

import S4.B;
import S4.C;
import S4.n;
import U4.h;
import Z4.a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* renamed from: V4.a  reason: case insensitive filesystem */
public class C0219a implements C {
    public final B a(n nVar, a aVar) {
        Type type;
        Type type2 = aVar.f6648b;
        boolean z9 = type2 instanceof GenericArrayType;
        if (!z9 && (!(type2 instanceof Class) || !((Class) type2).isArray())) {
            return null;
        }
        if (z9) {
            type = ((GenericArrayType) type2).getGenericComponentType();
        } else {
            type = ((Class) type2).getComponentType();
        }
        return new C0220b(nVar, nVar.c(new a(type)), h.h(type));
    }
}
