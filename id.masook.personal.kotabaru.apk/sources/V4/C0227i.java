package V4;

import S4.B;
import S4.C;
import S4.n;
import Z4.a;

/* renamed from: V4.i  reason: case insensitive filesystem */
public class C0227i implements C {
    public final B a(n nVar, a aVar) {
        Class<? super Enum> cls = aVar.f6647a;
        Class<Enum> cls2 = Enum.class;
        if (!cls2.isAssignableFrom(cls) || cls == cls2) {
            return null;
        }
        if (!cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        return new C0228j(cls);
    }
}
