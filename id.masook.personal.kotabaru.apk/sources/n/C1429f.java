package n;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* renamed from: n.f  reason: case insensitive filesystem */
public final class C1429f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: c  reason: collision with root package name */
    public static final Class[] f20689c = {MenuItem.class};

    /* renamed from: a  reason: collision with root package name */
    public Object f20690a;

    /* renamed from: b  reason: collision with root package name */
    public Method f20691b;

    public final boolean onMenuItemClick(MenuItem menuItem) {
        Method method = this.f20691b;
        try {
            Class<?> returnType = method.getReturnType();
            Class<?> cls = Boolean.TYPE;
            Object obj = this.f20690a;
            if (returnType == cls) {
                return ((Boolean) method.invoke(obj, new Object[]{menuItem})).booleanValue();
            }
            method.invoke(obj, new Object[]{menuItem});
            return true;
        } catch (Exception e9) {
            throw new RuntimeException(e9);
        }
    }
}
