package i;

import android.os.PowerManager;
import java.util.Locale;

/* renamed from: i.o  reason: case insensitive filesystem */
public abstract class C1088o {
    public static boolean a(PowerManager powerManager) {
        return powerManager.isPowerSaveMode();
    }

    public static String b(Locale locale) {
        return locale.toLanguageTag();
    }
}
