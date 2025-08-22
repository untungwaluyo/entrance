package p;

import I2.C0075g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;

public final class r {

    /* renamed from: b  reason: collision with root package name */
    public static final PorterDuff.Mode f21892b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c  reason: collision with root package name */
    public static r f21893c;

    /* renamed from: a  reason: collision with root package name */
    public D0 f21894a;

    public static synchronized r a() {
        r rVar;
        synchronized (r.class) {
            try {
                if (f21893c == null) {
                    d();
                }
                rVar = f21893c;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return rVar;
    }

    public static synchronized PorterDuffColorFilter c(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter h5;
        synchronized (r.class) {
            h5 = D0.h(i6, mode);
        }
        return h5;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [p.r, java.lang.Object] */
    public static synchronized void d() {
        synchronized (r.class) {
            if (f21893c == null) {
                ? obj = new Object();
                f21893c = obj;
                obj.f21894a = D0.d();
                f21893c.f21894a.m(new C0075g());
            }
        }
    }

    public static void e(Drawable drawable, U0 u02, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        PorterDuff.Mode mode2 = D0.f21657h;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z9 = u02.f21731b;
            if (z9 || u02.f21730a) {
                PorterDuffColorFilter porterDuffColorFilter = null;
                if (z9) {
                    colorStateList = (ColorStateList) u02.f21732c;
                } else {
                    colorStateList = null;
                }
                if (u02.f21730a) {
                    mode = (PorterDuff.Mode) u02.f21733d;
                } else {
                    mode = D0.f21657h;
                }
                if (!(colorStateList == null || mode == null)) {
                    porterDuffColorFilter = D0.h(colorStateList.getColorForState(iArr, 0), mode);
                }
                drawable.setColorFilter(porterDuffColorFilter);
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
            }
        }
    }

    public final synchronized Drawable b(Context context, int i6) {
        return this.f21894a.f(context, i6);
    }
}
