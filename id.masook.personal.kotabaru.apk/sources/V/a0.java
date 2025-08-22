package V;

import android.view.View;
import java.lang.reflect.Field;

public abstract class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Field f5822a;

    /* renamed from: b  reason: collision with root package name */
    public static final Field f5823b;

    /* renamed from: c  reason: collision with root package name */
    public static final Field f5824c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f5825d = true;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f5822a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f5823b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f5824c = declaredField3;
            declaredField3.setAccessible(true);
        } catch (ReflectiveOperationException e9) {
            e9.getMessage();
        }
    }
}
