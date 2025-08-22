package N;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;

public final class c extends RoundedBitmapDrawable {
    public final void a(int i6, int i9, int i10, Rect rect, Rect rect2) {
        Gravity.apply(i6, i9, i10, rect, rect2, 0);
    }

    public final void getOutline(Outline outline) {
        b();
        outline.setRoundRect(this.f7236g, 0.0f);
    }
}
