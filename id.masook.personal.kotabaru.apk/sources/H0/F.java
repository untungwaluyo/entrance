package H0;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

public class F {

    /* renamed from: a  reason: collision with root package name */
    public int f1553a = -1;

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f1554b;

    /* renamed from: c  reason: collision with root package name */
    public Y f1555c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1556d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1557e;

    /* renamed from: f  reason: collision with root package name */
    public View f1558f;

    /* renamed from: g  reason: collision with root package name */
    public final i0 f1559g;

    /* renamed from: h  reason: collision with root package name */
    public final LinearInterpolator f1560h;

    /* renamed from: i  reason: collision with root package name */
    public final DecelerateInterpolator f1561i;
    public PointF j;

    /* renamed from: k  reason: collision with root package name */
    public final DisplayMetrics f1562k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f1563l;

    /* renamed from: m  reason: collision with root package name */
    public float f1564m;

    /* renamed from: n  reason: collision with root package name */
    public int f1565n;

    /* renamed from: o  reason: collision with root package name */
    public int f1566o;

    /* JADX WARNING: type inference failed for: r1v0, types: [H0.i0, java.lang.Object] */
    public F(Context context) {
        ? obj = new Object();
        obj.f1674d = -1;
        obj.f1676f = false;
        obj.f1671a = 0;
        obj.f1672b = 0;
        obj.f1673c = Integer.MIN_VALUE;
        obj.f1675e = null;
        this.f1559g = obj;
        this.f1560h = new LinearInterpolator();
        this.f1561i = new DecelerateInterpolator();
        this.f1563l = false;
        this.f1565n = 0;
        this.f1566o = 0;
        this.f1562k = context.getResources().getDisplayMetrics();
    }

    public static int a(int i6, int i9, int i10, int i11, int i12) {
        if (i12 == -1) {
            return i10 - i6;
        }
        if (i12 == 0) {
            int i13 = i10 - i6;
            if (i13 > 0) {
                return i13;
            }
            int i14 = i11 - i9;
            if (i14 < 0) {
                return i14;
            }
            return 0;
        } else if (i12 == 1) {
            return i11 - i9;
        } else {
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
    }

    public int b(View view, int i6) {
        Y y8 = this.f1555c;
        if (y8 == null || !y8.d()) {
            return 0;
        }
        Z z9 = (Z) view.getLayoutParams();
        return a((view.getLeft() - ((Z) view.getLayoutParams()).f1612b.left) - z9.leftMargin, view.getRight() + ((Z) view.getLayoutParams()).f1612b.right + z9.rightMargin, y8.D(), y8.f1609n - y8.E(), i6);
    }

    public int c(View view, int i6) {
        Y y8 = this.f1555c;
        if (y8 == null || !y8.e()) {
            return 0;
        }
        Z z9 = (Z) view.getLayoutParams();
        return a((view.getTop() - ((Z) view.getLayoutParams()).f1612b.top) - z9.topMargin, view.getBottom() + ((Z) view.getLayoutParams()).f1612b.bottom + z9.bottomMargin, y8.F(), y8.f1610o - y8.C(), i6);
    }

    public float d(DisplayMetrics displayMetrics) {
        return 25.0f / ((float) displayMetrics.densityDpi);
    }

    public int e(int i6) {
        float abs = (float) Math.abs(i6);
        if (!this.f1563l) {
            this.f1564m = d(this.f1562k);
            this.f1563l = true;
        }
        return (int) Math.ceil((double) (abs * this.f1564m));
    }

    public PointF f(int i6) {
        Y y8 = this.f1555c;
        if (y8 instanceof j0) {
            return ((j0) y8).a(i6);
        }
        return null;
    }

    public final void g(int i6, int i9) {
        PointF f9;
        RecyclerView recyclerView = this.f1554b;
        int i10 = -1;
        if (this.f1553a == -1 || recyclerView == null) {
            i();
        }
        if (this.f1556d && this.f1558f == null && this.f1555c != null && (f9 = f(this.f1553a)) != null) {
            float f10 = f9.x;
            if (!(f10 == 0.0f && f9.y == 0.0f)) {
                recyclerView.e0((int) Math.signum(f10), (int) Math.signum(f9.y), (int[]) null);
            }
        }
        boolean z9 = false;
        this.f1556d = false;
        View view = this.f1558f;
        i0 i0Var = this.f1559g;
        if (view != null) {
            this.f1554b.getClass();
            o0 L9 = RecyclerView.L(view);
            if (L9 != null) {
                i10 = L9.b();
            }
            if (i10 == this.f1553a) {
                View view2 = this.f1558f;
                k0 k0Var = recyclerView.v0;
                h(view2, i0Var);
                i0Var.a(recyclerView);
                i();
            } else {
                this.f1558f = null;
            }
        }
        if (this.f1557e) {
            k0 k0Var2 = recyclerView.v0;
            if (this.f1554b.f7768n.v() == 0) {
                i();
            } else {
                int i11 = this.f1565n;
                int i12 = i11 - i6;
                if (i11 * i12 <= 0) {
                    i12 = 0;
                }
                this.f1565n = i12;
                int i13 = this.f1566o;
                int i14 = i13 - i9;
                if (i13 * i14 <= 0) {
                    i14 = 0;
                }
                this.f1566o = i14;
                if (i12 == 0 && i14 == 0) {
                    PointF f11 = f(this.f1553a);
                    if (f11 != null) {
                        float f12 = f11.x;
                        if (!(f12 == 0.0f && f11.y == 0.0f)) {
                            float f13 = f11.y;
                            float sqrt = (float) Math.sqrt((double) ((f13 * f13) + (f12 * f12)));
                            float f14 = f11.x / sqrt;
                            f11.x = f14;
                            float f15 = f11.y / sqrt;
                            f11.y = f15;
                            this.j = f11;
                            this.f1565n = (int) (f14 * 10000.0f);
                            this.f1566o = (int) (f15 * 10000.0f);
                            int e9 = e(10000);
                            LinearInterpolator linearInterpolator = this.f1560h;
                            i0Var.f1671a = (int) (((float) this.f1565n) * 1.2f);
                            i0Var.f1672b = (int) (((float) this.f1566o) * 1.2f);
                            i0Var.f1673c = (int) (((float) e9) * 1.2f);
                            i0Var.f1675e = linearInterpolator;
                            i0Var.f1676f = true;
                        }
                    }
                    i0Var.f1674d = this.f1553a;
                    i();
                }
            }
            if (i0Var.f1674d >= 0) {
                z9 = true;
            }
            i0Var.a(recyclerView);
            if (z9 && this.f1557e) {
                this.f1556d = true;
                recyclerView.f7777s0.b();
            }
        }
    }

    public void h(View view, i0 i0Var) {
        int i6;
        int i9;
        int i10;
        PointF pointF = this.j;
        int i11 = 0;
        if (pointF == null || pointF.x == 0.0f) {
            i6 = 0;
        } else if (i10 > 0) {
            i6 = 1;
        } else {
            i6 = -1;
        }
        int b9 = b(view, i6);
        PointF pointF2 = this.j;
        if (!(pointF2 == null || pointF2.y == 0.0f)) {
            i11 = i9 > 0 ? 1 : -1;
        }
        int c9 = c(view, i11);
        int ceil = (int) Math.ceil(((double) e((int) Math.sqrt((double) ((c9 * c9) + (b9 * b9))))) / 0.3356d);
        if (ceil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.f1561i;
            i0Var.f1671a = -b9;
            i0Var.f1672b = -c9;
            i0Var.f1673c = ceil;
            i0Var.f1675e = decelerateInterpolator;
            i0Var.f1676f = true;
        }
    }

    public final void i() {
        if (this.f1557e) {
            this.f1557e = false;
            this.f1566o = 0;
            this.f1565n = 0;
            this.j = null;
            this.f1554b.v0.f1688a = -1;
            this.f1558f = null;
            this.f1553a = -1;
            this.f1556d = false;
            Y y8 = this.f1555c;
            if (y8.f1601e == this) {
                y8.f1601e = null;
            }
            this.f1555c = null;
            this.f1554b = null;
        }
    }
}
