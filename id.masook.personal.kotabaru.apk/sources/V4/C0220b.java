package V4;

import S4.B;
import S4.n;
import a5.C0263a;
import a5.b;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* renamed from: V4.b  reason: case insensitive filesystem */
public final class C0220b extends B {

    /* renamed from: c  reason: collision with root package name */
    public static final C0219a f6007c = new C0219a();

    /* renamed from: a  reason: collision with root package name */
    public final Class f6008a;

    /* renamed from: b  reason: collision with root package name */
    public final A f6009b;

    public C0220b(n nVar, B b9, Class cls) {
        this.f6009b = new A(nVar, b9, cls);
        this.f6008a = cls;
    }

    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.b();
        while (aVar.x()) {
            arrayList.add(this.f6009b.f5999b.b(aVar));
        }
        aVar.r();
        int size = arrayList.size();
        Class cls = this.f6008a;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance(cls, size));
        }
        Object newInstance = Array.newInstance(cls, size);
        for (int i6 = 0; i6 < size; i6++) {
            Array.set(newInstance, i6, arrayList.get(i6));
        }
        return newInstance;
    }

    public final void c(b bVar, Object obj) {
        if (obj == null) {
            bVar.w();
            return;
        }
        bVar.e();
        int length = Array.getLength(obj);
        for (int i6 = 0; i6 < length; i6++) {
            this.f6009b.c(bVar, Array.get(obj, i6));
        }
        bVar.p();
    }
}
