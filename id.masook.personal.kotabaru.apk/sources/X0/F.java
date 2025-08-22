package X0;

import O2.a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

public final class F extends AnimatorListenerAdapter implements k {

    /* renamed from: a  reason: collision with root package name */
    public final View f6279a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6280b;

    /* renamed from: c  reason: collision with root package name */
    public final ViewGroup f6281c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f6282d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6283e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6284f = false;

    public F(View view, int i6) {
        this.f6279a = view;
        this.f6280b = i6;
        this.f6281c = (ViewGroup) view.getParent();
        this.f6282d = true;
        h(true);
    }

    public final void b(n nVar) {
        nVar.z(this);
    }

    public final void c(n nVar) {
    }

    public final void d() {
        h(false);
        if (!this.f6284f) {
            x.b(this.f6279a, this.f6280b);
        }
    }

    public final void e() {
        h(true);
        if (!this.f6284f) {
            x.b(this.f6279a, 0);
        }
    }

    public final void f(n nVar) {
        throw null;
    }

    public final void g(n nVar) {
        nVar.z(this);
    }

    public final void h(boolean z9) {
        ViewGroup viewGroup;
        if (this.f6282d && this.f6283e != z9 && (viewGroup = this.f6281c) != null) {
            this.f6283e = z9;
            a.l(viewGroup, z9);
        }
    }

    public final void onAnimationCancel(Animator animator) {
        this.f6284f = true;
    }

    public final void onAnimationEnd(Animator animator) {
        if (!this.f6284f) {
            x.b(this.f6279a, this.f6280b);
            ViewGroup viewGroup = this.f6281c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        h(false);
    }

    public final void onAnimationStart(Animator animator) {
    }

    public final void onAnimationStart(Animator animator, boolean z9) {
        if (z9) {
            x.b(this.f6279a, 0);
            ViewGroup viewGroup = this.f6281c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    public final void onAnimationEnd(Animator animator, boolean z9) {
        if (!z9) {
            if (!this.f6284f) {
                x.b(this.f6279a, this.f6280b);
                ViewGroup viewGroup = this.f6281c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            h(false);
        }
    }

    public final void a(n nVar) {
    }

    public final void onAnimationRepeat(Animator animator) {
    }
}
