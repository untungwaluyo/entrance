package R8;

import H0.C0007e;
import android.os.Build;

public abstract class I {

    /* renamed from: a  reason: collision with root package name */
    public static final C0007e f5113a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0165a f5114b;

    /* renamed from: c  reason: collision with root package name */
    public static final C0165a f5115c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f5113a = null;
            f5114b = new C0165a(7);
            f5115c = new C0165a(6);
        } else if (!property.equals("Dalvik")) {
            f5113a = null;
            f5114b = new J(1);
            f5115c = new C0165a(6);
        } else {
            f5113a = new C0007e(1);
            if (Build.VERSION.SDK_INT >= 24) {
                f5114b = new J(0);
                f5115c = new C0165a(6);
                return;
            }
            f5114b = new C0165a(7);
            f5115c = new C0165a(6);
        }
    }
}
