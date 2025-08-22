package I4;

import A3.d;
import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: I4.e  reason: case insensitive filesystem */
public abstract class C0091e {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicInteger f2637a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    public static boolean a(Resources resources, int i6) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (d.t(resources.getDrawable(i6, (Resources.Theme) null))) {
                return false;
            }
            return true;
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }
}
