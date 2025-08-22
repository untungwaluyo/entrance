package V4;

import S4.B;
import U4.o;
import a5.C0263a;
import a5.b;
import java.util.Collection;

/* renamed from: V4.c  reason: case insensitive filesystem */
public final class C0221c extends B {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6010a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f6011b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f6012c;

    public C0221c(A a3, o oVar) {
        this.f6011b = a3;
        this.f6012c = oVar;
    }

    public final Object b(C0263a aVar) {
        switch (this.f6010a) {
            case 0:
                if (aVar.z0() == 9) {
                    aVar.v0();
                    return null;
                }
                Collection collection = (Collection) ((o) this.f6012c).d();
                aVar.b();
                while (aVar.x()) {
                    collection.add(((A) this.f6011b).f5999b.b(aVar));
                }
                aVar.r();
                return collection;
            default:
                Object b9 = ((V) this.f6012c).f6003c.b(aVar);
                if (b9 != null) {
                    Class cls = (Class) this.f6011b;
                    if (!cls.isInstance(b9)) {
                        throw new RuntimeException("Expected a " + cls.getName() + " but was " + b9.getClass().getName() + "; at path " + aVar.w(true));
                    }
                }
                return b9;
        }
    }

    public final void c(b bVar, Object obj) {
        switch (this.f6010a) {
            case 0:
                Collection<Object> collection = (Collection) obj;
                if (collection == null) {
                    bVar.w();
                    return;
                }
                bVar.e();
                for (Object c9 : collection) {
                    ((A) this.f6011b).c(bVar, c9);
                }
                bVar.p();
                return;
            default:
                ((V) this.f6012c).f6003c.c(bVar, obj);
                return;
        }
    }

    public C0221c(V v9, Class cls) {
        this.f6012c = v9;
        this.f6011b = cls;
    }
}
