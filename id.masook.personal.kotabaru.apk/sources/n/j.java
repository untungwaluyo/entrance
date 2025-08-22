package n;

import android.view.animation.Interpolator;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.google.android.gms.internal.measurement.C0540e2;
import java.util.ArrayList;
import java.util.Iterator;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f20730a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public long f20731b = -1;

    /* renamed from: c  reason: collision with root package name */
    public Interpolator f20732c;

    /* renamed from: d  reason: collision with root package name */
    public C0540e2 f20733d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f20734e;

    /* renamed from: f  reason: collision with root package name */
    public final i f20735f = new i(this);

    public final void a() {
        if (this.f20734e) {
            Iterator it = this.f20730a.iterator();
            while (it.hasNext()) {
                ((ViewPropertyAnimatorCompat) it.next()).b();
            }
            this.f20734e = false;
        }
    }

    public final void b() {
        if (!this.f20734e) {
            Iterator it = this.f20730a.iterator();
            while (it.hasNext()) {
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = (ViewPropertyAnimatorCompat) it.next();
                long j = this.f20731b;
                if (j >= 0) {
                    viewPropertyAnimatorCompat.d(j);
                }
                Interpolator interpolator = this.f20732c;
                if (interpolator != null) {
                    viewPropertyAnimatorCompat.e(interpolator);
                }
                if (this.f20733d != null) {
                    viewPropertyAnimatorCompat.f(this.f20735f);
                }
                viewPropertyAnimatorCompat.i();
            }
            this.f20734e = true;
        }
    }
}
