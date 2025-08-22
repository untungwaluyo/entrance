package L1;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import y1.C1868e;

public final class f {

    /* renamed from: e  reason: collision with root package name */
    public static final int f3695e;

    /* renamed from: a  reason: collision with root package name */
    public final Context f3696a;

    /* renamed from: b  reason: collision with root package name */
    public final ActivityManager f3697b;

    /* renamed from: c  reason: collision with root package name */
    public final C1868e f3698c;

    /* renamed from: d  reason: collision with root package name */
    public final float f3699d = ((float) f3695e);

    static {
        int i6;
        if (Build.VERSION.SDK_INT < 26) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        f3695e = i6;
    }

    public f(Context context) {
        this.f3696a = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f3697b = activityManager;
        this.f3698c = new C1868e(context.getResources().getDisplayMetrics(), 10);
        if (Build.VERSION.SDK_INT >= 26 && activityManager.isLowRamDevice()) {
            this.f3699d = 0.0f;
        }
    }
}
