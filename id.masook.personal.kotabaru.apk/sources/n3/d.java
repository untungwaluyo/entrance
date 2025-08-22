package n3;

import F3.g;
import K5.e;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.datastore.preferences.protobuf.i0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

public final class d extends C1441a {

    /* renamed from: a  reason: collision with root package name */
    public final Boolean f20808a;

    /* renamed from: b  reason: collision with root package name */
    public final WindowInsetsCompat f20809b;

    /* renamed from: c  reason: collision with root package name */
    public Window f20810c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f20811d;

    public d(View view, WindowInsetsCompat windowInsetsCompat) {
        ColorStateList colorStateList;
        Integer num;
        this.f20809b = windowInsetsCompat;
        g gVar = BottomSheetBehavior.A(view).f13848i;
        if (gVar != null) {
            colorStateList = gVar.f1209a.f1193c;
        } else {
            colorStateList = ViewCompat.k(view);
        }
        if (colorStateList != null) {
            this.f20808a = Boolean.valueOf(e.r(colorStateList.getDefaultColor()));
            return;
        }
        ColorStateList j = i0.j(view.getBackground());
        if (j != null) {
            num = Integer.valueOf(j.getDefaultColor());
        } else {
            num = null;
        }
        if (num != null) {
            this.f20808a = Boolean.valueOf(e.r(num.intValue()));
        } else {
            this.f20808a = null;
        }
    }

    public final void a(View view) {
        d(view);
    }

    public final void b(View view) {
        d(view);
    }

    public final void c(View view, int i6) {
        d(view);
    }

    public final void d(View view) {
        boolean z9;
        int top = view.getTop();
        WindowInsetsCompat windowInsetsCompat = this.f20809b;
        if (top < windowInsetsCompat.k()) {
            Window window = this.f20810c;
            if (window != null) {
                Boolean bool = this.f20808a;
                if (bool == null) {
                    z9 = this.f20811d;
                } else {
                    z9 = bool.booleanValue();
                }
                new WindowInsetsControllerCompat(window, window.getDecorView()).c(z9);
            }
            view.setPadding(view.getPaddingLeft(), windowInsetsCompat.k() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
        } else if (view.getTop() != 0) {
            Window window2 = this.f20810c;
            if (window2 != null) {
                new WindowInsetsControllerCompat(window2, window2.getDecorView()).c(this.f20811d);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void e(Window window) {
        if (this.f20810c != window) {
            this.f20810c = window;
            if (window != null) {
                this.f20811d = new WindowInsetsControllerCompat(window, window.getDecorView()).a();
            }
        }
    }
}
