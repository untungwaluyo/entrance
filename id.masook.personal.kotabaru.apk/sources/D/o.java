package d;

import V7.a;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;
import kotlin.jvm.internal.l;

public final class o extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public static final o f15504h = new l(0);

    public final Object invoke() {
        Class<InputMethodManager> cls = InputMethodManager.class;
        try {
            Field declaredField = cls.getDeclaredField("mServedView");
            declaredField.setAccessible(true);
            Field declaredField2 = cls.getDeclaredField("mNextServedView");
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mH");
            declaredField3.setAccessible(true);
            return new q(declaredField3, declaredField, declaredField2);
        } catch (NoSuchFieldException unused) {
            return p.f15505a;
        }
    }
}
