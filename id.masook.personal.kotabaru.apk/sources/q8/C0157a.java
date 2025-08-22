package Q8;

import N8.a;
import O8.c;
import O8.d;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDateTime;
import org.joda.time.chrono.ISOChronology;

/* renamed from: Q8.a  reason: case insensitive filesystem */
public final class C0157a {

    /* renamed from: a  reason: collision with root package name */
    public final x f4892a;

    /* renamed from: b  reason: collision with root package name */
    public final v f4893b;

    /* renamed from: c  reason: collision with root package name */
    public final Locale f4894c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f4895d;

    /* renamed from: e  reason: collision with root package name */
    public final a f4896e;

    /* renamed from: f  reason: collision with root package name */
    public final DateTimeZone f4897f;

    public C0157a(x xVar, v vVar) {
        this.f4892a = xVar;
        this.f4893b = vVar;
        this.f4894c = null;
        this.f4895d = false;
        this.f4896e = null;
        this.f4897f = null;
    }

    public final LocalDateTime a(String str) {
        v vVar = this.f4893b;
        if (vVar != null) {
            a K9 = f((a) null).K();
            q qVar = new q(K9, this.f4894c);
            int d9 = vVar.d(qVar, str, 0);
            if (d9 < 0) {
                d9 = ~d9;
            } else if (d9 >= str.length()) {
                long b9 = qVar.b(str);
                Integer num = qVar.f4938e;
                if (num != null) {
                    K9 = K9.L(DateTimeZone.d(num.intValue()));
                } else {
                    DateTimeZone dateTimeZone = qVar.f4937d;
                    if (dateTimeZone != null) {
                        K9 = K9.L(dateTimeZone);
                    }
                }
                return new LocalDateTime(b9, K9);
            }
            throw new IllegalArgumentException(s.c(d9, str));
        }
        throw new UnsupportedOperationException("Parsing not supported");
    }

    public final long b(String str) {
        v vVar = this.f4893b;
        if (vVar != null) {
            q qVar = new q(f(this.f4896e), this.f4894c);
            int d9 = vVar.d(qVar, str, 0);
            if (d9 < 0) {
                d9 = ~d9;
            } else if (d9 >= str.length()) {
                return qVar.b(str);
            }
            throw new IllegalArgumentException(s.c(d9, str.toString()));
        }
        throw new UnsupportedOperationException("Parsing not supported");
    }

    public final String c(c cVar) {
        long j;
        a aVar;
        x xVar = this.f4892a;
        if (xVar != null) {
            StringBuilder sb = new StringBuilder(xVar.c());
            try {
                AtomicReference atomicReference = N8.c.f4379a;
                if (cVar == null) {
                    j = System.currentTimeMillis();
                } else {
                    j = cVar.b();
                }
                if (cVar == null) {
                    aVar = ISOChronology.U();
                } else {
                    aVar = cVar.a();
                    if (aVar == null) {
                        aVar = ISOChronology.U();
                    }
                }
                e(sb, j, aVar);
            } catch (IOException unused) {
            }
            return sb.toString();
        }
        throw new UnsupportedOperationException("Printing not supported");
    }

    public final String d(d dVar) {
        x xVar = this.f4892a;
        if (xVar != null) {
            StringBuilder sb = new StringBuilder(xVar.c());
            if (xVar != null) {
                try {
                    xVar.a(sb, dVar, this.f4894c);
                } catch (IOException unused) {
                }
                return sb.toString();
            }
            throw new UnsupportedOperationException("Printing not supported");
        }
        throw new UnsupportedOperationException("Printing not supported");
    }

    public final void e(Appendable appendable, long j, a aVar) {
        long j5 = j;
        x xVar = this.f4892a;
        if (xVar != null) {
            a f9 = f(aVar);
            DateTimeZone n5 = f9.n();
            int l5 = n5.l(j5);
            long j9 = (long) l5;
            long j10 = j5 + j9;
            if ((j5 ^ j10) < 0 && (j9 ^ j5) >= 0) {
                n5 = DateTimeZone.f21387a;
                l5 = 0;
                j10 = j5;
            }
            x xVar2 = xVar;
            Appendable appendable2 = appendable;
            long j11 = j10;
            xVar2.b(appendable2, j11, f9.K(), l5, n5, this.f4894c);
            return;
        }
        throw new UnsupportedOperationException("Printing not supported");
    }

    public final a f(a aVar) {
        AtomicReference atomicReference = N8.c.f4379a;
        if (aVar == null) {
            aVar = ISOChronology.U();
        }
        a aVar2 = this.f4896e;
        if (aVar2 != null) {
            aVar = aVar2;
        }
        DateTimeZone dateTimeZone = this.f4897f;
        if (dateTimeZone != null) {
            return aVar.L(dateTimeZone);
        }
        return aVar;
    }

    public final C0157a g(a aVar) {
        if (this.f4896e == aVar) {
            return this;
        }
        return new C0157a(this.f4892a, this.f4893b, this.f4894c, this.f4895d, aVar, this.f4897f);
    }

    public final C0157a h() {
        DateTimeZone dateTimeZone = DateTimeZone.f21387a;
        if (this.f4897f == dateTimeZone) {
            return this;
        }
        return new C0157a(this.f4892a, this.f4893b, this.f4894c, false, this.f4896e, dateTimeZone);
    }

    public C0157a(x xVar, v vVar, Locale locale, boolean z9, a aVar, DateTimeZone dateTimeZone) {
        this.f4892a = xVar;
        this.f4893b = vVar;
        this.f4894c = locale;
        this.f4895d = z9;
        this.f4896e = aVar;
        this.f4897f = dateTimeZone;
    }
}
