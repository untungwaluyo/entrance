package i3;

import G.b;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.datepicker.n;

/* renamed from: i3.a  reason: case insensitive filesystem */
public abstract class C1116a extends b {

    /* renamed from: a  reason: collision with root package name */
    public n f17432a;

    public boolean k(CoordinatorLayout coordinatorLayout, View view, int i6) {
        v(coordinatorLayout, view, i6);
        if (this.f17432a == null) {
            this.f17432a = new n(view);
        }
        n nVar = this.f17432a;
        View view2 = nVar.f13983a;
        nVar.f13984b = view2.getTop();
        nVar.f13985c = view2.getLeft();
        n nVar2 = this.f17432a;
        View view3 = nVar2.f13983a;
        ViewCompat.O(view3, 0 - (view3.getTop() - nVar2.f13984b));
        ViewCompat.N(view3, 0 - (view3.getLeft() - nVar2.f13985c));
        return true;
    }

    public void v(CoordinatorLayout coordinatorLayout, View view, int i6) {
        coordinatorLayout.p(view, i6);
    }
}
