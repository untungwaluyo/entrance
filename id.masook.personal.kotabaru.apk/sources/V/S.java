package V;

import M.c;
import android.view.WindowInsetsAnimation;

public final class S {

    /* renamed from: a  reason: collision with root package name */
    public final c f5798a;

    /* renamed from: b  reason: collision with root package name */
    public final c f5799b;

    public S(c cVar, c cVar2) {
        this.f5798a = cVar;
        this.f5799b = cVar2;
    }

    public final String toString() {
        return "Bounds{lower=" + this.f5798a + " upper=" + this.f5799b + "}";
    }

    public S(WindowInsetsAnimation.Bounds bounds) {
        this.f5798a = c.c(bounds.getLowerBound());
        this.f5799b = c.c(bounds.getUpperBound());
    }
}
