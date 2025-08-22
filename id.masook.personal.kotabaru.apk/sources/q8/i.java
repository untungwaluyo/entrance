package Q8;

import I2.C0083o;
import N8.a;
import O8.d;
import java.util.Locale;
import org.joda.time.DateTimeZone;

public final class i implements x, v {

    /* renamed from: a  reason: collision with root package name */
    public final String f4912a;

    public i(String str) {
        this.f4912a = str;
    }

    public final void a(StringBuilder sb, d dVar, Locale locale) {
        sb.append(this.f4912a);
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        appendable.append(this.f4912a);
    }

    public final int c() {
        return this.f4912a.length();
    }

    public final int d(q qVar, String str, int i6) {
        String str2 = this.f4912a;
        if (C0083o.p(i6, str, str2)) {
            return str2.length() + i6;
        }
        return ~i6;
    }

    public final int e() {
        return this.f4912a.length();
    }
}
