package F3;

import android.view.View;
import com.google.android.material.navigation.NavigationView;

public final class z extends v {
    public z(NavigationView navigationView) {
        d(navigationView);
    }

    private void d(View view) {
        view.setOutlineProvider(new x(this, 1));
    }

    public final void a(NavigationView navigationView) {
        navigationView.setClipToOutline(!this.f1284a);
        if (this.f1284a) {
            navigationView.invalidate();
        } else {
            navigationView.invalidateOutline();
        }
    }

    public final boolean b() {
        return this.f1284a;
    }
}
