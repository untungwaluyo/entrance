package l0;

import android.view.View;
import android.view.WindowInsets;
import androidx.drawerlayout.widget.DrawerLayout;

/* renamed from: l0.a  reason: case insensitive filesystem */
public final class C1382a implements View.OnApplyWindowInsetsListener {
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        boolean z9;
        DrawerLayout drawerLayout = (DrawerLayout) view;
        boolean z10 = false;
        if (windowInsets.getSystemWindowInsetTop() > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        drawerLayout.x = windowInsets;
        drawerLayout.f7538y = z9;
        if (!z9 && drawerLayout.getBackground() == null) {
            z10 = true;
        }
        drawerLayout.setWillNotDraw(z10);
        drawerLayout.requestLayout();
        return windowInsets.consumeSystemWindowInsets();
    }
}
