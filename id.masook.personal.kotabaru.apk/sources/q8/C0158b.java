package Q8;

import N8.a;
import O8.d;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* renamed from: Q8.b  reason: case insensitive filesystem */
public final class C0158b implements x, v {

    /* renamed from: a  reason: collision with root package name */
    public final char f4898a;

    public C0158b(char c9) {
        this.f4898a = c9;
    }

    public final void a(StringBuilder sb, d dVar, Locale locale) {
        sb.append(this.f4898a);
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        appendable.append(this.f4898a);
    }

    public final int c() {
        return 1;
    }

    public final int d(q qVar, String str, int i6) {
        char upperCase;
        char upperCase2;
        if (i6 >= str.length()) {
            return ~i6;
        }
        char charAt = str.charAt(i6);
        char c9 = this.f4898a;
        if (charAt == c9 || (upperCase = Character.toUpperCase(charAt)) == (upperCase2 = Character.toUpperCase(c9)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) {
            return i6 + 1;
        }
        return ~i6;
    }

    public final int e() {
        return 1;
    }
}
