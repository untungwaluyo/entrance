package V;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;
import java.util.Objects;

public class i0 extends h0 {
    public i0(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
        super(windowInsetsCompat, windowInsets);
    }

    public WindowInsetsCompat a() {
        return WindowInsetsCompat.r(this.f5854c.consumeDisplayCutout());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        if (!Objects.equals(this.f5854c, i0Var.f5854c) || !Objects.equals(this.f5858g, i0Var.f5858g) || !g0.z(this.f5859h, i0Var.f5859h)) {
            return false;
        }
        return true;
    }

    public C0198h f() {
        DisplayCutout h5 = this.f5854c.getDisplayCutout();
        if (h5 == null) {
            return null;
        }
        return new C0198h(h5);
    }

    public int hashCode() {
        return this.f5854c.hashCode();
    }

    public i0(WindowInsetsCompat windowInsetsCompat, i0 i0Var) {
        super(windowInsetsCompat, (h0) i0Var);
    }
}
