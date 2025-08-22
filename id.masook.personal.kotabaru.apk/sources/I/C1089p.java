package i;

import R.f;
import android.content.res.Configuration;
import android.os.LocaleList;

/* renamed from: i.p  reason: case insensitive filesystem */
public abstract class C1089p {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList g5 = configuration.getLocales();
        LocaleList g9 = configuration2.getLocales();
        if (!g5.equals(g9)) {
            configuration3.setLocales(g9);
            configuration3.locale = configuration2.locale;
        }
    }

    public static f b(Configuration configuration) {
        return f.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(f fVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(fVar.f5012a.a()));
    }

    public static void d(Configuration configuration, f fVar) {
        configuration.setLocales(LocaleList.forLanguageTags(fVar.f5012a.a()));
    }
}
