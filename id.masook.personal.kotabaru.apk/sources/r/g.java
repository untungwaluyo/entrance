package R;

import A1.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

public final class g implements h {

    /* renamed from: c  reason: collision with root package name */
    public static final Locale[] f5013c = new Locale[0];

    /* renamed from: a  reason: collision with root package name */
    public final Locale[] f5014a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5015b;

    static {
        new Locale("en", "XA");
        new Locale("ar", "XB");
        String[] split = "en-Latn".split("-", -1);
        if (split.length > 2) {
            new Locale(split[0], split[1], split[2]);
        } else if (split.length > 1) {
            new Locale(split[0], split[1]);
        } else if (split.length == 1) {
            new Locale(split[0]);
        } else {
            throw new IllegalArgumentException("Can not parse language tag: [en-Latn]");
        }
    }

    public g(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f5014a = f5013c;
            this.f5015b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        while (i6 < localeArr.length) {
            Locale locale = localeArr[i6];
            if (locale != null) {
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    sb.append(locale2.getLanguage());
                    String country = locale2.getCountry();
                    if (country != null && !country.isEmpty()) {
                        sb.append('-');
                        sb.append(locale2.getCountry());
                    }
                    if (i6 < localeArr.length - 1) {
                        sb.append(',');
                    }
                    hashSet.add(locale2);
                }
                i6++;
            } else {
                throw new NullPointerException(c.g(i6, "list[", "] is null"));
            }
        }
        this.f5014a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f5015b = sb.toString();
    }

    public final String a() {
        return this.f5015b;
    }

    public final Object b() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        Locale[] localeArr = ((g) obj).f5014a;
        Locale[] localeArr2 = this.f5014a;
        if (localeArr2.length != localeArr.length) {
            return false;
        }
        for (int i6 = 0; i6 < localeArr2.length; i6++) {
            if (!localeArr2[i6].equals(localeArr[i6])) {
                return false;
            }
        }
        return true;
    }

    public final Locale get(int i6) {
        if (i6 >= 0) {
            Locale[] localeArr = this.f5014a;
            if (i6 < localeArr.length) {
                return localeArr[i6];
            }
        }
        return null;
    }

    public final int hashCode() {
        int i6 = 1;
        for (Locale hashCode : this.f5014a) {
            i6 = (i6 * 31) + hashCode.hashCode();
        }
        return i6;
    }

    public final boolean isEmpty() {
        if (this.f5014a.length == 0) {
            return true;
        }
        return false;
    }

    public final int size() {
        return this.f5014a.length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int i6 = 0;
        while (true) {
            Locale[] localeArr = this.f5014a;
            if (i6 < localeArr.length) {
                sb.append(localeArr[i6]);
                if (i6 < localeArr.length - 1) {
                    sb.append(',');
                }
                i6++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
