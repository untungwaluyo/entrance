package p;

import android.os.Handler;
import android.widget.AbsListView;

/* renamed from: p.t0  reason: case insensitive filesystem */
public final class C1551t0 implements AbsListView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1555v0 f21902a;

    public C1551t0(C1555v0 v0Var) {
        this.f21902a = v0Var;
    }

    public final void onScrollStateChanged(AbsListView absListView, int i6) {
        if (i6 == 1) {
            C1555v0 v0Var = this.f21902a;
            if (v0Var.f21934z.getInputMethodMode() != 2 && v0Var.f21934z.getContentView() != null) {
                Handler handler = v0Var.f21931v;
                C1549s0 s0Var = v0Var.f21927r;
                handler.removeCallbacks(s0Var);
                s0Var.run();
            }
        }
    }

    public final void onScroll(AbsListView absListView, int i6, int i9, int i10) {
    }
}
