package X0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import id.masook.personal.kotabaru.R;

public final class G extends AnimatorListenerAdapter implements k {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f6285a;

    /* renamed from: b  reason: collision with root package name */
    public final View f6286b;

    /* renamed from: c  reason: collision with root package name */
    public final View f6287c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6288d = true;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0251h f6289e;

    public G(C0251h hVar, ViewGroup viewGroup, View view, View view2) {
        this.f6289e = hVar;
        this.f6285a = viewGroup;
        this.f6286b = view;
        this.f6287c = view2;
    }

    public final void a(n nVar) {
        if (this.f6288d) {
            h();
        }
    }

    public final void b(n nVar) {
        nVar.z(this);
    }

    public final void c(n nVar) {
    }

    public final void f(n nVar) {
        throw null;
    }

    public final void g(n nVar) {
        nVar.z(this);
    }

    public final void h() {
        this.f6287c.setTag(R.id.save_overlay_view, (Object) null);
        this.f6285a.getOverlay().remove(this.f6286b);
        this.f6288d = false;
    }

    public final void onAnimationEnd(Animator animator) {
        h();
    }

    public final void onAnimationPause(Animator animator) {
        this.f6285a.getOverlay().remove(this.f6286b);
    }

    public final void onAnimationResume(Animator animator) {
        View view = this.f6286b;
        if (view.getParent() == null) {
            this.f6285a.getOverlay().add(view);
        } else {
            this.f6289e.cancel();
        }
    }

    public final void onAnimationStart(Animator animator, boolean z9) {
        if (z9) {
            View view = this.f6287c;
            View view2 = this.f6286b;
            view.setTag(R.id.save_overlay_view, view2);
            this.f6285a.getOverlay().add(view2);
            this.f6288d = true;
        }
    }

    public final void onAnimationEnd(Animator animator, boolean z9) {
        if (!z9) {
            h();
        }
    }

    public final void d() {
    }

    public final void e() {
    }
}
