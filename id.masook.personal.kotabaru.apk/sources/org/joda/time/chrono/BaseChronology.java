package org.joda.time.chrono;

import N8.a;
import N8.b;
import N8.d;
import java.io.Serializable;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;
import org.joda.time.field.UnsupportedDateTimeField;
import org.joda.time.field.UnsupportedDurationField;

public abstract class BaseChronology extends a implements Serializable {
    private static final long serialVersionUID = -7310865996721419676L;

    public d A() {
        return UnsupportedDurationField.j(DurationFieldType.f21406e);
    }

    public b B() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21382t, D());
    }

    public b C() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21383u, D());
    }

    public d D() {
        return UnsupportedDurationField.j(DurationFieldType.f21411k);
    }

    public final long E(O8.d dVar, long j) {
        int k2 = dVar.k();
        for (int i6 = 0; i6 < k2; i6++) {
            j = dVar.e(i6).b(this).I(dVar.f(i6), j);
        }
        return j;
    }

    public b F() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21373k, G());
    }

    public d G() {
        return UnsupportedDurationField.j(DurationFieldType.f21407f);
    }

    public b H() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.j, J());
    }

    public b I() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21372i, J());
    }

    public d J() {
        return UnsupportedDurationField.j(DurationFieldType.f21404c);
    }

    public b M() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21368e, P());
    }

    public b N() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21367d, P());
    }

    public b O() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21365b, P());
    }

    public d P() {
        return UnsupportedDurationField.j(DurationFieldType.f21405d);
    }

    public d a() {
        return UnsupportedDurationField.j(DurationFieldType.f21403b);
    }

    public b b() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21366c, a());
    }

    public b c() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21378p, s());
    }

    public b d() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21377o, s());
    }

    public b e() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21371h, h());
    }

    public b f() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21374l, h());
    }

    public b g() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21369f, h());
    }

    public d h() {
        return UnsupportedDurationField.j(DurationFieldType.f21408g);
    }

    public b i() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21364a, j());
    }

    public d j() {
        return UnsupportedDurationField.j(DurationFieldType.f21402a);
    }

    public long k(int i6) {
        return v().I(0, C().I(0, x().I(0, q().I(0, e().I(i6, z().I(1, M().I(1, 0)))))));
    }

    public long l(int i6, int i9, int i10, int i11) {
        return u().I(i11, e().I(i10, z().I(i9, M().I(i6, 0))));
    }

    public long m(long j) {
        return v().I(0, C().I(0, x().I(0, q().I(0, j))));
    }

    public b o() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21375m, p());
    }

    public d p() {
        return UnsupportedDurationField.j(DurationFieldType.f21409h);
    }

    public b q() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21379q, s());
    }

    public b r() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21376n, s());
    }

    public d s() {
        return UnsupportedDurationField.j(DurationFieldType.f21410i);
    }

    public d t() {
        return UnsupportedDurationField.j(DurationFieldType.f21412l);
    }

    public b u() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21384v, t());
    }

    public b v() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21385w, t());
    }

    public b w() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21380r, y());
    }

    public b x() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21381s, y());
    }

    public d y() {
        return UnsupportedDurationField.j(DurationFieldType.j);
    }

    public b z() {
        return UnsupportedDateTimeField.L(DateTimeFieldType.f21370g, A());
    }
}
