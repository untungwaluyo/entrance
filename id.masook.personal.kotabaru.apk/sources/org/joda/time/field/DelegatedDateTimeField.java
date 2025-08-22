package org.joda.time.field;

import N8.b;
import N8.d;
import java.io.Serializable;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.LocalDate;

public class DelegatedDateTimeField extends b implements Serializable {
    private static final long serialVersionUID = -4730164440214502503L;
    private final b iField;
    private final d iRangeDurationField;
    private final DateTimeFieldType iType;

    public DelegatedDateTimeField(b bVar, d dVar, DateTimeFieldType dateTimeFieldType) {
        if (bVar != null) {
            this.iField = bVar;
            this.iRangeDurationField = dVar;
            this.iType = dateTimeFieldType == null ? bVar.y() : dateTimeFieldType;
            return;
        }
        throw new IllegalArgumentException("The field must not be null");
    }

    public final boolean A() {
        return this.iField.A();
    }

    public final boolean B() {
        return this.iField.B();
    }

    public final long C(long j) {
        return this.iField.C(j);
    }

    public final long D(long j) {
        return this.iField.D(j);
    }

    public final long E(long j) {
        return this.iField.E(j);
    }

    public final long F(long j) {
        return this.iField.F(j);
    }

    public final long G(long j) {
        return this.iField.G(j);
    }

    public final long H(long j) {
        return this.iField.H(j);
    }

    public long I(int i6, long j) {
        return this.iField.I(i6, j);
    }

    public final long J(long j, String str, Locale locale) {
        return this.iField.J(j, str, locale);
    }

    public final long a(int i6, long j) {
        return this.iField.a(i6, j);
    }

    public final long b(long j, long j5) {
        return this.iField.b(j, j5);
    }

    public int c(long j) {
        return this.iField.c(j);
    }

    public final String d(int i6, Locale locale) {
        return this.iField.d(i6, locale);
    }

    public final String e(long j, Locale locale) {
        return this.iField.e(j, locale);
    }

    public final String f(O8.d dVar, Locale locale) {
        return this.iField.f(dVar, locale);
    }

    public final String g(int i6, Locale locale) {
        return this.iField.g(i6, locale);
    }

    public final String h(long j, Locale locale) {
        return this.iField.h(j, locale);
    }

    public final String i(O8.d dVar, Locale locale) {
        return this.iField.i(dVar, locale);
    }

    public final int j(long j, long j5) {
        return this.iField.j(j, j5);
    }

    public final long k(long j, long j5) {
        return this.iField.k(j, j5);
    }

    public final d l() {
        return this.iField.l();
    }

    public final d m() {
        return this.iField.m();
    }

    public final int n(Locale locale) {
        return this.iField.n(locale);
    }

    public final int o() {
        return this.iField.o();
    }

    public final int p(long j) {
        return this.iField.p(j);
    }

    public final int q(LocalDate localDate) {
        return this.iField.q(localDate);
    }

    public final int r(LocalDate localDate, int[] iArr) {
        return this.iField.r(localDate, iArr);
    }

    public int t() {
        return this.iField.t();
    }

    public final String toString() {
        return "DateTimeField[" + this.iType.c() + ']';
    }

    public final int u(LocalDate localDate) {
        return this.iField.u(localDate);
    }

    public final int v(LocalDate localDate, int[] iArr) {
        return this.iField.v(localDate, iArr);
    }

    public final String w() {
        return this.iType.c();
    }

    public final d x() {
        d dVar = this.iRangeDurationField;
        if (dVar != null) {
            return dVar;
        }
        return this.iField.x();
    }

    public final DateTimeFieldType y() {
        return this.iType;
    }

    public final boolean z(long j) {
        return this.iField.z(j);
    }
}
