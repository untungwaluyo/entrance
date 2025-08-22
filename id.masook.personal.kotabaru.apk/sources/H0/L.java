package H0;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class L extends a0 {

    /* renamed from: a  reason: collision with root package name */
    public RecyclerView f1575a;

    /* renamed from: b  reason: collision with root package name */
    public final r0 f1576b = new r0(this);

    /* renamed from: c  reason: collision with root package name */
    public I f1577c;

    /* renamed from: d  reason: collision with root package name */
    public I f1578d;

    public static int c(View view, J j) {
        return ((j.e(view) / 2) + j.g(view)) - ((j.n() / 2) + j.m());
    }

    public static View d(Y y8, J j) {
        int v9 = y8.v();
        View view = null;
        if (v9 == 0) {
            return null;
        }
        int n5 = (j.n() / 2) + j.m();
        int i6 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < v9; i9++) {
            View u9 = y8.u(i9);
            int abs = Math.abs(((j.e(u9) / 2) + j.g(u9)) - n5);
            if (abs < i6) {
                view = u9;
                i6 = abs;
            }
        }
        return view;
    }

    public final void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1575a;
        if (recyclerView2 != recyclerView) {
            r0 r0Var = this.f1576b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f7785x0;
                if (arrayList != null) {
                    arrayList.remove(r0Var);
                }
                this.f1575a.setOnFlingListener((a0) null);
            }
            this.f1575a = recyclerView;
            if (recyclerView == null) {
                return;
            }
            if (recyclerView.getOnFlingListener() == null) {
                this.f1575a.j(r0Var);
                this.f1575a.setOnFlingListener(this);
                new Scroller(this.f1575a.getContext(), new DecelerateInterpolator());
                g();
                return;
            }
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
    }

    public int[] b(Y y8, View view) {
        int[] iArr = new int[2];
        if (y8.d()) {
            iArr[0] = c(view, e(y8));
        } else {
            iArr[0] = 0;
        }
        if (y8.e()) {
            iArr[1] = c(view, f(y8));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final J e(Y y8) {
        I i6 = this.f1578d;
        if (i6 == null || ((Y) i6.f1571b) != y8) {
            this.f1578d = new I(y8, 0);
        }
        return this.f1578d;
    }

    public final J f(Y y8) {
        I i6 = this.f1577c;
        if (i6 == null || ((Y) i6.f1571b) != y8) {
            this.f1577c = new I(y8, 1);
        }
        return this.f1577c;
    }

    public final void g() {
        Y layoutManager;
        View view;
        RecyclerView recyclerView = this.f1575a;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            if (layoutManager.e()) {
                view = d(layoutManager, f(layoutManager));
            } else if (layoutManager.d()) {
                view = d(layoutManager, e(layoutManager));
            } else {
                view = null;
            }
            if (view != null) {
                int[] b9 = b(layoutManager, view);
                int i6 = b9[0];
                if (i6 != 0 || b9[1] != 0) {
                    this.f1575a.h0(i6, b9[1], false);
                }
            }
        }
    }
}
