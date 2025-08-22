package org.joda.time.chrono;

import N8.b;
import N8.d;
import java.util.Locale;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.Instant;
import org.joda.time.LocalDate;
import org.joda.time.field.a;

public class g extends a {

    /* renamed from: b  reason: collision with root package name */
    public final b f21548b;

    /* renamed from: c  reason: collision with root package name */
    public final b f21549c;

    /* renamed from: d  reason: collision with root package name */
    public final long f21550d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f21551e;

    /* renamed from: f  reason: collision with root package name */
    public d f21552f;

    /* renamed from: g  reason: collision with root package name */
    public d f21553g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ GJChronology f21554h;

    public g(GJChronology gJChronology, b bVar, b bVar2, long j) {
        this(gJChronology, bVar, bVar2, (d) null, j, false);
    }

    public final boolean A() {
        return false;
    }

    public final long D(long j) {
        long j5 = this.f21550d;
        if (j >= j5) {
            return this.f21549c.D(j);
        }
        long D9 = this.f21548b.D(j);
        if (D9 < j5 || D9 - this.f21554h.iGapDuration < j5) {
            return D9;
        }
        return N(D9);
    }

    public final long E(long j) {
        long j5 = this.f21550d;
        if (j < j5) {
            return this.f21548b.E(j);
        }
        long E9 = this.f21549c.E(j);
        if (E9 >= j5 || this.f21554h.iGapDuration + E9 >= j5) {
            return E9;
        }
        return M(E9);
    }

    public final long I(int i6, long j) {
        long j5;
        GJChronology gJChronology = this.f21554h;
        long j9 = this.f21550d;
        if (j >= j9) {
            b bVar = this.f21549c;
            j5 = bVar.I(i6, j);
            if (j5 < j9) {
                if (gJChronology.iGapDuration + j5 < j9) {
                    j5 = M(j5);
                }
                if (c(j5) != i6) {
                    throw new IllegalFieldValueException(bVar.y(), Integer.valueOf(i6), (Integer) null, (Integer) null);
                }
            }
        } else {
            b bVar2 = this.f21548b;
            j5 = bVar2.I(i6, j);
            if (j5 >= j9) {
                if (j5 - gJChronology.iGapDuration >= j9) {
                    j5 = N(j5);
                }
                if (c(j5) != i6) {
                    throw new IllegalFieldValueException(bVar2.y(), Integer.valueOf(i6), (Integer) null, (Integer) null);
                }
            }
        }
        return j5;
    }

    public final long J(long j, String str, Locale locale) {
        GJChronology gJChronology = this.f21554h;
        long j5 = this.f21550d;
        if (j >= j5) {
            long J9 = this.f21549c.J(j, str, locale);
            if (J9 >= j5 || gJChronology.iGapDuration + J9 >= j5) {
                return J9;
            }
            return M(J9);
        }
        long J10 = this.f21548b.J(j, str, locale);
        if (J10 < j5 || J10 - gJChronology.iGapDuration < j5) {
            return J10;
        }
        return N(J10);
    }

    public final long M(long j) {
        boolean z9 = this.f21551e;
        GJChronology gJChronology = this.f21554h;
        if (z9) {
            return gJChronology.Y(j);
        }
        return gJChronology.Z(j);
    }

    public final long N(long j) {
        boolean z9 = this.f21551e;
        GJChronology gJChronology = this.f21554h;
        if (z9) {
            return gJChronology.a0(j);
        }
        return gJChronology.b0(j);
    }

    public long a(int i6, long j) {
        return this.f21549c.a(i6, j);
    }

    public long b(long j, long j5) {
        return this.f21549c.b(j, j5);
    }

    public final int c(long j) {
        if (j >= this.f21550d) {
            return this.f21549c.c(j);
        }
        return this.f21548b.c(j);
    }

    public final String d(int i6, Locale locale) {
        return this.f21549c.d(i6, locale);
    }

    public final String e(long j, Locale locale) {
        if (j >= this.f21550d) {
            return this.f21549c.e(j, locale);
        }
        return this.f21548b.e(j, locale);
    }

    public final String g(int i6, Locale locale) {
        return this.f21549c.g(i6, locale);
    }

    public final String h(long j, Locale locale) {
        if (j >= this.f21550d) {
            return this.f21549c.h(j, locale);
        }
        return this.f21548b.h(j, locale);
    }

    public int j(long j, long j5) {
        return this.f21549c.j(j, j5);
    }

    public long k(long j, long j5) {
        return this.f21549c.k(j, j5);
    }

    public final d l() {
        return this.f21552f;
    }

    public final d m() {
        return this.f21549c.m();
    }

    public final int n(Locale locale) {
        return Math.max(this.f21548b.n(locale), this.f21549c.n(locale));
    }

    public final int o() {
        return this.f21549c.o();
    }

    public int p(long j) {
        long j5 = this.f21550d;
        if (j >= j5) {
            return this.f21549c.p(j);
        }
        b bVar = this.f21548b;
        int p5 = bVar.p(j);
        if (bVar.I(p5, j) >= j5) {
            return bVar.c(bVar.a(-1, j5));
        }
        return p5;
    }

    public final int q(LocalDate localDate) {
        Instant instant = GJChronology.f21496K;
        return p(GJChronology.X(DateTimeZone.f21387a, GJChronology.f21496K, 4).E(localDate, 0));
    }

    public final int r(LocalDate localDate, int[] iArr) {
        Instant instant = GJChronology.f21496K;
        GJChronology X2 = GJChronology.X(DateTimeZone.f21387a, GJChronology.f21496K, 4);
        long j = 0;
        for (int i6 = 0; i6 < 3; i6++) {
            b b9 = localDate.e(i6).b(X2);
            if (iArr[i6] <= b9.p(j)) {
                j = b9.I(iArr[i6], j);
            }
        }
        return p(j);
    }

    public final int t() {
        return this.f21548b.t();
    }

    public final int u(LocalDate localDate) {
        return this.f21548b.u(localDate);
    }

    public final int v(LocalDate localDate, int[] iArr) {
        return this.f21548b.v(localDate, iArr);
    }

    public final d x() {
        return this.f21553g;
    }

    public final boolean z(long j) {
        if (j >= this.f21550d) {
            return this.f21549c.z(j);
        }
        return this.f21548b.z(j);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(GJChronology gJChronology, b bVar, b bVar2, d dVar, long j, boolean z9) {
        super(bVar2.y());
        this.f21554h = gJChronology;
        this.f21548b = bVar;
        this.f21549c = bVar2;
        this.f21550d = j;
        this.f21551e = z9;
        this.f21552f = bVar2.l();
        if (dVar == null && (dVar = bVar2.x()) == null) {
            dVar = bVar.x();
        }
        this.f21553g = dVar;
    }
}
