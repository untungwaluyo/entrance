package V4;

import A1.c;
import U4.o;
import a5.C0263a;
import java.lang.reflect.Field;

/* renamed from: V4.t  reason: case insensitive filesystem */
public final class C0237t extends C0236s {

    /* renamed from: b  reason: collision with root package name */
    public final o f6075b;

    public C0237t(o oVar, C0238u uVar) {
        super(uVar);
        this.f6075b = oVar;
    }

    public final Object d() {
        return this.f6075b.d();
    }

    public final void f(Object obj, C0263a aVar, r rVar) {
        Object b9 = rVar.f6071f.b(aVar);
        if (b9 != null || !rVar.f6072g) {
            Field field = rVar.f6067b;
            if (!rVar.f6073h) {
                field.set(obj, b9);
                return;
            }
            throw new RuntimeException(c.j("Cannot set value of 'static final' ", X4.c.d(field, false)));
        }
    }

    public final Object e(Object obj) {
        return obj;
    }
}
