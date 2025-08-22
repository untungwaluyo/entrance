package y3;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import io.sentry.C1261v1;

public final class E implements F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f24391a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f24392b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f24393c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1261v1 f24394d;

    public E(boolean z9, boolean z10, boolean z11, C1261v1 v1Var) {
        this.f24391a = z9;
        this.f24392b = z10;
        this.f24393c = z11;
        this.f24394d = v1Var;
    }

    public final WindowInsetsCompat c(View view, WindowInsetsCompat windowInsetsCompat, G g5) {
        if (this.f24391a) {
            g5.f24398d = windowInsetsCompat.h() + g5.f24398d;
        }
        boolean g9 = D.g(view);
        if (this.f24392b) {
            if (g9) {
                g5.f24397c = windowInsetsCompat.i() + g5.f24397c;
            } else {
                g5.f24395a = windowInsetsCompat.i() + g5.f24395a;
            }
        }
        if (this.f24393c) {
            if (g9) {
                g5.f24395a = windowInsetsCompat.j() + g5.f24395a;
            } else {
                g5.f24397c = windowInsetsCompat.j() + g5.f24397c;
            }
        }
        ViewCompat.n0(view, g5.f24395a, g5.f24396b, g5.f24397c, g5.f24398d);
        this.f24394d.c(view, windowInsetsCompat, g5);
        return windowInsetsCompat;
    }
}
