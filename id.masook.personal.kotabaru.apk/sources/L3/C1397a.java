package l3;

import K.e;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.bottomappbar.BottomAppBar;

/* renamed from: l3.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1397a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20414a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f20415b;

    public /* synthetic */ C1397a(View view, int i6) {
        this.f20414a = i6;
        this.f20415b = view;
    }

    public final void run() {
        View view = this.f20415b;
        switch (this.f20414a) {
            case 0:
                int i6 = BottomAppBar.f13789J0;
                view.requestLayout();
                return;
            default:
                ((InputMethodManager) e.i(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                return;
        }
    }
}
