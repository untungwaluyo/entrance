package P2;

import I2.D;
import P3.d;
import S2.a;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;
import kotlin.jvm.internal.j;

public final class b extends d implements a {

    /* renamed from: h  reason: collision with root package name */
    public final Object f4541h;

    public b(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 2);
        this.f4541h = obj;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [P2.a, S2.a] */
    public static a R(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        if (queryLocalInterface instanceof a) {
            return (a) queryLocalInterface;
        }
        return new a(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 1);
    }

    public static Object S(a aVar) {
        if (aVar instanceof b) {
            return ((b) aVar).f4541h;
        }
        IBinder asBinder = aVar.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i6 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i6++;
                field = field2;
            }
        }
        if (i6 == 1) {
            D.g(field);
            if (!field.isAccessible()) {
                field.setAccessible(true);
                try {
                    return field.get(asBinder);
                } catch (NullPointerException e9) {
                    throw new IllegalArgumentException("Binder object is null.", e9);
                } catch (IllegalAccessException e10) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
                }
            } else {
                throw new IllegalArgumentException("IObjectWrapper declared field not private!");
            }
        } else {
            throw new IllegalArgumentException(j.e(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
        }
    }
}
