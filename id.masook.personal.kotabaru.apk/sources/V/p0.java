package V;

import android.view.WindowInsets;

public abstract class p0 {
    public static int a(int i6) {
        int w7;
        int i9 = 0;
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((i6 & i10) != 0) {
                if (i10 == 1) {
                    w7 = WindowInsets.Type.statusBars();
                } else if (i10 == 2) {
                    w7 = WindowInsets.Type.navigationBars();
                } else if (i10 == 4) {
                    w7 = WindowInsets.Type.captionBar();
                } else if (i10 == 8) {
                    w7 = WindowInsets.Type.ime();
                } else if (i10 == 16) {
                    w7 = WindowInsets.Type.systemGestures();
                } else if (i10 == 32) {
                    w7 = WindowInsets.Type.mandatorySystemGestures();
                } else if (i10 == 64) {
                    w7 = WindowInsets.Type.tappableElement();
                } else if (i10 == 128) {
                    w7 = WindowInsets.Type.displayCutout();
                } else if (i10 == 512) {
                    w7 = WindowInsets.Type.systemOverlays();
                }
                i9 |= w7;
            }
        }
        return i9;
    }
}
