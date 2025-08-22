package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

public final class b extends Animatable2.AnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Animatable2Compat$AnimationCallback f7829a;

    public b(Animatable2Compat$AnimationCallback animatable2Compat$AnimationCallback) {
        this.f7829a = animatable2Compat$AnimationCallback;
    }

    public final void onAnimationEnd(Drawable drawable) {
        this.f7829a.onAnimationEnd(drawable);
    }

    public final void onAnimationStart(Drawable drawable) {
        this.f7829a.onAnimationStart(drawable);
    }
}
