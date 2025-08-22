package androidx.core.view;

import A3.a;
import G3.f;
import V.P;
import V.Q;
import android.animation.Animator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

public final class ViewPropertyAnimatorCompat {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f7252a;

    public ViewPropertyAnimatorCompat(View view) {
        this.f7252a = new WeakReference(view);
    }

    public ViewPropertyAnimatorCompat a(float f9) {
        View view = (View) this.f7252a.get();
        if (view != null) {
            view.animate().alpha(f9);
        }
        return this;
    }

    public void b() {
        View view = (View) this.f7252a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long c() {
        View view = (View) this.f7252a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0;
    }

    public ViewPropertyAnimatorCompat d(long j) {
        View view = (View) this.f7252a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public ViewPropertyAnimatorCompat e(Interpolator interpolator) {
        View view = (View) this.f7252a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public ViewPropertyAnimatorCompat f(P p5) {
        View view = (View) this.f7252a.get();
        if (view != null) {
            if (p5 != null) {
                view.animate().setListener(new f(p5, view));
            } else {
                view.animate().setListener((Animator.AnimatorListener) null);
            }
        }
        return this;
    }

    public ViewPropertyAnimatorCompat g(long j) {
        View view = (View) this.f7252a.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    public ViewPropertyAnimatorCompat h(Q q5) {
        a aVar;
        View view = (View) this.f7252a.get();
        if (view != null) {
            if (q5 != null) {
                aVar = new a(q5, view);
            } else {
                aVar = null;
            }
            view.animate().setUpdateListener(aVar);
        }
        return this;
    }

    public void i() {
        View view = (View) this.f7252a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public ViewPropertyAnimatorCompat j(float f9) {
        View view = (View) this.f7252a.get();
        if (view != null) {
            view.animate().translationY(f9);
        }
        return this;
    }
}
