package J3;

import F3.e;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import h3.C1041a;

public final class a extends e {

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ int f3106k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i6) {
        super(7);
        this.f3106k = i6;
    }

    public final void p(TabLayout tabLayout, View view, View view2, float f9, Drawable drawable) {
        float f10;
        float f11;
        float f12;
        switch (this.f3106k) {
            case 0:
                RectF m4 = e.m(tabLayout, view);
                RectF m9 = e.m(tabLayout, view2);
                if (m4.left < m9.left) {
                    double d9 = (((double) f9) * 3.141592653589793d) / 2.0d;
                    f11 = (float) (1.0d - Math.cos(d9));
                    f10 = (float) Math.sin(d9);
                } else {
                    double d10 = (((double) f9) * 3.141592653589793d) / 2.0d;
                    f11 = (float) Math.sin(d10);
                    f10 = (float) (1.0d - Math.cos(d10));
                }
                drawable.setBounds(C1041a.c(f11, (int) m4.left, (int) m9.left), drawable.getBounds().top, C1041a.c(f10, (int) m4.right, (int) m9.right), drawable.getBounds().bottom);
                return;
            default:
                int i6 = (f9 > 0.5f ? 1 : (f9 == 0.5f ? 0 : -1));
                if (i6 >= 0) {
                    view = view2;
                }
                RectF m10 = e.m(tabLayout, view);
                if (i6 < 0) {
                    f12 = C1041a.b(1.0f, 0.0f, 0.0f, 0.5f, f9);
                } else {
                    f12 = C1041a.b(0.0f, 1.0f, 0.5f, 1.0f, f9);
                }
                drawable.setBounds((int) m10.left, drawable.getBounds().top, (int) m10.right, drawable.getBounds().bottom);
                drawable.setAlpha((int) (f12 * 255.0f));
                return;
        }
    }
}
