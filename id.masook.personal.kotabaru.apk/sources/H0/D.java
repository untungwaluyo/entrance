package H0;

import android.view.View;
import java.util.List;

public final class D {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1539a;

    /* renamed from: b  reason: collision with root package name */
    public int f1540b;

    /* renamed from: c  reason: collision with root package name */
    public int f1541c;

    /* renamed from: d  reason: collision with root package name */
    public int f1542d;

    /* renamed from: e  reason: collision with root package name */
    public int f1543e;

    /* renamed from: f  reason: collision with root package name */
    public int f1544f;

    /* renamed from: g  reason: collision with root package name */
    public int f1545g;

    /* renamed from: h  reason: collision with root package name */
    public int f1546h;

    /* renamed from: i  reason: collision with root package name */
    public int f1547i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public List f1548k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f1549l;

    public final void a(View view) {
        int b9;
        int size = this.f1548k.size();
        View view2 = null;
        int i6 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < size; i9++) {
            View view3 = ((o0) this.f1548k.get(i9)).f1737a;
            Z z9 = (Z) view3.getLayoutParams();
            if (view3 != view && !z9.f1611a.i() && (b9 = (z9.f1611a.b() - this.f1542d) * this.f1543e) >= 0 && b9 < i6) {
                view2 = view3;
                if (b9 == 0) {
                    break;
                }
                i6 = b9;
            }
        }
        if (view2 == null) {
            this.f1542d = -1;
        } else {
            this.f1542d = ((Z) view2.getLayoutParams()).f1611a.b();
        }
    }

    public final View b(e0 e0Var) {
        List list = this.f1548k;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((o0) this.f1548k.get(i6)).f1737a;
                Z z9 = (Z) view.getLayoutParams();
                if (!z9.f1611a.i() && this.f1542d == z9.f1611a.b()) {
                    a(view);
                    return view;
                }
            }
            return null;
        }
        View view2 = e0Var.k(this.f1542d, Long.MAX_VALUE).f1737a;
        this.f1542d += this.f1543e;
        return view2;
    }
}
