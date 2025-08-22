package V4;

import S4.B;
import S4.C;
import S4.n;
import U4.h;
import W1.u;
import Z4.a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* renamed from: V4.d  reason: case insensitive filesystem */
public final class C0222d implements C {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6013a;

    /* renamed from: b  reason: collision with root package name */
    public final u f6014b;

    public /* synthetic */ C0222d(u uVar, int i6) {
        this.f6013a = i6;
        this.f6014b = uVar;
    }

    public final B a(n nVar, a aVar) {
        Type[] typeArr;
        B b9;
        u uVar = this.f6014b;
        Type type = Object.class;
        switch (this.f6013a) {
            case 0:
                Type type2 = aVar.f6648b;
                Class<Collection> cls = Collection.class;
                Class cls2 = aVar.f6647a;
                if (!cls.isAssignableFrom(cls2)) {
                    return null;
                }
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getUpperBounds()[0];
                }
                h.b(cls.isAssignableFrom(cls2));
                Type k2 = h.k(type2, cls2, h.g(type2, cls2, cls), new HashMap());
                if (k2 instanceof ParameterizedType) {
                    type = ((ParameterizedType) k2).getActualTypeArguments()[0];
                }
                return new C0221c(new A(nVar, nVar.c(new a(type)), type), uVar.c(aVar, false));
            default:
                Type type3 = aVar.f6648b;
                Class<Map> cls3 = Map.class;
                Class cls4 = aVar.f6647a;
                if (!cls3.isAssignableFrom(cls4)) {
                    return null;
                }
                if (Properties.class.isAssignableFrom(cls4)) {
                    Class<String> cls5 = String.class;
                    typeArr = new Type[]{cls5, cls5};
                } else {
                    if (type3 instanceof WildcardType) {
                        type3 = ((WildcardType) type3).getUpperBounds()[0];
                    }
                    h.b(cls3.isAssignableFrom(cls4));
                    Type k5 = h.k(type3, cls4, h.g(type3, cls4, cls3), new HashMap());
                    if (k5 instanceof ParameterizedType) {
                        typeArr = ((ParameterizedType) k5).getActualTypeArguments();
                    } else {
                        typeArr = new Type[]{type, type};
                    }
                }
                Type type4 = typeArr[0];
                Type type5 = typeArr[1];
                if (type4 == Boolean.TYPE || type4 == Boolean.class) {
                    b9 = f0.f6019c;
                } else {
                    b9 = nVar.c(new a(type4));
                }
                return new C0232n(this, new A(nVar, b9, type4), new A(nVar, nVar.c(new a(type5)), type5), uVar.c(aVar, false));
        }
    }
}
