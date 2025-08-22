package i;

import android.app.LocaleManager;
import android.os.LocaleList;

/* renamed from: i.k  reason: case insensitive filesystem */
public abstract class C1084k {
    public static LocaleList a(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    public static void b(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }
}
