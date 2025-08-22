package R8;

import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public final class J extends C0165a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f5116h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J(int i6) {
        super(7);
        this.f5116h = i6;
    }

    public String c(Method method, int i6) {
        switch (this.f5116h) {
            case 1:
                Parameter parameter = method.getParameters()[i6];
                if (!parameter.isNamePresent()) {
                    return super.c(method, i6);
                }
                return "parameter '" + parameter.getName() + '\'';
            default:
                return super.c(method, i6);
        }
    }

    public final Object d(Method method, Object obj, Object[] objArr) {
        switch (this.f5116h) {
            case 0:
                if (Build.VERSION.SDK_INT >= 26) {
                    return X.k(method, obj, objArr);
                }
                throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
            default:
                return X.k(method, obj, objArr);
        }
    }

    public final boolean e(Method method) {
        switch (this.f5116h) {
            case 0:
                return method.isDefault();
            default:
                return method.isDefault();
        }
    }
}
