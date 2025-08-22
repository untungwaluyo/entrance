package org.joda.time.field;

import N8.b;
import N8.d;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.LocalDate;

public final class UnsupportedDateTimeField extends b implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static HashMap f21589a = null;
    private static final long serialVersionUID = -1934618396111902255L;
    private final d iDurationField;
    private final DateTimeFieldType iType;

    public UnsupportedDateTimeField(DateTimeFieldType dateTimeFieldType, d dVar) {
        if (dateTimeFieldType == null || dVar == null) {
            throw new IllegalArgumentException();
        }
        this.iType = dateTimeFieldType;
        this.iDurationField = dVar;
    }

    public static synchronized UnsupportedDateTimeField L(DateTimeFieldType dateTimeFieldType, d dVar) {
        UnsupportedDateTimeField unsupportedDateTimeField;
        synchronized (UnsupportedDateTimeField.class) {
            try {
                HashMap hashMap = f21589a;
                unsupportedDateTimeField = null;
                if (hashMap == null) {
                    f21589a = new HashMap(7);
                } else {
                    UnsupportedDateTimeField unsupportedDateTimeField2 = (UnsupportedDateTimeField) hashMap.get(dateTimeFieldType);
                    if (unsupportedDateTimeField2 == null || unsupportedDateTimeField2.iDurationField == dVar) {
                        unsupportedDateTimeField = unsupportedDateTimeField2;
                    }
                }
                if (unsupportedDateTimeField == null) {
                    unsupportedDateTimeField = new UnsupportedDateTimeField(dateTimeFieldType, dVar);
                    f21589a.put(dateTimeFieldType, unsupportedDateTimeField);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return unsupportedDateTimeField;
    }

    private Object readResolve() {
        return L(this.iType, this.iDurationField);
    }

    public final boolean A() {
        return false;
    }

    public final boolean B() {
        return false;
    }

    public final long C(long j) {
        throw M();
    }

    public final long D(long j) {
        throw M();
    }

    public final long E(long j) {
        throw M();
    }

    public final long F(long j) {
        throw M();
    }

    public final long G(long j) {
        throw M();
    }

    public final long H(long j) {
        throw M();
    }

    public final long I(int i6, long j) {
        throw M();
    }

    public final long J(long j, String str, Locale locale) {
        throw M();
    }

    public final UnsupportedOperationException M() {
        return new UnsupportedOperationException(this.iType + " field is unsupported");
    }

    public final long a(int i6, long j) {
        return this.iDurationField.a(i6, j);
    }

    public final long b(long j, long j5) {
        return this.iDurationField.b(j, j5);
    }

    public final int c(long j) {
        throw M();
    }

    public final String d(int i6, Locale locale) {
        throw M();
    }

    public final String e(long j, Locale locale) {
        throw M();
    }

    public final String f(O8.d dVar, Locale locale) {
        throw M();
    }

    public final String g(int i6, Locale locale) {
        throw M();
    }

    public final String h(long j, Locale locale) {
        throw M();
    }

    public final String i(O8.d dVar, Locale locale) {
        throw M();
    }

    public final int j(long j, long j5) {
        return this.iDurationField.c(j, j5);
    }

    public final long k(long j, long j5) {
        return this.iDurationField.d(j, j5);
    }

    public final d l() {
        return this.iDurationField;
    }

    public final d m() {
        return null;
    }

    public final int n(Locale locale) {
        throw M();
    }

    public final int o() {
        throw M();
    }

    public final int p(long j) {
        throw M();
    }

    public final int q(LocalDate localDate) {
        throw M();
    }

    public final int r(LocalDate localDate, int[] iArr) {
        throw M();
    }

    public final int t() {
        throw M();
    }

    public final String toString() {
        return "UnsupportedDateTimeField";
    }

    public final int u(LocalDate localDate) {
        throw M();
    }

    public final int v(LocalDate localDate, int[] iArr) {
        throw M();
    }

    public final String w() {
        return this.iType.c();
    }

    public final d x() {
        return null;
    }

    public final DateTimeFieldType y() {
        return this.iType;
    }

    public final boolean z(long j) {
        throw M();
    }
}
