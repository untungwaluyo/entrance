package l3;

import c1.K;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public final class d extends K {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f20419c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f20420d;

    public d(BottomAppBar bottomAppBar, int i6) {
        this.f20420d = bottomAppBar;
        this.f20419c = i6;
    }

    public final void v(FloatingActionButton floatingActionButton) {
        int i6 = BottomAppBar.f13789J0;
        floatingActionButton.setTranslationX(this.f20420d.F(this.f20419c));
        floatingActionButton.k(new c(this), true);
    }
}
