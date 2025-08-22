package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Drawable;

public final class c implements Drawable.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7830a = 1;

    /* renamed from: b  reason: collision with root package name */
    public Object f7831b;

    public /* synthetic */ c() {
    }

    public final void invalidateDrawable(Drawable drawable) {
        switch (this.f7830a) {
            case 0:
                ((AnimatedVectorDrawableCompat) this.f7831b).invalidateSelf();
                return;
            default:
                return;
        }
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.f7830a) {
            case 0:
                ((AnimatedVectorDrawableCompat) this.f7831b).scheduleSelf(runnable, j);
                return;
            default:
                Drawable.Callback callback = (Drawable.Callback) this.f7831b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    return;
                }
                return;
        }
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.f7830a) {
            case 0:
                ((AnimatedVectorDrawableCompat) this.f7831b).unscheduleSelf(runnable);
                return;
            default:
                Drawable.Callback callback = (Drawable.Callback) this.f7831b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    return;
                }
                return;
        }
    }

    public c(AnimatedVectorDrawableCompat animatedVectorDrawableCompat) {
        this.f7831b = animatedVectorDrawableCompat;
    }

    private final void a(Drawable drawable) {
    }
}
