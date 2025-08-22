package X0;

import android.view.ViewGroup;

public abstract class w {
    public static int a(ViewGroup viewGroup, int i6) {
        return viewGroup.getChildDrawingOrder(i6);
    }

    public static void b(ViewGroup viewGroup, boolean z9) {
        viewGroup.suppressLayout(z9);
    }
}
