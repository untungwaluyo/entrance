package H0;

import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;

public final class i0 {

    /* renamed from: a  reason: collision with root package name */
    public int f1671a;

    /* renamed from: b  reason: collision with root package name */
    public int f1672b;

    /* renamed from: c  reason: collision with root package name */
    public int f1673c;

    /* renamed from: d  reason: collision with root package name */
    public int f1674d;

    /* renamed from: e  reason: collision with root package name */
    public Interpolator f1675e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1676f;

    public final void a(RecyclerView recyclerView) {
        int i6 = this.f1674d;
        if (i6 >= 0) {
            this.f1674d = -1;
            recyclerView.P(i6);
            this.f1676f = false;
        } else if (this.f1676f) {
            Interpolator interpolator = this.f1675e;
            if (interpolator == null || this.f1673c >= 1) {
                int i9 = this.f1673c;
                if (i9 >= 1) {
                    recyclerView.f7777s0.c(this.f1671a, this.f1672b, i9, interpolator);
                    this.f1676f = false;
                    return;
                }
                throw new IllegalStateException("Scroll duration must be a positive number");
            }
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
    }
}
