package p;

import android.os.Build;
import java.lang.reflect.Method;

public abstract class l1 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f21858a;

    /* renamed from: b  reason: collision with root package name */
    public static Method f21859b;

    /* renamed from: c  reason: collision with root package name */
    public static final boolean f21860c;

    static {
        boolean z9;
        if (Build.VERSION.SDK_INT >= 27) {
            z9 = true;
        } else {
            z9 = false;
        }
        f21860c = z9;
    }
}
