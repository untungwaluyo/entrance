package i;

import A3.k;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import g6.V;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.personal.kotabaru.R;
import k.C1318g;
import l0.C1384c;

/* renamed from: i.a  reason: case insensitive filesystem */
public final class C1074a implements C1384c {

    /* renamed from: a  reason: collision with root package name */
    public final V f17274a;

    /* renamed from: b  reason: collision with root package name */
    public final DrawerLayout f17275b;

    /* renamed from: c  reason: collision with root package name */
    public final C1318g f17276c;

    /* renamed from: d  reason: collision with root package name */
    public final Drawable f17277d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f17278e = true;

    /* renamed from: f  reason: collision with root package name */
    public final int f17279f;

    /* renamed from: g  reason: collision with root package name */
    public final int f17280g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f17281h = false;

    public C1074a(MainActivity mainActivity, DrawerLayout drawerLayout, Toolbar toolbar) {
        V v9 = new V(toolbar);
        this.f17274a = v9;
        toolbar.setNavigationOnClickListener(new k(this, 2));
        this.f17275b = drawerLayout;
        this.f17279f = R.string.navigation_drawer_open;
        this.f17280g = R.string.navigation_drawer_close;
        this.f17276c = new C1318g(((Toolbar) v9.f16482b).getContext());
        this.f17277d = (Drawable) v9.f16483c;
    }

    public final void a(float f9) {
        d(Math.min(1.0f, Math.max(0.0f, f9)));
    }

    public final void b(View view) {
        d(1.0f);
        if (this.f17278e) {
            this.f17274a.a0(this.f17280g);
        }
    }

    public final void c(View view) {
        d(0.0f);
        if (this.f17278e) {
            this.f17274a.a0(this.f17279f);
        }
    }

    public final void d(float f9) {
        C1318g gVar = this.f17276c;
        if (f9 == 1.0f) {
            if (!gVar.f19862i) {
                gVar.f19862i = true;
                gVar.invalidateSelf();
            }
        } else if (f9 == 0.0f && gVar.f19862i) {
            gVar.f19862i = false;
            gVar.invalidateSelf();
        }
        if (gVar.j != f9) {
            gVar.j = f9;
            gVar.invalidateSelf();
        }
    }
}
