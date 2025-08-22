package i;

import I4.w;
import V2.n;
import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import n.C1424a;
import n.h;
import o.i;
import o.k;
import p.C1533k;

/* renamed from: i.I  reason: case insensitive filesystem */
public final class C1072I extends C1424a implements i {

    /* renamed from: c  reason: collision with root package name */
    public final Context f17245c;

    /* renamed from: d  reason: collision with root package name */
    public final k f17246d;

    /* renamed from: e  reason: collision with root package name */
    public n f17247e;

    /* renamed from: f  reason: collision with root package name */
    public WeakReference f17248f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1073J f17249g;

    public C1072I(C1073J j, Context context, n nVar) {
        this.f17249g = j;
        this.f17245c = context;
        this.f17247e = nVar;
        k kVar = new k(context);
        kVar.f21068l = 1;
        this.f17246d = kVar;
        kVar.f21062e = this;
    }

    public final void a() {
        C1073J j = this.f17249g;
        if (j.j == this) {
            if (j.f17266q) {
                j.f17260k = this;
                j.f17261l = this.f17247e;
            } else {
                this.f17247e.r(this);
            }
            this.f17247e = null;
            j.J(false);
            ActionBarContextView actionBarContextView = j.f17257g;
            if (actionBarContextView.f6891k == null) {
                actionBarContextView.e();
            }
            j.f17254d.setHideOnContentScrollEnabled(j.f17271v);
            j.j = null;
        }
    }

    public final View b() {
        WeakReference weakReference = this.f17248f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public final k c() {
        return this.f17246d;
    }

    public final MenuInflater d() {
        return new h(this.f17245c);
    }

    public final CharSequence e() {
        return this.f17249g.f17257g.getSubtitle();
    }

    public final CharSequence f() {
        return this.f17249g.f17257g.getTitle();
    }

    public final void g() {
        if (this.f17249g.j == this) {
            k kVar = this.f17246d;
            kVar.y();
            try {
                this.f17247e.u(this, kVar);
            } finally {
                kVar.x();
            }
        }
    }

    public final boolean h() {
        return this.f17249g.f17257g.f6899s;
    }

    public final void i(View view) {
        this.f17249g.f17257g.setCustomView(view);
        this.f17248f = new WeakReference(view);
    }

    public final void j(int i6) {
        k(this.f17249g.f17252b.getResources().getString(i6));
    }

    public final void k(CharSequence charSequence) {
        this.f17249g.f17257g.setSubtitle(charSequence);
    }

    public final void l(int i6) {
        m(this.f17249g.f17252b.getResources().getString(i6));
    }

    public final void m(CharSequence charSequence) {
        this.f17249g.f17257g.setTitle(charSequence);
    }

    public final boolean n(k kVar, MenuItem menuItem) {
        n nVar = this.f17247e;
        if (nVar != null) {
            return ((w) nVar.f5930b).p(this, menuItem);
        }
        return false;
    }

    public final void o(boolean z9) {
        this.f20674b = z9;
        this.f17249g.f17257g.setTitleOptional(z9);
    }

    public final void v(k kVar) {
        if (this.f17247e != null) {
            g();
            C1533k kVar2 = this.f17249g.f17257g.f6885d;
            if (kVar2 != null) {
                kVar2.n();
            }
        }
    }
}
