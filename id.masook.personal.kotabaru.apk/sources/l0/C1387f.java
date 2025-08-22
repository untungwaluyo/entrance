package l0;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import c0.d;
import c1.K;
import io.sentry.android.replay.capture.c;

/* renamed from: l0.f  reason: case insensitive filesystem */
public final class C1387f extends K {

    /* renamed from: c  reason: collision with root package name */
    public final int f20346c;

    /* renamed from: d  reason: collision with root package name */
    public d f20347d;

    /* renamed from: e  reason: collision with root package name */
    public final c f20348e = new c(this, 4);

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f20349f;

    public C1387f(DrawerLayout drawerLayout, int i6) {
        this.f20349f = drawerLayout;
        this.f20346c = i6;
    }

    public final void A(View view, float f9, float f10) {
        int i6;
        DrawerLayout drawerLayout = this.f20349f;
        int[] iArr = DrawerLayout.f7508D;
        float f11 = ((C1385d) view.getLayoutParams()).f20338b;
        int width = view.getWidth();
        if (drawerLayout.b(view, 3)) {
            int i9 = (f9 > 0.0f ? 1 : (f9 == 0.0f ? 0 : -1));
            if (i9 > 0 || (i9 == 0 && f11 > 0.5f)) {
                i6 = 0;
            } else {
                i6 = -width;
            }
        } else {
            int width2 = drawerLayout.getWidth();
            if (f9 < 0.0f || (f9 == 0.0f && f11 > 0.5f)) {
                width2 -= width;
            }
            i6 = width2;
        }
        this.f20347d.p(i6, view.getTop());
        drawerLayout.invalidate();
    }

    public final boolean B(View view, int i6) {
        DrawerLayout drawerLayout = this.f20349f;
        if (!DrawerLayout.o(view) || !drawerLayout.b(view, this.f20346c) || drawerLayout.i(view) != 0) {
            return false;
        }
        return true;
    }

    public final int f(View view, int i6) {
        DrawerLayout drawerLayout = this.f20349f;
        if (drawerLayout.b(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i6, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i6, width));
    }

    public final int g(View view, int i6) {
        return view.getTop();
    }

    public final int n(View view) {
        if (DrawerLayout.o(view)) {
            return view.getWidth();
        }
        return 0;
    }

    public final void t(int i6, int i9) {
        View view;
        int i10 = i6 & 1;
        DrawerLayout drawerLayout = this.f20349f;
        if (i10 == 1) {
            view = drawerLayout.e(3);
        } else {
            view = drawerLayout.e(5);
        }
        if (view != null && drawerLayout.i(view) == 0) {
            this.f20347d.b(view, i9);
        }
    }

    public final void u() {
        this.f20349f.postDelayed(this.f20348e, 160);
    }

    public final void x(View view, int i6) {
        ((C1385d) view.getLayoutParams()).f20339c = false;
        int i9 = 3;
        if (this.f20346c == 3) {
            i9 = 5;
        }
        DrawerLayout drawerLayout = this.f20349f;
        View e9 = drawerLayout.e(i9);
        if (e9 != null) {
            drawerLayout.c(e9, true);
        }
    }

    public final void y(int i6) {
        this.f20349f.w(this.f20347d.f8946t, i6);
    }

    public final void z(View view, int i6, int i9) {
        float width;
        int i10;
        int width2 = view.getWidth();
        DrawerLayout drawerLayout = this.f20349f;
        if (drawerLayout.b(view, 3)) {
            width = (float) (i6 + width2);
        } else {
            width = (float) (drawerLayout.getWidth() - i6);
        }
        float f9 = width / ((float) width2);
        drawerLayout.t(view, f9);
        if (f9 == 0.0f) {
            i10 = 4;
        } else {
            i10 = 0;
        }
        view.setVisibility(i10);
        drawerLayout.invalidate();
    }
}
