package A3;

import android.view.View;
import com.google.android.material.navigation.NavigationView;
import g6.V;
import java.util.Objects;
import l0.C1384c;
import z3.c;

public final class v implements C1384c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NavigationView f124a;

    public v(NavigationView navigationView) {
        this.f124a = navigationView;
    }

    public final void b(View view) {
        NavigationView navigationView = this.f124a;
        if (view == navigationView) {
            V v9 = navigationView.f14110v;
            Objects.requireNonNull(v9);
            view.post(new u((Object) v9, 0));
        }
    }

    public final void c(View view) {
        NavigationView navigationView = this.f124a;
        if (view == navigationView) {
            V v9 = navigationView.f14110v;
            c cVar = (c) v9.f16482b;
            if (cVar != null) {
                cVar.c((View) v9.f16484d);
            }
            if (navigationView.f14106r && navigationView.f14105q != 0) {
                navigationView.f14105q = 0;
                navigationView.g(navigationView.getWidth(), navigationView.getHeight());
            }
        }
    }

    public final void a(float f9) {
    }
}
