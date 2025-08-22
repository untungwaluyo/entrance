package U4;

import S4.B;
import S4.C;
import S4.n;
import V3.b;
import X4.c;
import Z4.a;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class d implements C, Cloneable {

    /* renamed from: c  reason: collision with root package name */
    public static final d f5582c = new d();

    /* renamed from: a  reason: collision with root package name */
    public final List f5583a = Collections.emptyList();

    /* renamed from: b  reason: collision with root package name */
    public final List f5584b = Collections.emptyList();

    public final B a(n nVar, a aVar) {
        Class cls = aVar.f6647a;
        boolean b9 = b(cls, true);
        boolean b10 = b(cls, false);
        if (b9 || b10) {
            return new c(this, b10, b9, nVar, aVar);
        }
        return null;
    }

    public final boolean b(Class cls, boolean z9) {
        List list;
        if (!z9 && !Enum.class.isAssignableFrom(cls)) {
            b bVar = c.f6378a;
            if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
                return true;
            }
        }
        if (z9) {
            list = this.f5583a;
        } else {
            list = this.f5584b;
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return false;
        }
        throw A1.c.f(it);
    }

    public final Object clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e9) {
            throw new AssertionError(e9);
        }
    }
}
