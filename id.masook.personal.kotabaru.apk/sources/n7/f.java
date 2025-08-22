package N7;

import android.os.Build;
import java.lang.reflect.Method;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public Method f4372a;

    /* renamed from: b  reason: collision with root package name */
    public Method f4373b;

    /* renamed from: c  reason: collision with root package name */
    public Method f4374c;

    public f(Method method, Method method2, Method method3) {
        this.f4372a = method;
        this.f4373b = method2;
        this.f4374c = method3;
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}
