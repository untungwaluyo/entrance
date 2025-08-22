package B1;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.os.Build;
import android.view.Choreographer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p1.h;

public final class e extends ValueAnimator implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArraySet f344a = new CopyOnWriteArraySet();

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArraySet f345b = new CopyOnWriteArraySet();

    /* renamed from: c  reason: collision with root package name */
    public final CopyOnWriteArraySet f346c = new CopyOnWriteArraySet();

    /* renamed from: d  reason: collision with root package name */
    public float f347d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    public boolean f348e = false;

    /* renamed from: f  reason: collision with root package name */
    public long f349f = 0;

    /* renamed from: g  reason: collision with root package name */
    public float f350g = 0.0f;

    /* renamed from: h  reason: collision with root package name */
    public float f351h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    public int f352i = 0;
    public float j = -2.14748365E9f;

    /* renamed from: k  reason: collision with root package name */
    public float f353k = 2.14748365E9f;

    /* renamed from: l  reason: collision with root package name */
    public h f354l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f355m = false;

    /* renamed from: n  reason: collision with root package name */
    public boolean f356n = false;

    public final float a() {
        h hVar = this.f354l;
        if (hVar == null) {
            return 0.0f;
        }
        float f9 = this.f351h;
        float f10 = hVar.f22007l;
        return (f9 - f10) / (hVar.f22008m - f10);
    }

    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.f345b.add(animatorListener);
    }

    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f346c.add(animatorPauseListener);
    }

    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f344a.add(animatorUpdateListener);
    }

    public final float b() {
        h hVar = this.f354l;
        if (hVar == null) {
            return 0.0f;
        }
        float f9 = this.f353k;
        if (f9 == 2.14748365E9f) {
            return hVar.f22008m;
        }
        return f9;
    }

    public final float c() {
        h hVar = this.f354l;
        if (hVar == null) {
            return 0.0f;
        }
        float f9 = this.j;
        if (f9 == -2.14748365E9f) {
            return hVar.f22007l;
        }
        return f9;
    }

    public final void cancel() {
        Iterator it = this.f345b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        e(d());
        g(true);
    }

    public final boolean d() {
        if (this.f347d < 0.0f) {
            return true;
        }
        return false;
    }

    public final void doFrame(long j5) {
        boolean z9;
        float f9;
        float f10;
        if (this.f355m) {
            g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        h hVar = this.f354l;
        if (hVar != null && this.f355m) {
            long j9 = this.f349f;
            long j10 = 0;
            if (j9 != 0) {
                j10 = j5 - j9;
            }
            float abs = ((float) j10) / ((1.0E9f / hVar.f22009n) / Math.abs(this.f347d));
            float f11 = this.f350g;
            if (d()) {
                abs = -abs;
            }
            float f12 = f11 + abs;
            float c9 = c();
            float b9 = b();
            PointF pointF = g.f358a;
            if (f12 < c9 || f12 > b9) {
                z9 = false;
            } else {
                z9 = true;
            }
            float f13 = this.f350g;
            float b10 = g.b(f12, c(), b());
            this.f350g = b10;
            if (this.f356n) {
                b10 = (float) Math.floor((double) b10);
            }
            this.f351h = b10;
            this.f349f = j5;
            if (!z9) {
                if (getRepeatCount() == -1 || this.f352i < getRepeatCount()) {
                    if (getRepeatMode() == 2) {
                        this.f348e = !this.f348e;
                        this.f347d = -this.f347d;
                    } else {
                        if (d()) {
                            f9 = b();
                        } else {
                            f9 = c();
                        }
                        this.f350g = f9;
                        this.f351h = f9;
                    }
                    this.f349f = j5;
                    if (!this.f356n || this.f350g != f13) {
                        f();
                    }
                    Iterator it = this.f345b.iterator();
                    while (it.hasNext()) {
                        ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                    }
                    this.f352i++;
                } else {
                    if (this.f347d < 0.0f) {
                        f10 = c();
                    } else {
                        f10 = b();
                    }
                    this.f350g = f10;
                    this.f351h = f10;
                    g(true);
                    if (!this.f356n || this.f350g != f13) {
                        f();
                    }
                    e(d());
                }
            } else if (!this.f356n || this.f350g != f13) {
                f();
            }
            if (this.f354l != null) {
                float f14 = this.f351h;
                if (f14 < this.j || f14 > this.f353k) {
                    throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", new Object[]{Float.valueOf(this.j), Float.valueOf(this.f353k), Float.valueOf(this.f351h)}));
                }
            }
        }
    }

    public final void e(boolean z9) {
        Iterator it = this.f345b.iterator();
        while (it.hasNext()) {
            Animator.AnimatorListener animatorListener = (Animator.AnimatorListener) it.next();
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationEnd(this, z9);
            } else {
                animatorListener.onAnimationEnd(this);
            }
        }
    }

    public final void f() {
        Iterator it = this.f344a.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    public final void g(boolean z9) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z9) {
            this.f355m = false;
        }
    }

    public final float getAnimatedFraction() {
        float c9;
        float b9;
        float c10;
        if (this.f354l == null) {
            return 0.0f;
        }
        if (d()) {
            c9 = b() - this.f351h;
            b9 = b();
            c10 = c();
        } else {
            c9 = this.f351h - c();
            b9 = b();
            c10 = c();
        }
        return c9 / (b9 - c10);
    }

    public final Object getAnimatedValue() {
        return Float.valueOf(a());
    }

    public final long getDuration() {
        h hVar = this.f354l;
        if (hVar == null) {
            return 0;
        }
        return (long) hVar.b();
    }

    public final long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public final void h(float f9) {
        if (this.f350g != f9) {
            float b9 = g.b(f9, c(), b());
            this.f350g = b9;
            if (this.f356n) {
                b9 = (float) Math.floor((double) b9);
            }
            this.f351h = b9;
            this.f349f = 0;
            f();
        }
    }

    public final void i(float f9, float f10) {
        float f11;
        float f12;
        if (f9 <= f10) {
            h hVar = this.f354l;
            if (hVar == null) {
                f11 = -3.4028235E38f;
            } else {
                f11 = hVar.f22007l;
            }
            if (hVar == null) {
                f12 = Float.MAX_VALUE;
            } else {
                f12 = hVar.f22008m;
            }
            float b9 = g.b(f9, f11, f12);
            float b10 = g.b(f10, f11, f12);
            if (b9 != this.j || b10 != this.f353k) {
                this.j = b9;
                this.f353k = b10;
                h((float) ((int) g.b(this.f351h, b9, b10)));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("minFrame (" + f9 + ") must be <= maxFrame (" + f10 + ")");
    }

    public final boolean isRunning() {
        return this.f355m;
    }

    public final void removeAllListeners() {
        this.f345b.clear();
    }

    public final void removeAllUpdateListeners() {
        this.f344a.clear();
    }

    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.f345b.remove(animatorListener);
    }

    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f346c.remove(animatorPauseListener);
    }

    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f344a.remove(animatorUpdateListener);
    }

    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    public final void setRepeatMode(int i6) {
        super.setRepeatMode(i6);
        if (i6 != 2 && this.f348e) {
            this.f348e = false;
            this.f347d = -this.f347d;
        }
    }

    public final void setStartDelay(long j5) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    public final ValueAnimator setDuration(long j5) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
