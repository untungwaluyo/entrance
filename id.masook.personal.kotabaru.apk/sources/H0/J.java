package H0;

import R0.a;
import android.graphics.Rect;
import android.view.View;
import n0.C1434d;
import n0.C1437g;

public abstract class J {

    /* renamed from: a  reason: collision with root package name */
    public int f1570a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1571b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1572c;

    public J(int i6, String str, String str2) {
        this.f1570a = i6;
        this.f1571b = str;
        this.f1572c = str2;
    }

    public static J b(Y y8, int i6) {
        if (i6 == 0) {
            return new I(y8, 0);
        }
        if (i6 == 1) {
            return new I(y8, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract void a(a aVar);

    public abstract void c(a aVar);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f1570a) {
            return 0;
        }
        return n() - this.f1570a;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i6);

    public abstract void s(a aVar);

    public abstract void t(a aVar);

    public abstract void u(a aVar);

    public abstract void v(a aVar);

    public abstract B2.a w(a aVar);

    public J(Y y8) {
        this.f1570a = Integer.MIN_VALUE;
        this.f1572c = new Rect();
        this.f1571b = y8;
    }

    public J(C1437g gVar) {
        this.f1570a = 0;
        this.f1572c = new C1434d();
        this.f1571b = gVar;
    }
}
