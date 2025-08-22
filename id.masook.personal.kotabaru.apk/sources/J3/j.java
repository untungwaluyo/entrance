package J3;

import android.view.View;

public final class j implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f3126a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f3127b;

    public j(k kVar, View view) {
        this.f3127b = kVar;
        this.f3126a = view;
    }

    public final void onLayoutChange(View view, int i6, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        View view2 = this.f3126a;
        if (view2.getVisibility() == 0) {
            this.f3127b.c(view2);
        }
    }
}
