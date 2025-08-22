package n3;

import V.S;
import V.Z;
import V.n0;
import android.view.View;
import androidx.core.view.WindowInsetsAnimationCompat$Callback;
import androidx.core.view.WindowInsetsCompat;
import h3.C1041a;
import java.util.Iterator;
import java.util.List;

public final class g extends WindowInsetsAnimationCompat$Callback {

    /* renamed from: c  reason: collision with root package name */
    public final View f20822c;

    /* renamed from: d  reason: collision with root package name */
    public int f20823d;

    /* renamed from: e  reason: collision with root package name */
    public int f20824e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f20825f = new int[2];

    public g(View view) {
        super(0);
        this.f20822c = view;
    }

    public final void b(Z z9) {
        this.f20822c.setTranslationY(0.0f);
    }

    public final void c(Z z9) {
        View view = this.f20822c;
        int[] iArr = this.f20825f;
        view.getLocationOnScreen(iArr);
        this.f20823d = iArr[1];
    }

    public final WindowInsetsCompat d(WindowInsetsCompat windowInsetsCompat, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Z z9 = (Z) it.next();
            if ((z9.f5820a.c() & n0.a()) != 0) {
                int i6 = this.f20824e;
                this.f20822c.setTranslationY((float) C1041a.c(z9.f5820a.b(), i6, 0));
                break;
            }
        }
        return windowInsetsCompat;
    }

    public final S e(Z z9, S s3) {
        View view = this.f20822c;
        int[] iArr = this.f20825f;
        view.getLocationOnScreen(iArr);
        int i6 = this.f20823d - iArr[1];
        this.f20824e = i6;
        view.setTranslationY((float) i6);
        return s3;
    }
}
