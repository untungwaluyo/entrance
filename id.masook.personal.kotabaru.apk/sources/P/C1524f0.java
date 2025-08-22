package p;

import N.e;
import N.f;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* renamed from: p.f0  reason: case insensitive filesystem */
public abstract class C1524f0 {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f21788a = {16842912};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f21789b = new int[0];

    /* renamed from: c  reason: collision with root package name */
    public static final Rect f21790c = new Rect();

    public static void a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i6 = Build.VERSION.SDK_INT;
        int[] iArr = f21788a;
        int[] iArr2 = f21789b;
        if (i6 == 21 && "android.graphics.drawable.VectorDrawable".equals(name)) {
            int[] state = drawable.getState();
            if (state == null || state.length == 0) {
                drawable.setState(iArr);
            } else {
                drawable.setState(iArr2);
            }
            drawable.setState(state);
        } else if (i6 >= 29 && i6 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            int[] state2 = drawable.getState();
            if (state2 == null || state2.length == 0) {
                drawable.setState(iArr);
            } else {
                drawable.setState(iArr2);
            }
            drawable.setState(state2);
        }
    }

    public static Rect b(Drawable drawable) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            Insets a3 = C1522e0.a(drawable);
            return new Rect(a3.left, a3.top, a3.right, a3.bottom);
        }
        if (drawable instanceof e) {
            drawable = ((f) ((e) drawable)).f4158f;
        }
        if (i6 >= 29) {
            boolean z9 = C1520d0.f21766a;
        } else if (C1520d0.f21766a) {
            try {
                Object invoke = C1520d0.f21767b.invoke(drawable, new Object[0]);
                if (invoke != null) {
                    return new Rect(C1520d0.f21768c.getInt(invoke), C1520d0.f21769d.getInt(invoke), C1520d0.f21770e.getInt(invoke), C1520d0.f21771f.getInt(invoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f21790c;
    }

    public static PorterDuff.Mode c(int i6, PorterDuff.Mode mode) {
        if (i6 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i6 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i6 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i6) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
