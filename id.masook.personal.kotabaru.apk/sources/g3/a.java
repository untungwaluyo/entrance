package G3;

import Q2.e;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.material.sidesheet.SideSheetBehavior;

public final class a extends e {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1407c;

    /* renamed from: d  reason: collision with root package name */
    public final SideSheetBehavior f1408d;

    public /* synthetic */ a(SideSheetBehavior sideSheetBehavior, int i6) {
        this.f1407c = i6;
        this.f1408d = sideSheetBehavior;
    }

    public final void D(ViewGroup.MarginLayoutParams marginLayoutParams, int i6) {
        switch (this.f1407c) {
            case 0:
                marginLayoutParams.leftMargin = i6;
                return;
            default:
                marginLayoutParams.rightMargin = i6;
                return;
        }
    }

    public final void E(ViewGroup.MarginLayoutParams marginLayoutParams, int i6, int i9) {
        switch (this.f1407c) {
            case 0:
                if (i6 <= this.f1408d.f14123m) {
                    marginLayoutParams.leftMargin = i9;
                    return;
                }
                return;
            default:
                int i10 = this.f1408d.f14123m;
                if (i6 <= i10) {
                    marginLayoutParams.rightMargin = i10 - i6;
                    return;
                }
                return;
        }
    }

    public final int b(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f1407c) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    public final float c(int i6) {
        switch (this.f1407c) {
            case 0:
                float j = (float) j();
                return (((float) i6) - j) / (((float) i()) - j);
            default:
                float f9 = (float) this.f1408d.f14123m;
                return (f9 - ((float) i6)) / (f9 - ((float) i()));
        }
    }

    public final int h(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f1407c) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    public final int i() {
        switch (this.f1407c) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f1408d;
                return Math.max(0, sideSheetBehavior.f14124n + sideSheetBehavior.f14125o);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f1408d;
                return Math.max(0, (sideSheetBehavior2.f14123m - sideSheetBehavior2.f14122l) - sideSheetBehavior2.f14125o);
        }
    }

    public final int j() {
        switch (this.f1407c) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f1408d;
                return (-sideSheetBehavior.f14122l) - sideSheetBehavior.f14125o;
            default:
                return this.f1408d.f14123m;
        }
    }

    public final int k() {
        switch (this.f1407c) {
            case 0:
                return this.f1408d.f14125o;
            default:
                return this.f1408d.f14123m;
        }
    }

    public final int l() {
        switch (this.f1407c) {
            case 0:
                return -this.f1408d.f14122l;
            default:
                return i();
        }
    }

    public final int m(View view) {
        switch (this.f1407c) {
            case 0:
                return view.getRight() + this.f1408d.f14125o;
            default:
                return view.getLeft() - this.f1408d.f14125o;
        }
    }

    public final int n(CoordinatorLayout coordinatorLayout) {
        switch (this.f1407c) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    public final int o() {
        switch (this.f1407c) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    public final boolean p(float f9) {
        switch (this.f1407c) {
            case 0:
                return f9 > 0.0f;
            default:
                return f9 < 0.0f;
        }
    }

    public final boolean q(View view) {
        switch (this.f1407c) {
            case 0:
                if (view.getRight() < (i() - j()) / 2) {
                    return true;
                }
                return false;
            default:
                if (view.getLeft() > (i() + this.f1408d.f14123m) / 2) {
                    return true;
                }
                return false;
        }
    }

    public final boolean r(float f9, float f10) {
        switch (this.f1407c) {
            case 0:
                if (Math.abs(f9) > Math.abs(f10)) {
                    float abs = Math.abs(f9);
                    this.f1408d.getClass();
                    if (abs > ((float) HttpStatus.HTTP_INTERNAL_SERVER_ERROR)) {
                        return true;
                    }
                }
                return false;
            default:
                if (Math.abs(f9) > Math.abs(f10)) {
                    float abs2 = Math.abs(f9);
                    this.f1408d.getClass();
                    if (abs2 > ((float) HttpStatus.HTTP_INTERNAL_SERVER_ERROR)) {
                        return true;
                    }
                }
                return false;
        }
    }

    public final boolean y(View view, float f9) {
        switch (this.f1407c) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f1408d;
                float abs = Math.abs((f9 * sideSheetBehavior.f14121k) + ((float) view.getLeft()));
                sideSheetBehavior.getClass();
                if (abs > 0.5f) {
                    return true;
                }
                return false;
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f1408d;
                float abs2 = Math.abs((f9 * sideSheetBehavior2.f14121k) + ((float) view.getRight()));
                sideSheetBehavior2.getClass();
                if (abs2 > 0.5f) {
                    return true;
                }
                return false;
        }
    }
}
