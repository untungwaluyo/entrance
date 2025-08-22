package X0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Paint;
import android.view.View;
import id.masook.personal.kotabaru.R;
import z4.d;

/* renamed from: X0.g  reason: case insensitive filesystem */
public final class C0250g extends AnimatorListenerAdapter implements k {

    /* renamed from: a  reason: collision with root package name */
    public final View f6317a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6318b = false;

    public C0250g(View view) {
        this.f6317a = view;
    }

    public final void b(n nVar) {
    }

    public final void d() {
        float f9;
        View view = this.f6317a;
        if (view.getVisibility() == 0) {
            f9 = x.f6369a.i(view);
        } else {
            f9 = 0.0f;
        }
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(f9));
    }

    public final void e() {
        this.f6317a.setTag(R.id.transition_pause_alpha, (Object) null);
    }

    public final void f(n nVar) {
        throw null;
    }

    public final void g(n nVar) {
        throw null;
    }

    public final void onAnimationCancel(Animator animator) {
        x.f6369a.l(this.f6317a, 1.0f);
    }

    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    public final void onAnimationStart(Animator animator) {
        View view = this.f6317a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f6318b = true;
            view.setLayerType(2, (Paint) null);
        }
    }

    public final void onAnimationEnd(Animator animator, boolean z9) {
        boolean z10 = this.f6318b;
        View view = this.f6317a;
        if (z10) {
            view.setLayerType(0, (Paint) null);
        }
        if (!z9) {
            d dVar = x.f6369a;
            dVar.l(view, 1.0f);
            dVar.getClass();
        }
    }

    public final void a(n nVar) {
    }

    public final void c(n nVar) {
    }
}
