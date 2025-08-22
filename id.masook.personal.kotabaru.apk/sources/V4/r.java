package V4;

import A1.c;
import S4.B;
import a5.b;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final String f6066a;

    /* renamed from: b  reason: collision with root package name */
    public final Field f6067b;

    /* renamed from: c  reason: collision with root package name */
    public final String f6068c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Method f6069d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ B f6070e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ B f6071f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f6072g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f6073h;

    public r(String str, Field field, Method method, B b9, B b10, boolean z9, boolean z10) {
        this.f6069d = method;
        this.f6070e = b9;
        this.f6071f = b10;
        this.f6072g = z9;
        this.f6073h = z10;
        this.f6066a = str;
        this.f6067b = field;
        this.f6068c = field.getName();
    }

    public final void a(b bVar, Object obj) {
        Object obj2;
        Field field = this.f6067b;
        Method method = this.f6069d;
        if (method != null) {
            try {
                obj2 = method.invoke(obj, new Object[0]);
            } catch (InvocationTargetException e9) {
                throw new RuntimeException(c.k("Accessor ", X4.c.d(method, false), " threw exception"), e9.getCause());
            }
        } else {
            obj2 = field.get(obj);
        }
        if (obj2 != obj) {
            bVar.t(this.f6066a);
            this.f6070e.c(bVar, obj2);
        }
    }
}
