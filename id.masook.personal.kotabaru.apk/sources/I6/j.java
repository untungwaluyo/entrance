package I6;

import J3.d;
import J3.h;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import g6.V;
import kotlin.jvm.internal.k;

public final class j implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2728a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2729b;

    public /* synthetic */ j(Object obj, int i6) {
        this.f2728a = i6;
        this.f2729b = obj;
    }

    public final void a(h hVar) {
        switch (this.f2728a) {
            case 0:
                k kVar = (k) this.f2729b;
                if (hVar == null || hVar.f3119b != 0) {
                    V v9 = kVar.f2731X;
                    k.c(v9);
                    ((ImageView) v9.f16482b).setVisibility(8);
                    return;
                }
                V v10 = kVar.f2731X;
                k.c(v10);
                ((ImageView) v10.f16482b).setVisibility(0);
                return;
            default:
                ((ViewPager) this.f2729b).setCurrentItem(hVar.f3119b);
                return;
        }
    }
}
