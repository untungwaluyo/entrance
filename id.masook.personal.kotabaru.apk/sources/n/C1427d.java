package n;

import I4.w;
import V2.n;
import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import o.i;
import o.k;
import p.C1533k;

/* renamed from: n.d  reason: case insensitive filesystem */
public final class C1427d extends C1424a implements i {

    /* renamed from: c  reason: collision with root package name */
    public Context f20681c;

    /* renamed from: d  reason: collision with root package name */
    public ActionBarContextView f20682d;

    /* renamed from: e  reason: collision with root package name */
    public n f20683e;

    /* renamed from: f  reason: collision with root package name */
    public WeakReference f20684f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f20685g;

    /* renamed from: h  reason: collision with root package name */
    public k f20686h;

    public final void a() {
        if (!this.f20685g) {
            this.f20685g = true;
            this.f20683e.r(this);
        }
    }

    public final View b() {
        WeakReference weakReference = this.f20684f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public final k c() {
        return this.f20686h;
    }

    public final MenuInflater d() {
        return new h(this.f20682d.getContext());
    }

    public final CharSequence e() {
        return this.f20682d.getSubtitle();
    }

    public final CharSequence f() {
        return this.f20682d.getTitle();
    }

    public final void g() {
        this.f20683e.u(this, this.f20686h);
    }

    public final boolean h() {
        return this.f20682d.f6899s;
    }

    public final void i(View view) {
        WeakReference weakReference;
        this.f20682d.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference(view);
        } else {
            weakReference = null;
        }
        this.f20684f = weakReference;
    }

    public final void j(int i6) {
        k(this.f20681c.getString(i6));
    }

    public final void k(CharSequence charSequence) {
        this.f20682d.setSubtitle(charSequence);
    }

    public final void l(int i6) {
        m(this.f20681c.getString(i6));
    }

    public final void m(CharSequence charSequence) {
        this.f20682d.setTitle(charSequence);
    }

    public final boolean n(k kVar, MenuItem menuItem) {
        return ((w) this.f20683e.f5930b).p(this, menuItem);
    }

    public final void o(boolean z9) {
        this.f20674b = z9;
        this.f20682d.setTitleOptional(z9);
    }

    public final void v(k kVar) {
        g();
        C1533k kVar2 = this.f20682d.f6885d;
        if (kVar2 != null) {
            kVar2.n();
        }
    }
}
