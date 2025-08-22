package org.joda.time.field;

import N8.b;
import O8.d;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.LocalDate;

public abstract class a extends b {

    /* renamed from: a  reason: collision with root package name */
    public final DateTimeFieldType f21591a;

    public a(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            this.f21591a = dateTimeFieldType;
            return;
        }
        throw new IllegalArgumentException("The type must not be null");
    }

    public final boolean B() {
        return true;
    }

    public long C(long j) {
        return j - E(j);
    }

    public long D(long j) {
        long E9 = E(j);
        if (E9 != j) {
            return a(1, E9);
        }
        return j;
    }

    public long F(long j) {
        long E9 = E(j);
        long D9 = D(j);
        if (D9 - j <= j - E9) {
            return D9;
        }
        return E9;
    }

    public long G(long j) {
        long E9 = E(j);
        long D9 = D(j);
        long j5 = j - E9;
        long j9 = D9 - j;
        if (j5 < j9) {
            return E9;
        }
        if (j9 >= j5 && (c(D9) & 1) != 0) {
            return E9;
        }
        return D9;
    }

    public long H(long j) {
        long E9 = E(j);
        long D9 = D(j);
        if (j - E9 <= D9 - j) {
            return E9;
        }
        return D9;
    }

    public long J(long j, String str, Locale locale) {
        return I(L(str, locale), j);
    }

    public int L(String str, Locale locale) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new IllegalFieldValueException(this.f21591a, str);
        }
    }

    public long a(int i6, long j) {
        return l().a(i6, j);
    }

    public long b(long j, long j5) {
        return l().b(j, j5);
    }

    public String d(int i6, Locale locale) {
        return g(i6, locale);
    }

    public String e(long j, Locale locale) {
        return d(c(j), locale);
    }

    public final String f(d dVar, Locale locale) {
        return d(dVar.b(this.f21591a), locale);
    }

    public String g(int i6, Locale locale) {
        return Integer.toString(i6);
    }

    public String h(long j, Locale locale) {
        return g(c(j), locale);
    }

    public final String i(d dVar, Locale locale) {
        return g(dVar.b(this.f21591a), locale);
    }

    public int j(long j, long j5) {
        return l().c(j, j5);
    }

    public long k(long j, long j5) {
        return l().d(j, j5);
    }

    public N8.d m() {
        return null;
    }

    public int n(Locale locale) {
        int o5 = o();
        if (o5 >= 0) {
            if (o5 < 10) {
                return 1;
            }
            if (o5 < 100) {
                return 2;
            }
            if (o5 < 1000) {
                return 3;
            }
        }
        return Integer.toString(o5).length();
    }

    public int p(long j) {
        return o();
    }

    public int q(LocalDate localDate) {
        return o();
    }

    public int r(LocalDate localDate, int[] iArr) {
        return q(localDate);
    }

    public final String toString() {
        return "DateTimeField[" + this.f21591a.c() + ']';
    }

    public int u(LocalDate localDate) {
        return t();
    }

    public int v(LocalDate localDate, int[] iArr) {
        return u(localDate);
    }

    public final String w() {
        return this.f21591a.c();
    }

    public final DateTimeFieldType y() {
        return this.f21591a;
    }

    public boolean z(long j) {
        return false;
    }
}
