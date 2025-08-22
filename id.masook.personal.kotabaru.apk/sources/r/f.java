package R;

import K.b;
import android.os.Build;
import java.util.Locale;

public final class f {

    /* renamed from: b  reason: collision with root package name */
    public static final f f5011b = a(new Locale[0]);

    /* renamed from: a  reason: collision with root package name */
    public final h f5012a;

    public f(h hVar) {
        this.f5012a = hVar;
    }

    public static f a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new f(new i(b.b(localeArr)));
        }
        return new f(new g(localeArr));
    }

    public static f b(String str) {
        if (str == null || str.isEmpty()) {
            return f5011b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i6 = 0; i6 < length; i6++) {
            String str2 = split[i6];
            int i9 = e.f5010a;
            localeArr[i6] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            if (this.f5012a.equals(((f) obj).f5012a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5012a.hashCode();
    }

    public final String toString() {
        return this.f5012a.toString();
    }
}
