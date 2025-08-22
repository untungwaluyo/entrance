package Q8;

import N8.a;
import O8.d;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

public final class n extends C0163g {
    public final void a(StringBuilder sb, d dVar, Locale locale) {
        DateTimeFieldType dateTimeFieldType = this.f4908a;
        if (dVar.j(dateTimeFieldType)) {
            try {
                s.b(sb, dVar.b(dateTimeFieldType));
            } catch (RuntimeException unused) {
                sb.append(65533);
            }
        } else {
            sb.append(65533);
        }
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        try {
            s.b(appendable, this.f4908a.b(aVar).c(j));
        } catch (RuntimeException unused) {
            appendable.append(65533);
        }
    }

    public final int c() {
        return this.f4909b;
    }
}
