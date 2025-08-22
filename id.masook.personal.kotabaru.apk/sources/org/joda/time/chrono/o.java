package org.joda.time.chrono;

import N8.b;
import N8.d;
import java.util.Locale;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.IllegalInstantException;
import org.joda.time.LocalDate;
import org.joda.time.field.a;

public final class o extends a {

    /* renamed from: b  reason: collision with root package name */
    public final b f21580b;

    /* renamed from: c  reason: collision with root package name */
    public final DateTimeZone f21581c;

    /* renamed from: d  reason: collision with root package name */
    public final d f21582d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f21583e;

    /* renamed from: f  reason: collision with root package name */
    public final d f21584f;

    /* renamed from: g  reason: collision with root package name */
    public final d f21585g;

    public o(b bVar, DateTimeZone dateTimeZone, d dVar, d dVar2, d dVar3) {
        super(bVar.y());
        boolean z9;
        if (bVar.B()) {
            this.f21580b = bVar;
            this.f21581c = dateTimeZone;
            this.f21582d = dVar;
            if (dVar == null || dVar.f() >= 43200000) {
                z9 = false;
            } else {
                z9 = true;
            }
            this.f21583e = z9;
            this.f21584f = dVar2;
            this.f21585g = dVar3;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final boolean A() {
        return this.f21580b.A();
    }

    public final long C(long j) {
        return this.f21580b.C(this.f21581c.b(j));
    }

    public final long D(long j) {
        boolean z9 = this.f21583e;
        b bVar = this.f21580b;
        if (z9) {
            long M8 = (long) M(j);
            return bVar.D(j + M8) - M8;
        }
        DateTimeZone dateTimeZone = this.f21581c;
        return dateTimeZone.a(bVar.D(dateTimeZone.b(j)), j);
    }

    public final long E(long j) {
        boolean z9 = this.f21583e;
        b bVar = this.f21580b;
        if (z9) {
            long M8 = (long) M(j);
            return bVar.E(j + M8) - M8;
        }
        DateTimeZone dateTimeZone = this.f21581c;
        return dateTimeZone.a(bVar.E(dateTimeZone.b(j)), j);
    }

    public final long I(int i6, long j) {
        DateTimeZone dateTimeZone = this.f21581c;
        long b9 = dateTimeZone.b(j);
        b bVar = this.f21580b;
        long I5 = bVar.I(i6, b9);
        long a3 = dateTimeZone.a(I5, j);
        if (c(a3) == i6) {
            return a3;
        }
        IllegalInstantException illegalInstantException = new IllegalInstantException(I5, dateTimeZone.g());
        IllegalFieldValueException illegalFieldValueException = new IllegalFieldValueException(bVar.y(), Integer.valueOf(i6), illegalInstantException.getMessage());
        illegalFieldValueException.initCause(illegalInstantException);
        throw illegalFieldValueException;
    }

    public final long J(long j, String str, Locale locale) {
        DateTimeZone dateTimeZone = this.f21581c;
        return dateTimeZone.a(this.f21580b.J(dateTimeZone.b(j), str, locale), j);
    }

    public final int M(long j) {
        int l5 = this.f21581c.l(j);
        long j5 = (long) l5;
        if (((j + j5) ^ j) >= 0 || (j ^ j5) < 0) {
            return l5;
        }
        throw new ArithmeticException("Adding time zone offset caused overflow");
    }

    public final long a(int i6, long j) {
        boolean z9 = this.f21583e;
        b bVar = this.f21580b;
        if (z9) {
            long M8 = (long) M(j);
            return bVar.a(i6, j + M8) - M8;
        }
        DateTimeZone dateTimeZone = this.f21581c;
        return dateTimeZone.a(bVar.a(i6, dateTimeZone.b(j)), j);
    }

    public final long b(long j, long j5) {
        boolean z9 = this.f21583e;
        b bVar = this.f21580b;
        if (z9) {
            long M8 = (long) M(j);
            return bVar.b(j + M8, j5) - M8;
        }
        DateTimeZone dateTimeZone = this.f21581c;
        return dateTimeZone.a(bVar.b(dateTimeZone.b(j), j5), j);
    }

    public final int c(long j) {
        return this.f21580b.c(this.f21581c.b(j));
    }

    public final String d(int i6, Locale locale) {
        return this.f21580b.d(i6, locale);
    }

    public final String e(long j, Locale locale) {
        return this.f21580b.e(this.f21581c.b(j), locale);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!this.f21580b.equals(oVar.f21580b) || !this.f21581c.equals(oVar.f21581c) || !this.f21582d.equals(oVar.f21582d) || !this.f21584f.equals(oVar.f21584f)) {
            return false;
        }
        return true;
    }

    public final String g(int i6, Locale locale) {
        return this.f21580b.g(i6, locale);
    }

    public final String h(long j, Locale locale) {
        return this.f21580b.h(this.f21581c.b(j), locale);
    }

    public final int hashCode() {
        return this.f21580b.hashCode() ^ this.f21581c.hashCode();
    }

    public final int j(long j, long j5) {
        int i6;
        int M8 = M(j5);
        if (this.f21583e) {
            i6 = M8;
        } else {
            i6 = M(j);
        }
        long j9 = j5 + ((long) M8);
        return this.f21580b.j(j + ((long) i6), j9);
    }

    public final long k(long j, long j5) {
        int i6;
        int M8 = M(j5);
        if (this.f21583e) {
            i6 = M8;
        } else {
            i6 = M(j);
        }
        long j9 = j5 + ((long) M8);
        return this.f21580b.k(j + ((long) i6), j9);
    }

    public final d l() {
        return this.f21582d;
    }

    public final d m() {
        return this.f21585g;
    }

    public final int n(Locale locale) {
        return this.f21580b.n(locale);
    }

    public final int o() {
        return this.f21580b.o();
    }

    public final int p(long j) {
        return this.f21580b.p(this.f21581c.b(j));
    }

    public final int q(LocalDate localDate) {
        return this.f21580b.q(localDate);
    }

    public final int r(LocalDate localDate, int[] iArr) {
        return this.f21580b.r(localDate, iArr);
    }

    public final int t() {
        return this.f21580b.t();
    }

    public final int u(LocalDate localDate) {
        return this.f21580b.u(localDate);
    }

    public final int v(LocalDate localDate, int[] iArr) {
        return this.f21580b.v(localDate, iArr);
    }

    public final d x() {
        return this.f21584f;
    }

    public final boolean z(long j) {
        return this.f21580b.z(this.f21581c.b(j));
    }
}
