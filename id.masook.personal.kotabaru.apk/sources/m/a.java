package M;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.graphics.BlendMode;
import android.graphics.Insets;
import androidx.work.impl.foreground.SystemForegroundService;
import c1.G;
import q1.C1603a;
import z.e;

public abstract class a {
    public static Object a(int i6) {
        switch (e.d(i6)) {
            case 0:
                return BlendMode.CLEAR;
            case 1:
                return BlendMode.SRC;
            case 2:
                return BlendMode.DST;
            case 3:
                return BlendMode.SRC_OVER;
            case 4:
                return BlendMode.DST_OVER;
            case 5:
                return BlendMode.SRC_IN;
            case 6:
                return BlendMode.DST_IN;
            case 7:
                return BlendMode.SRC_OUT;
            case 8:
                return BlendMode.DST_OUT;
            case 9:
                return BlendMode.SRC_ATOP;
            case 10:
                return BlendMode.DST_ATOP;
            case 11:
                return BlendMode.XOR;
            case 12:
                return BlendMode.PLUS;
            case 13:
                return BlendMode.MODULATE;
            case 14:
                return BlendMode.SCREEN;
            case 15:
                return BlendMode.OVERLAY;
            case 16:
                return BlendMode.DARKEN;
            case 17:
                return BlendMode.LIGHTEN;
            case 18:
                return BlendMode.COLOR_DODGE;
            case 19:
                return BlendMode.COLOR_BURN;
            case 20:
                return BlendMode.HARD_LIGHT;
            case 21:
                return BlendMode.SOFT_LIGHT;
            case 22:
                return BlendMode.DIFFERENCE;
            case 23:
                return BlendMode.EXCLUSION;
            case 24:
                return BlendMode.MULTIPLY;
            case 25:
                return BlendMode.HUE;
            case 26:
                return BlendMode.SATURATION;
            case 27:
                return BlendMode.COLOR;
            case 28:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }

    public static Insets b(int i6, int i9, int i10, int i11) {
        return Insets.of(i6, i9, i10, i11);
    }

    public static void c(C1603a aVar, Object obj) {
        aVar.setBlendMode((BlendMode) obj);
    }

    public static void d(SystemForegroundService systemForegroundService, int i6, Notification notification, int i9) {
        systemForegroundService.startForeground(i6, notification, i9);
    }

    public static void e(SystemForegroundService systemForegroundService, int i6, Notification notification, int i9) {
        try {
            systemForegroundService.startForeground(i6, notification, i9);
        } catch (ForegroundServiceStartNotAllowedException unused) {
            G b9 = G.b();
            int i10 = SystemForegroundService.f7972e;
            b9.getClass();
        } catch (SecurityException unused2) {
            G b10 = G.b();
            int i11 = SystemForegroundService.f7972e;
            b10.getClass();
        }
    }
}
