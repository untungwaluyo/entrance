package V;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: V.p  reason: case insensitive filesystem */
public final class C0206p implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f5874a;

    /* renamed from: b  reason: collision with root package name */
    public ViewTreeObserver f5875b;

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f5876c;

    public C0206p(View view, Runnable runnable) {
        this.f5874a = view;
        this.f5875b = view.getViewTreeObserver();
        this.f5876c = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view != null) {
            C0206p pVar = new C0206p(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(pVar);
            view.addOnAttachStateChangeListener(pVar);
            return;
        }
        throw new NullPointerException("view == null");
    }

    public final boolean onPreDraw() {
        boolean isAlive = this.f5875b.isAlive();
        View view = this.f5874a;
        if (isAlive) {
            this.f5875b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f5876c.run();
        return true;
    }

    public final void onViewAttachedToWindow(View view) {
        this.f5875b = view.getViewTreeObserver();
    }

    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f5875b.isAlive();
        View view2 = this.f5874a;
        if (isAlive) {
            this.f5875b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
