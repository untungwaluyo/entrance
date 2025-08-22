package p;

import android.transition.Transition;
import android.widget.PopupWindow;

/* renamed from: p.x0  reason: case insensitive filesystem */
public abstract class C1559x0 {
    public static void a(PopupWindow popupWindow, Transition transition) {
        popupWindow.setEnterTransition(transition);
    }

    public static void b(PopupWindow popupWindow, Transition transition) {
        popupWindow.setExitTransition(transition);
    }
}
