package Q8;

import I2.C0083o;
import N8.a;
import O8.d;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

/* renamed from: Q8.h  reason: case insensitive filesystem */
public class C0164h extends C0163g {

    /* renamed from: d  reason: collision with root package name */
    public final int f4911d;

    public C0164h(DateTimeFieldType dateTimeFieldType, int i6, boolean z9, int i9) {
        super(dateTimeFieldType, i6, z9);
        this.f4911d = i9;
    }

    public final void a(StringBuilder sb, d dVar, Locale locale) {
        DateTimeFieldType dateTimeFieldType = this.f4908a;
        boolean j = dVar.j(dateTimeFieldType);
        int i6 = this.f4911d;
        if (j) {
            try {
                s.a(sb, dVar.b(dateTimeFieldType), i6);
            } catch (RuntimeException unused) {
                C0083o.n(sb, i6);
            }
        } else {
            C0083o.n(sb, i6);
        }
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        int i9 = this.f4911d;
        try {
            s.a(appendable, this.f4908a.b(aVar).c(j), i9);
        } catch (RuntimeException unused) {
            C0083o.n(appendable, i9);
        }
    }

    public final int c() {
        return this.f4909b;
    }
}
