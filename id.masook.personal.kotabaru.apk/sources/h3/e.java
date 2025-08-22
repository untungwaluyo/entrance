package h3;

import A1.c;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public long f16926a;

    /* renamed from: b  reason: collision with root package name */
    public long f16927b;

    /* renamed from: c  reason: collision with root package name */
    public TimeInterpolator f16928c = null;

    /* renamed from: d  reason: collision with root package name */
    public int f16929d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f16930e = 1;

    public e(long j) {
        this.f16926a = j;
        this.f16927b = 150;
    }

    public final void a(ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay(this.f16926a);
        objectAnimator.setDuration(this.f16927b);
        objectAnimator.setInterpolator(b());
        objectAnimator.setRepeatCount(this.f16929d);
        objectAnimator.setRepeatMode(this.f16930e);
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f16928c;
        if (timeInterpolator != null) {
            return timeInterpolator;
        }
        return C1041a.f16919b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f16926a == eVar.f16926a && this.f16927b == eVar.f16927b && this.f16929d == eVar.f16929d && this.f16930e == eVar.f16930e) {
            return b().getClass().equals(eVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f16926a;
        long j5 = this.f16927b;
        return ((((b().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31)) * 31) + this.f16929d) * 31) + this.f16930e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n");
        sb.append(e.class.getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" delay: ");
        sb.append(this.f16926a);
        sb.append(" duration: ");
        sb.append(this.f16927b);
        sb.append(" interpolator: ");
        sb.append(b().getClass());
        sb.append(" repeatCount: ");
        sb.append(this.f16929d);
        sb.append(" repeatMode: ");
        return c.l(sb, this.f16930e, "}\n");
    }
}
