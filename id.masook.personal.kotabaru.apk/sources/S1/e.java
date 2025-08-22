package s1;

import C1.a;
import android.view.animation.Interpolator;
import b3.C;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.List;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f23139a = new ArrayList(1);

    /* renamed from: b  reason: collision with root package name */
    public boolean f23140b = false;

    /* renamed from: c  reason: collision with root package name */
    public final C1711b f23141c;

    /* renamed from: d  reason: collision with root package name */
    public float f23142d = 0.0f;

    /* renamed from: e  reason: collision with root package name */
    public c f23143e;

    /* renamed from: f  reason: collision with root package name */
    public Object f23144f = null;

    /* renamed from: g  reason: collision with root package name */
    public float f23145g = -1.0f;

    /* renamed from: h  reason: collision with root package name */
    public float f23146h = -1.0f;

    public e(List list) {
        C1711b bVar;
        C1711b cVar;
        if (list.isEmpty()) {
            bVar = new C(28);
        } else {
            if (list.size() == 1) {
                cVar = new d(list);
            } else {
                cVar = new C1712c(list);
            }
            bVar = cVar;
        }
        this.f23141c = bVar;
    }

    public final void a(C1710a aVar) {
        this.f23139a.add(aVar);
    }

    public float b() {
        if (this.f23146h == -1.0f) {
            this.f23146h = this.f23141c.b();
        }
        return this.f23146h;
    }

    public final float c() {
        Interpolator interpolator;
        a e9 = this.f23141c.e();
        if (e9 == null || e9.c() || (interpolator = e9.f517d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(d());
    }

    public final float d() {
        if (this.f23140b) {
            return 0.0f;
        }
        a e9 = this.f23141c.e();
        if (e9.c()) {
            return 0.0f;
        }
        return (this.f23142d - e9.b()) / (e9.a() - e9.b());
    }

    public Object e() {
        Object obj;
        Interpolator interpolator;
        float d9 = d();
        c cVar = this.f23143e;
        C1711b bVar = this.f23141c;
        if (cVar == null && bVar.c(d9) && !k()) {
            return this.f23144f;
        }
        a e9 = bVar.e();
        Interpolator interpolator2 = e9.f518e;
        if (interpolator2 == null || (interpolator = e9.f519f) == null) {
            obj = f(e9, c());
        } else {
            obj = g(e9, d9, interpolator2.getInterpolation(d9), interpolator.getInterpolation(d9));
        }
        this.f23144f = obj;
        return obj;
    }

    public abstract Object f(a aVar, float f9);

    public Object g(a aVar, float f9, float f10, float f11) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void h() {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f23139a;
            if (i6 < arrayList.size()) {
                ((C1710a) arrayList.get(i6)).b();
                i6++;
            } else {
                return;
            }
        }
    }

    public void i(float f9) {
        C1711b bVar = this.f23141c;
        if (!bVar.isEmpty()) {
            if (this.f23145g == -1.0f) {
                this.f23145g = bVar.d();
            }
            float f10 = this.f23145g;
            if (f9 < f10) {
                if (f10 == -1.0f) {
                    this.f23145g = bVar.d();
                }
                f9 = this.f23145g;
            } else if (f9 > b()) {
                f9 = b();
            }
            if (f9 != this.f23142d) {
                this.f23142d = f9;
                if (bVar.g(f9)) {
                    h();
                }
            }
        }
    }

    public final void j(c cVar) {
        c cVar2 = this.f23143e;
        if (cVar2 != null) {
            cVar2.getClass();
        }
        this.f23143e = cVar;
    }

    public boolean k() {
        return false;
    }
}
