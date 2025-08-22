package p;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* renamed from: p.h0  reason: case insensitive filesystem */
public abstract class C1528h0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f21807a;

    /* renamed from: b  reason: collision with root package name */
    public static final Method f21808b;

    /* renamed from: c  reason: collision with root package name */
    public static final Method f21809c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f21810d = true;

    static {
        Class<AdapterView> cls = AdapterView.class;
        Class<AbsListView> cls2 = AbsListView.class;
        try {
            Class cls3 = Integer.TYPE;
            Class cls4 = Float.TYPE;
            Method declaredMethod = cls2.getDeclaredMethod("positionSelector", new Class[]{cls3, View.class, Boolean.TYPE, cls4, cls4});
            f21807a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = cls.getDeclaredMethod("setSelectedPositionInt", new Class[]{cls3});
            f21808b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = cls.getDeclaredMethod("setNextSelectedPositionInt", new Class[]{cls3});
            f21809c = declaredMethod3;
            declaredMethod3.setAccessible(true);
        } catch (NoSuchMethodException e9) {
            e9.printStackTrace();
        }
    }
}
