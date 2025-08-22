package i;

import M4.d0;
import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import d.u;
import java.util.Objects;

/* renamed from: i.q  reason: case insensitive filesystem */
public abstract class C1090q {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, C1097x xVar) {
        Objects.requireNonNull(xVar);
        u uVar = new u(xVar, 1);
        d0.k(obj).registerOnBackInvokedCallback(1000000, uVar);
        return uVar;
    }

    public static void c(Object obj, Object obj2) {
        d0.k(obj).unregisterOnBackInvokedCallback(d0.g(obj2));
    }
}
