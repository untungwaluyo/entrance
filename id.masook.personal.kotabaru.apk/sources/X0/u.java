package X0;

import android.os.Build;

public abstract class u {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f6365a;

    static {
        boolean z9;
        if (Build.VERSION.SDK_INT >= 28) {
            z9 = true;
        } else {
            z9 = false;
        }
        f6365a = z9;
    }
}
