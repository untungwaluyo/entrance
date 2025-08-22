package p;

import java.util.Locale;

public abstract class L {
    public static Locale a(String str) {
        return Locale.forLanguageTag(str);
    }
}
