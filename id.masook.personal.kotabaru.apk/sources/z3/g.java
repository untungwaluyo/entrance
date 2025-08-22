package z3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class g extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f24666a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f24667b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ h f24668c;

    public g(h hVar, boolean z9, int i6) {
        this.f24668c = hVar;
        this.f24666a = z9;
        this.f24667b = i6;
    }

    public final void onAnimationEnd(Animator animator) {
        h hVar = this.f24668c;
        hVar.f24656b.setTranslationX(0.0f);
        hVar.c(0.0f, this.f24667b, this.f24666a);
    }
}
