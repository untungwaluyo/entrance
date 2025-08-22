package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import java.util.Locale;
import java.util.StringTokenizer;

public class U extends B {
    public final Object b(C0263a aVar) {
        String str;
        String str2;
        String str3 = null;
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(aVar.x0(), "_");
        if (stringTokenizer.hasMoreElements()) {
            str = stringTokenizer.nextToken();
        } else {
            str = null;
        }
        if (stringTokenizer.hasMoreElements()) {
            str2 = stringTokenizer.nextToken();
        } else {
            str2 = null;
        }
        if (stringTokenizer.hasMoreElements()) {
            str3 = stringTokenizer.nextToken();
        }
        if (str2 == null && str3 == null) {
            return new Locale(str);
        }
        if (str3 == null) {
            return new Locale(str, str2);
        }
        return new Locale(str, str2, str3);
    }

    public final void c(b bVar, Object obj) {
        String str;
        Locale locale = (Locale) obj;
        if (locale == null) {
            str = null;
        } else {
            str = locale.toString();
        }
        bVar.t0(str);
    }
}
