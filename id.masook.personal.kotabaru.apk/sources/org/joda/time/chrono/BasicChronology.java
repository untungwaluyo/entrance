package org.joda.time.chrono;

import N8.a;
import N8.d;
import com.google.android.gms.internal.measurement.J1;
import java.io.Serializable;
import kotlin.jvm.internal.j;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.MillisDurationField;
import org.joda.time.field.PreciseDurationField;
import org.joda.time.field.b;
import org.joda.time.field.c;
import org.joda.time.field.e;
import org.joda.time.field.f;
import org.joda.time.field.h;
import org.joda.time.field.i;

abstract class BasicChronology extends AssembledChronology {

    /* renamed from: L  reason: collision with root package name */
    public static final MillisDurationField f21472L;

    /* renamed from: M  reason: collision with root package name */
    public static final PreciseDurationField f21473M;

    /* renamed from: N  reason: collision with root package name */
    public static final PreciseDurationField f21474N;

    /* renamed from: O  reason: collision with root package name */
    public static final PreciseDurationField f21475O;

    /* renamed from: P  reason: collision with root package name */
    public static final PreciseDurationField f21476P;
    public static final PreciseDurationField Q;

    /* renamed from: R  reason: collision with root package name */
    public static final PreciseDurationField f21477R = new PreciseDurationField(DurationFieldType.f21407f, 604800000);

    /* renamed from: S  reason: collision with root package name */
    public static final f f21478S;

    /* renamed from: T  reason: collision with root package name */
    public static final f f21479T;

    /* renamed from: U  reason: collision with root package name */
    public static final f f21480U;

    /* renamed from: V  reason: collision with root package name */
    public static final f f21481V;

    /* renamed from: W  reason: collision with root package name */
    public static final f f21482W;

    /* renamed from: X  reason: collision with root package name */
    public static final f f21483X;

    /* renamed from: Y  reason: collision with root package name */
    public static final f f21484Y;

    /* renamed from: Z  reason: collision with root package name */
    public static final f f21485Z;

    /* renamed from: p0  reason: collision with root package name */
    public static final i f21486p0;

    /* renamed from: q0  reason: collision with root package name */
    public static final i f21487q0;

    /* renamed from: r0  reason: collision with root package name */
    public static final b f21488r0 = new f(DateTimeFieldType.f21375m, f21476P, Q);
    private static final long serialVersionUID = 8283225332206808863L;

    /* renamed from: K  reason: collision with root package name */
    public final transient c[] f21489K = new c[1024];
    private final int iMinDaysInFirstWeek;

    /* JADX WARNING: type inference failed for: r2v3, types: [org.joda.time.field.b, org.joda.time.field.i] */
    /* JADX WARNING: type inference failed for: r0v6, types: [org.joda.time.field.b, org.joda.time.field.i] */
    /* JADX WARNING: type inference failed for: r0v7, types: [org.joda.time.chrono.b, org.joda.time.field.f] */
    static {
        MillisDurationField millisDurationField = MillisDurationField.f21586a;
        f21472L = millisDurationField;
        PreciseDurationField preciseDurationField = new PreciseDurationField(DurationFieldType.f21411k, 1000);
        f21473M = preciseDurationField;
        PreciseDurationField preciseDurationField2 = new PreciseDurationField(DurationFieldType.j, 60000);
        f21474N = preciseDurationField2;
        PreciseDurationField preciseDurationField3 = new PreciseDurationField(DurationFieldType.f21410i, 3600000);
        f21475O = preciseDurationField3;
        PreciseDurationField preciseDurationField4 = new PreciseDurationField(DurationFieldType.f21409h, 43200000);
        f21476P = preciseDurationField4;
        PreciseDurationField preciseDurationField5 = new PreciseDurationField(DurationFieldType.f21408g, 86400000);
        Q = preciseDurationField5;
        f21478S = new f(DateTimeFieldType.f21385w, millisDurationField, preciseDurationField);
        f21479T = new f(DateTimeFieldType.f21384v, millisDurationField, preciseDurationField5);
        f21480U = new f(DateTimeFieldType.f21383u, preciseDurationField, preciseDurationField2);
        f21481V = new f(DateTimeFieldType.f21382t, preciseDurationField, preciseDurationField5);
        f21482W = new f(DateTimeFieldType.f21381s, preciseDurationField2, preciseDurationField3);
        f21483X = new f(DateTimeFieldType.f21380r, preciseDurationField2, preciseDurationField5);
        f fVar = new f(DateTimeFieldType.f21379q, preciseDurationField3, preciseDurationField5);
        f21484Y = fVar;
        f fVar2 = new f(DateTimeFieldType.f21376n, preciseDurationField3, preciseDurationField4);
        f21485Z = fVar2;
        f21486p0 = new b(fVar, DateTimeFieldType.f21378p);
        f21487q0 = new b(fVar2, DateTimeFieldType.f21377o);
    }

    public BasicChronology(ZonedChronology zonedChronology, int i6) {
        super(zonedChronology, (Serializable) null);
        if (i6 < 1 || i6 > 7) {
            throw new IllegalArgumentException(j.e(i6, "Invalid min days in first week: "));
        }
        this.iMinDaysInFirstWeek = i6;
    }

    public static int c0(long j) {
        long j5;
        if (j >= 0) {
            j5 = j / 86400000;
        } else {
            j5 = (j - 86399999) / 86400000;
            if (j5 < -3) {
                return ((int) ((j5 + 4) % 7)) + 7;
            }
        }
        return ((int) ((j5 + 3) % 7)) + 1;
    }

    public static int g0(long j) {
        if (j >= 0) {
            return (int) (j % 86400000);
        }
        return ((int) ((j + 1) % 86400000)) + 86399999;
    }

    public void Q(a aVar) {
        aVar.f21515a = f21472L;
        aVar.f21516b = f21473M;
        aVar.f21517c = f21474N;
        aVar.f21518d = f21475O;
        aVar.f21519e = f21476P;
        aVar.f21520f = Q;
        aVar.f21521g = f21477R;
        aVar.f21526m = f21478S;
        aVar.f21527n = f21479T;
        aVar.f21528o = f21480U;
        aVar.f21529p = f21481V;
        aVar.f21530q = f21482W;
        aVar.f21531r = f21483X;
        aVar.f21532s = f21484Y;
        aVar.f21534u = f21485Z;
        aVar.f21533t = f21486p0;
        aVar.f21535v = f21487q0;
        aVar.f21536w = f21488r0;
        e eVar = new e(this, 1);
        aVar.f21510E = eVar;
        l lVar = new l(eVar, this);
        aVar.f21511F = lVar;
        e eVar2 = new e(lVar, 99);
        DateTimeFieldType dateTimeFieldType = DateTimeFieldType.f21364a;
        c cVar = new c(eVar2, eVar2.f21592b.x());
        aVar.f21513H = cVar;
        aVar.f21524k = cVar.f21594d;
        aVar.f21512G = new e(new h(cVar), DateTimeFieldType.f21367d, 1);
        aVar.f21514I = new i(this);
        aVar.x = new d(this, aVar.f21520f, 3);
        aVar.f21537y = new d(this, aVar.f21520f, 0);
        aVar.f21538z = new d(this, aVar.f21520f, 1);
        aVar.f21509D = new k(this);
        aVar.f21507B = new e(this, 0);
        aVar.f21506A = new d(this, aVar.f21521g, 2);
        N8.b bVar = aVar.f21507B;
        d dVar = aVar.f21524k;
        aVar.f21508C = new e(new h(bVar, dVar), DateTimeFieldType.f21372i, 1);
        aVar.j = aVar.f21510E.l();
        aVar.f21523i = aVar.f21509D.l();
        aVar.f21522h = aVar.f21507B.l();
    }

    public abstract long U(int i6);

    public abstract long V();

    public abstract long W();

    public abstract long X();

    public abstract long Y();

    public long Z(int i6, int i9, int i10) {
        J1.u(DateTimeFieldType.f21368e, i6, h0() - 1, f0() + 1);
        J1.u(DateTimeFieldType.f21370g, i9, 1, 12);
        int d02 = d0(i6, i9);
        if (i10 < 1 || i10 > d02) {
            throw new IllegalFieldValueException(Integer.valueOf(i10), Integer.valueOf(d02), android.support.v4.media.session.h.m(i6, i9, "year: ", " month: "));
        }
        long r02 = r0(i6, i9, i10);
        int i11 = (r02 > 0 ? 1 : (r02 == 0 ? 0 : -1));
        if (i11 < 0 && i6 == f0() + 1) {
            return Long.MAX_VALUE;
        }
        if (i11 <= 0 || i6 != h0() - 1) {
            return r02;
        }
        return Long.MIN_VALUE;
    }

    public final long a0(int i6, int i9, int i10, int i11) {
        long Z8 = Z(i6, i9, i10);
        if (Z8 == Long.MIN_VALUE) {
            Z8 = Z(i6, i9, i10 + 1);
            i11 -= 86400000;
        }
        long j = ((long) i11) + Z8;
        int i12 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i12 < 0 && Z8 > 0) {
            return Long.MAX_VALUE;
        }
        if (i12 <= 0 || Z8 >= 0) {
            return j;
        }
        return Long.MIN_VALUE;
    }

    public final int b0(long j, int i6, int i9) {
        return ((int) ((j - (q0(i6) + k0(i6, i9))) / 86400000)) + 1;
    }

    public abstract int d0(int i6, int i9);

    public final long e0(int i6) {
        long q02 = q0(i6);
        int c02 = c0(q02);
        if (c02 > 8 - this.iMinDaysInFirstWeek) {
            return (((long) (8 - c02)) * 86400000) + q02;
        }
        return q02 - (((long) (c02 - 1)) * 86400000);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BasicChronology basicChronology = (BasicChronology) obj;
        if (i0() != basicChronology.i0() || !n().equals(basicChronology.n())) {
            return false;
        }
        return true;
    }

    public abstract int f0();

    public abstract int h0();

    public int hashCode() {
        return n().hashCode() + (getClass().getName().hashCode() * 11) + i0();
    }

    public int i0() {
        return this.iMinDaysInFirstWeek;
    }

    public abstract int j0(int i6, long j);

    public long k(int i6) {
        a R4 = R();
        if (R4 != null) {
            return R4.k(i6);
        }
        J1.u(DateTimeFieldType.f21379q, 0, 0, 23);
        J1.u(DateTimeFieldType.f21381s, 0, 0, 59);
        J1.u(DateTimeFieldType.f21383u, 0, 0, 59);
        J1.u(DateTimeFieldType.f21385w, 0, 0, 999);
        long j = (long) 0;
        return a0(1, 1, i6, (int) ((1000 * j) + (60000 * j) + (3600000 * j) + j));
    }

    public abstract long k0(int i6, int i9);

    public long l(int i6, int i9, int i10, int i11) {
        a R4 = R();
        if (R4 != null) {
            return R4.l(i6, i9, i10, i11);
        }
        J1.u(DateTimeFieldType.f21384v, i11, 0, 86399999);
        return a0(i6, i9, i10, i11);
    }

    public final int l0(int i6, long j) {
        long e0 = e0(i6);
        if (j < e0) {
            return m0(i6 - 1);
        }
        if (j >= e0(i6 + 1)) {
            return 1;
        }
        return ((int) ((j - e0) / 604800000)) + 1;
    }

    public final int m0(int i6) {
        return (int) ((e0(i6 + 1) - e0(i6)) / 604800000);
    }

    public DateTimeZone n() {
        a R4 = R();
        if (R4 != null) {
            return R4.n();
        }
        return DateTimeZone.f21387a;
    }

    public final int n0(long j) {
        int o02 = o0(j);
        int l02 = l0(o02, j);
        if (l02 == 1) {
            return o0(j + 604800000);
        }
        if (l02 > 51) {
            return o0(j - 1209600000);
        }
        return o02;
    }

    public final int o0(long j) {
        long Y8 = Y();
        long V8 = (j >> 1) + V();
        if (V8 < 0) {
            V8 = (V8 - Y8) + 1;
        }
        int i6 = (int) (V8 / Y8);
        long q02 = q0(i6);
        long j5 = j - q02;
        if (j5 < 0) {
            return i6 - 1;
        }
        long j9 = 31536000000L;
        if (j5 < 31536000000L) {
            return i6;
        }
        if (t0(i6)) {
            j9 = 31622400000L;
        }
        if (q02 + j9 <= j) {
            return i6 + 1;
        }
        return i6;
    }

    public abstract long p0(long j, long j5);

    public final long q0(int i6) {
        int i9 = i6 & 1023;
        c[] cVarArr = this.f21489K;
        c cVar = cVarArr[i9];
        if (cVar == null || cVar.f21539a != i6) {
            cVar = new c(i6, U(i6));
            cVarArr[i9] = cVar;
        }
        return cVar.f21540b;
    }

    public final long r0(int i6, int i9, int i10) {
        return (((long) (i10 - 1)) * 86400000) + q0(i6) + k0(i6, i9);
    }

    public abstract boolean s0(long j);

    public abstract boolean t0(int i6);

    public String toString() {
        StringBuilder sb = new StringBuilder(60);
        String name = getClass().getName();
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf >= 0) {
            name = name.substring(lastIndexOf + 1);
        }
        sb.append(name);
        sb.append('[');
        DateTimeZone n5 = n();
        if (n5 != null) {
            sb.append(n5.g());
        }
        if (i0() != 4) {
            sb.append(",mdfw=");
            sb.append(i0());
        }
        sb.append(']');
        return sb.toString();
    }

    public abstract long u0(int i6, long j);
}
