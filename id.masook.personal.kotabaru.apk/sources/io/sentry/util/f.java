package io.sentry.util;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f19463a;

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f19464b;

    static {
        boolean z9;
        try {
            f19463a = "The Android Project".equals(System.getProperty("java.vendor"));
        } catch (Throwable unused) {
            f19463a = false;
        }
        try {
            String property = System.getProperty("java.specification.version");
            if (property != null) {
                if (Double.valueOf(property).doubleValue() >= 9.0d) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                f19464b = z9;
                return;
            }
            f19464b = false;
        } catch (Throwable unused2) {
            f19464b = false;
        }
    }
}
