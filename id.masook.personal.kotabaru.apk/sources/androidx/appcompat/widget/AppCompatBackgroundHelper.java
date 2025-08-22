package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import g6.V;
import h.C1014a;
import p.C1524f0;
import p.U0;
import p.r;

public final class AppCompatBackgroundHelper {

    /* renamed from: a  reason: collision with root package name */
    public final View f6942a;

    /* renamed from: b  reason: collision with root package name */
    public final r f6943b;

    /* renamed from: c  reason: collision with root package name */
    public int f6944c = -1;

    /* renamed from: d  reason: collision with root package name */
    public U0 f6945d;

    /* renamed from: e  reason: collision with root package name */
    public U0 f6946e;

    /* renamed from: f  reason: collision with root package name */
    public U0 f6947f;

    public AppCompatBackgroundHelper(View view) {
        this.f6942a = view;
        this.f6943b = r.a();
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [java.lang.Object, p.U0] */
    public final void a() {
        View view = this.f6942a;
        Drawable background = view.getBackground();
        if (background != null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 <= 21 ? i6 == 21 : this.f6945d != null) {
                if (this.f6947f == null) {
                    this.f6947f = new Object();
                }
                U0 u02 = this.f6947f;
                u02.f21732c = null;
                u02.f21731b = false;
                u02.f21733d = null;
                u02.f21730a = false;
                ColorStateList k2 = ViewCompat.k(view);
                if (k2 != null) {
                    u02.f21731b = true;
                    u02.f21732c = k2;
                }
                PorterDuff.Mode l5 = ViewCompat.l(view);
                if (l5 != null) {
                    u02.f21730a = true;
                    u02.f21733d = l5;
                }
                if (u02.f21731b || u02.f21730a) {
                    r.e(background, u02, view.getDrawableState());
                    return;
                }
            }
            U0 u03 = this.f6946e;
            if (u03 != null) {
                r.e(background, u03, view.getDrawableState());
                return;
            }
            U0 u04 = this.f6945d;
            if (u04 != null) {
                r.e(background, u04, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        U0 u02 = this.f6946e;
        if (u02 != null) {
            return (ColorStateList) u02.f21732c;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        U0 u02 = this.f6946e;
        if (u02 != null) {
            return (PorterDuff.Mode) u02.f21733d;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i6) {
        ColorStateList i9;
        View view = this.f6942a;
        Context context = view.getContext();
        int[] iArr = C1014a.f16803B;
        V X2 = V.X(context, attributeSet, iArr, i6);
        TypedArray typedArray = (TypedArray) X2.f16483c;
        View view2 = this.f6942a;
        ViewCompat.a0(view2, view2.getContext(), iArr, attributeSet, (TypedArray) X2.f16483c, i6, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.f6944c = typedArray.getResourceId(0, -1);
                r rVar = this.f6943b;
                Context context2 = view.getContext();
                int i10 = this.f6944c;
                synchronized (rVar) {
                    i9 = rVar.f21894a.i(context2, i10);
                }
                if (i9 != null) {
                    g(i9);
                }
            }
            if (typedArray.hasValue(1)) {
                ViewCompat.g0(view, X2.P(1));
            }
            if (typedArray.hasValue(2)) {
                ViewCompat.h0(view, C1524f0.c(typedArray.getInt(2, -1), (PorterDuff.Mode) null));
            }
            X2.Z();
        } catch (Throwable th) {
            X2.Z();
            throw th;
        }
    }

    public final void e() {
        this.f6944c = -1;
        g((ColorStateList) null);
        a();
    }

    public final void f(int i6) {
        ColorStateList colorStateList;
        this.f6944c = i6;
        r rVar = this.f6943b;
        if (rVar != null) {
            Context context = this.f6942a.getContext();
            synchronized (rVar) {
                colorStateList = rVar.f21894a.i(context, i6);
            }
        } else {
            colorStateList = null;
        }
        g(colorStateList);
        a();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, p.U0] */
    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f6945d == null) {
                this.f6945d = new Object();
            }
            U0 u02 = this.f6945d;
            u02.f21732c = colorStateList;
            u02.f21731b = true;
        } else {
            this.f6945d = null;
        }
        a();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, p.U0] */
    public final void h(ColorStateList colorStateList) {
        if (this.f6946e == null) {
            this.f6946e = new Object();
        }
        U0 u02 = this.f6946e;
        u02.f21732c = colorStateList;
        u02.f21731b = true;
        a();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, p.U0] */
    public final void i(PorterDuff.Mode mode) {
        if (this.f6946e == null) {
            this.f6946e = new Object();
        }
        U0 u02 = this.f6946e;
        u02.f21733d = mode;
        u02.f21730a = true;
        a();
    }
}
