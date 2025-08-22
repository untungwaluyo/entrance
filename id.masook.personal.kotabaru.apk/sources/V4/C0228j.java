package V4;

import S4.B;
import T4.b;
import a5.C0263a;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: V4.j  reason: case insensitive filesystem */
public final class C0228j extends B {

    /* renamed from: d  reason: collision with root package name */
    public static final C0227i f6046d = new C0227i();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6047a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f6048b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f6049c = new HashMap();

    public C0228j(Class cls) {
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i6 = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i6] = field;
                    i6++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i6);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum enumR = (Enum) field2.get((Object) null);
                String name = enumR.name();
                String str = enumR.toString();
                b bVar = (b) field2.getAnnotation(b.class);
                if (bVar != null) {
                    name = bVar.value();
                    for (String put : bVar.alternate()) {
                        this.f6047a.put(put, enumR);
                    }
                }
                this.f6047a.put(name, enumR);
                this.f6048b.put(str, enumR);
                this.f6049c.put(enumR, name);
            }
        } catch (IllegalAccessException e9) {
            throw new AssertionError(e9);
        }
    }

    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        String x02 = aVar.x0();
        Enum enumR = (Enum) this.f6047a.get(x02);
        if (enumR == null) {
            return (Enum) this.f6048b.get(x02);
        }
        return enumR;
    }

    public final void c(a5.b bVar, Object obj) {
        String str;
        Enum enumR = (Enum) obj;
        if (enumR == null) {
            str = null;
        } else {
            str = (String) this.f6049c.get(enumR);
        }
        bVar.t0(str);
    }
}
