package H0;

import android.view.View;

public final class B {

    /* renamed from: a  reason: collision with root package name */
    public J f1530a;

    /* renamed from: b  reason: collision with root package name */
    public int f1531b;

    /* renamed from: c  reason: collision with root package name */
    public int f1532c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1533d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1534e;

    public B() {
        d();
    }

    public final void a() {
        int i6;
        if (this.f1533d) {
            i6 = this.f1530a.i();
        } else {
            i6 = this.f1530a.m();
        }
        this.f1532c = i6;
    }

    public final void b(View view, int i6) {
        if (this.f1533d) {
            this.f1532c = this.f1530a.o() + this.f1530a.d(view);
        } else {
            this.f1532c = this.f1530a.g(view);
        }
        this.f1531b = i6;
    }

    public final void c(View view, int i6) {
        int o5 = this.f1530a.o();
        if (o5 >= 0) {
            b(view, i6);
            return;
        }
        this.f1531b = i6;
        if (this.f1533d) {
            int i9 = (this.f1530a.i() - o5) - this.f1530a.d(view);
            this.f1532c = this.f1530a.i() - i9;
            if (i9 > 0) {
                int e9 = this.f1532c - this.f1530a.e(view);
                int m4 = this.f1530a.m();
                int min = e9 - (Math.min(this.f1530a.g(view) - m4, 0) + m4);
                if (min < 0) {
                    this.f1532c = Math.min(i9, -min) + this.f1532c;
                    return;
                }
                return;
            }
            return;
        }
        int g5 = this.f1530a.g(view);
        int m9 = g5 - this.f1530a.m();
        this.f1532c = g5;
        if (m9 > 0) {
            int i10 = (this.f1530a.i() - Math.min(0, (this.f1530a.i() - o5) - this.f1530a.d(view))) - (this.f1530a.e(view) + g5);
            if (i10 < 0) {
                this.f1532c -= Math.min(m9, -i10);
            }
        }
    }

    public final void d() {
        this.f1531b = -1;
        this.f1532c = Integer.MIN_VALUE;
        this.f1533d = false;
        this.f1534e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f1531b + ", mCoordinate=" + this.f1532c + ", mLayoutFromEnd=" + this.f1533d + ", mValid=" + this.f1534e + '}';
    }
}
