package H0;

import android.graphics.Rect;
import android.view.View;

public final class I extends J {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1569d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(Y y8, int i6) {
        super(y8);
        this.f1569d = i6;
    }

    public final int d(View view) {
        switch (this.f1569d) {
            case 0:
                ((Y) this.f1571b).getClass();
                return view.getRight() + ((Z) view.getLayoutParams()).f1612b.right + ((Z) view.getLayoutParams()).rightMargin;
            default:
                ((Y) this.f1571b).getClass();
                return view.getBottom() + ((Z) view.getLayoutParams()).f1612b.bottom + ((Z) view.getLayoutParams()).bottomMargin;
        }
    }

    public final int e(View view) {
        switch (this.f1569d) {
            case 0:
                Z z9 = (Z) view.getLayoutParams();
                ((Y) this.f1571b).getClass();
                return Y.A(view) + z9.leftMargin + z9.rightMargin;
            default:
                Z z10 = (Z) view.getLayoutParams();
                ((Y) this.f1571b).getClass();
                return Y.z(view) + z10.topMargin + z10.bottomMargin;
        }
    }

    public final int f(View view) {
        switch (this.f1569d) {
            case 0:
                Z z9 = (Z) view.getLayoutParams();
                ((Y) this.f1571b).getClass();
                return Y.z(view) + z9.topMargin + z9.bottomMargin;
            default:
                Z z10 = (Z) view.getLayoutParams();
                ((Y) this.f1571b).getClass();
                return Y.A(view) + z10.leftMargin + z10.rightMargin;
        }
    }

    public final int g(View view) {
        switch (this.f1569d) {
            case 0:
                ((Y) this.f1571b).getClass();
                return (view.getLeft() - ((Z) view.getLayoutParams()).f1612b.left) - ((Z) view.getLayoutParams()).leftMargin;
            default:
                ((Y) this.f1571b).getClass();
                return (view.getTop() - ((Z) view.getLayoutParams()).f1612b.top) - ((Z) view.getLayoutParams()).topMargin;
        }
    }

    public final int h() {
        switch (this.f1569d) {
            case 0:
                return ((Y) this.f1571b).f1609n;
            default:
                return ((Y) this.f1571b).f1610o;
        }
    }

    public final int i() {
        switch (this.f1569d) {
            case 0:
                Y y8 = (Y) this.f1571b;
                return y8.f1609n - y8.E();
            default:
                Y y9 = (Y) this.f1571b;
                return y9.f1610o - y9.C();
        }
    }

    public final int j() {
        switch (this.f1569d) {
            case 0:
                return ((Y) this.f1571b).E();
            default:
                return ((Y) this.f1571b).C();
        }
    }

    public final int k() {
        switch (this.f1569d) {
            case 0:
                return ((Y) this.f1571b).f1607l;
            default:
                return ((Y) this.f1571b).f1608m;
        }
    }

    public final int l() {
        switch (this.f1569d) {
            case 0:
                return ((Y) this.f1571b).f1608m;
            default:
                return ((Y) this.f1571b).f1607l;
        }
    }

    public final int m() {
        switch (this.f1569d) {
            case 0:
                return ((Y) this.f1571b).D();
            default:
                return ((Y) this.f1571b).F();
        }
    }

    public final int n() {
        switch (this.f1569d) {
            case 0:
                Y y8 = (Y) this.f1571b;
                return (y8.f1609n - y8.D()) - y8.E();
            default:
                Y y9 = (Y) this.f1571b;
                return (y9.f1610o - y9.F()) - y9.C();
        }
    }

    public final int p(View view) {
        switch (this.f1569d) {
            case 0:
                Rect rect = (Rect) this.f1572c;
                ((Y) this.f1571b).J(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.f1572c;
                ((Y) this.f1571b).J(view, rect2);
                return rect2.bottom;
        }
    }

    public final int q(View view) {
        switch (this.f1569d) {
            case 0:
                Rect rect = (Rect) this.f1572c;
                ((Y) this.f1571b).J(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.f1572c;
                ((Y) this.f1571b).J(view, rect2);
                return rect2.top;
        }
    }

    public final void r(int i6) {
        switch (this.f1569d) {
            case 0:
                ((Y) this.f1571b).N(i6);
                return;
            default:
                ((Y) this.f1571b).O(i6);
                return;
        }
    }
}
