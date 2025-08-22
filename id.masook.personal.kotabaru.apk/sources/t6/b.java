package T6;

import H7.r;
import L7.d;
import L7.i;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.Q;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0965v;
import f8.C0966w;
import id.masook.masookpersonal.ui.splashscreen.SplashScreenActivity;

public final class b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5503e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ SplashScreenActivity f5504f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(SplashScreenActivity splashScreenActivity, d dVar) {
        super(2, dVar);
        this.f5504f = splashScreenActivity;
    }

    public final d d(d dVar, Object obj) {
        return new b(this.f5504f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f5503e;
        SplashScreenActivity splashScreenActivity = this.f5504f;
        if (i6 == 0) {
            c.p(obj);
            this.f5503e = 1;
            if (C0966w.g(splashScreenActivity.f17935G, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (splashScreenActivity.f17934F) {
            d dVar = (d) splashScreenActivity.f17933E.getValue();
            dVar.getClass();
            C0966w.q(Q.g(dVar), (i) null, (C0965v) null, new c(dVar, (d) null), 3);
        } else {
            splashScreenActivity.r();
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((b) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
