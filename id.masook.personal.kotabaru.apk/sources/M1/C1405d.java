package m1;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.airbnb.lottie.LottieAnimationView;
import g6.C1006w;
import io.sentry.C1219j1;
import java.util.concurrent.Callable;
import l1.C1391d;
import p1.l;

/* renamed from: m1.d  reason: case insensitive filesystem */
public final /* synthetic */ class C1405d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20512a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f20513b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f20514c;

    public /* synthetic */ C1405d(Object obj, int i6, int i9) {
        this.f20512a = i9;
        this.f20514c = obj;
        this.f20513b = i6;
    }

    public final Object call() {
        switch (this.f20512a) {
            case 0:
                C1006w wVar = (C1006w) this.f20514c;
                int a3 = g.a((WorkDatabase) wVar.f16763a, "next_job_scheduler_id");
                if (a3 < 0 || a3 > this.f20513b) {
                    ((C1219j1) ((WorkDatabase) wVar.f16763a).w()).insertPreference(new C1391d("next_job_scheduler_id", Long.valueOf((long) 1)));
                    a3 = 0;
                }
                return Integer.valueOf(a3);
            default:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f20514c;
                boolean z9 = lottieAnimationView.f9210m;
                int i6 = this.f20513b;
                if (!z9) {
                    return l.f(lottieAnimationView.getContext(), (String) null, i6);
                }
                Context context = lottieAnimationView.getContext();
                return l.f(context, l.k(context, i6), i6);
        }
    }
}
