package S2;

import android.os.Build;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final int f5275a;

    static {
        int i6;
        if (Build.VERSION.SDK_INT >= 31) {
            i6 = 33554432;
        } else {
            i6 = 0;
        }
        f5275a = i6;
    }
}
