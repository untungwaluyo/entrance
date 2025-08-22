package p1;

import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;

/* renamed from: p1.g  reason: case insensitive filesystem */
public final class C1578g implements x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21995a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f21996b;

    public C1578g(LottieAnimationView lottieAnimationView, int i6) {
        this.f21995a = i6;
        switch (i6) {
            case 1:
                this.f21996b = new WeakReference(lottieAnimationView);
                return;
            default:
                this.f21996b = new WeakReference(lottieAnimationView);
                return;
        }
    }

    public final void onResult(Object obj) {
        switch (this.f21995a) {
            case 0:
                Throwable th = (Throwable) obj;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f21996b.get();
                if (lottieAnimationView != null) {
                    int i6 = lottieAnimationView.f9205g;
                    if (i6 != 0) {
                        lottieAnimationView.setImageResource(i6);
                    }
                    x xVar = lottieAnimationView.f9204f;
                    if (xVar == null) {
                        xVar = LottieAnimationView.f9201q;
                    }
                    xVar.onResult(th);
                    return;
                }
                return;
            default:
                h hVar = (h) obj;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.f21996b.get();
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setComposition(hVar);
                    return;
                }
                return;
        }
    }
}
