package org.joda.time.chrono;

import com.google.android.gms.internal.measurement.J1;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.d;

public final class k extends d {

    /* renamed from: d  reason: collision with root package name */
    public final BasicChronology f21571d;

    /* renamed from: e  reason: collision with root package name */
    public final int f21572e = 12;

    /* renamed from: f  reason: collision with root package name */
    public final int f21573f = 2;

    public k(BasicChronology basicChronology) {
        super(DateTimeFieldType.f21370g, basicChronology.W());
        this.f21571d = basicChronology;
    }

    public final boolean A() {
        return false;
    }

    public final long C(long j) {
        return j - E(j);
    }

    public final long E(long j) {
        BasicChronology basicChronology = this.f21571d;
        int o02 = basicChronology.o0(j);
        return basicChronology.q0(o02) + basicChronology.k0(o02, basicChronology.j0(o02, j));
    }

    public final long I(int i6, long j) {
        J1.t(this, i6, 1, this.f21572e);
        BasicChronology basicChronology = this.f21571d;
        int o02 = basicChronology.o0(j);
        int b02 = basicChronology.b0(j, o02, basicChronology.j0(o02, j));
        int d02 = basicChronology.d0(o02, i6);
        if (b02 > d02) {
            b02 = d02;
        }
        return basicChronology.r0(o02, i6, b02) + ((long) BasicChronology.g0(j));
    }

    public final int L(String str, Locale locale) {
        Integer num = (Integer) j.b(locale).f21567i.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalFieldValueException(DateTimeFieldType.f21370g, str);
    }

    public final long a(int i6, long j) {
        int i9;
        int i10;
        int i11;
        if (i6 == 0) {
            return j;
        }
        BasicChronology basicChronology = this.f21571d;
        basicChronology.getClass();
        long g0 = (long) BasicChronology.g0(j);
        int o02 = basicChronology.o0(j);
        int j02 = basicChronology.j0(o02, j);
        int i12 = j02 - 1;
        int i13 = i12 + i6;
        int i14 = this.f21572e;
        if (j02 <= 0 || i13 >= 0) {
            i9 = o02;
        } else {
            int i15 = i6 + i14;
            if (Math.signum((float) i15) == Math.signum((float) i6)) {
                i9 = o02 - 1;
            } else {
                i15 = i6 - i14;
                i9 = o02 + 1;
            }
            i13 = i15 + i12;
        }
        if (i13 >= 0) {
            i10 = (i13 / i14) + i9;
            i11 = (i13 % i14) + 1;
        } else {
            i10 = (i13 / i14) + i9;
            int i16 = i10 - 1;
            int abs = Math.abs(i13) % i14;
            if (abs == 0) {
                abs = i14;
            }
            i11 = (i14 - abs) + 1;
            if (i11 != 1) {
                i10 = i16;
            }
        }
        int b02 = basicChronology.b0(j, o02, j02);
        int d02 = basicChronology.d0(i10, i11);
        if (b02 > d02) {
            b02 = d02;
        }
        return basicChronology.r0(i10, i11, b02) + g0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x007e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long b(long r20, long r22) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            int r5 = (int) r3
            long r6 = (long) r5
            int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r8 != 0) goto L_0x0011
            long r1 = r0.a(r5, r1)
            return r1
        L_0x0011:
            org.joda.time.chrono.BasicChronology r5 = r0.f21571d
            r5.getClass()
            int r6 = org.joda.time.chrono.BasicChronology.g0(r20)
            long r6 = (long) r6
            int r8 = r5.o0(r1)
            int r9 = r5.j0(r8, r1)
            int r10 = r9 + -1
            long r10 = (long) r10
            long r10 = r10 + r3
            r12 = 0
            int r14 = r0.f21572e
            int r15 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r15 < 0) goto L_0x003c
            long r12 = (long) r8
            long r14 = (long) r14
            long r17 = r10 / r14
            long r17 = r17 + r12
            long r10 = r10 % r14
            r12 = 1
            long r10 = r10 + r12
        L_0x0039:
            r3 = r17
            goto L_0x0059
        L_0x003c:
            long r12 = (long) r8
            long r3 = (long) r14
            long r17 = r10 / r3
            long r17 = r17 + r12
            r12 = 1
            long r15 = r17 - r12
            long r10 = java.lang.Math.abs(r10)
            long r10 = r10 % r3
            int r3 = (int) r10
            if (r3 != 0) goto L_0x004f
            r3 = r14
        L_0x004f:
            int r14 = r14 - r3
            int r14 = r14 + 1
            long r10 = (long) r14
            int r3 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r3 != 0) goto L_0x0058
            goto L_0x0039
        L_0x0058:
            r3 = r15
        L_0x0059:
            int r12 = r5.h0()
            long r12 = (long) r12
            int r14 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r14 < 0) goto L_0x007e
            int r12 = r5.f0()
            long r12 = (long) r12
            int r14 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r14 > 0) goto L_0x007e
            int r4 = (int) r3
            int r3 = (int) r10
            int r1 = r5.b0(r1, r8, r9)
            int r2 = r5.d0(r4, r3)
            if (r1 <= r2) goto L_0x0078
            r1 = r2
        L_0x0078:
            long r1 = r5.r0(r4, r3, r1)
            long r1 = r1 + r6
            return r1
        L_0x007e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Magnitude of add amount is too large: "
            r3 = r22
            java.lang.String r2 = A1.c.h(r3, r2)
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.chrono.k.b(long, long):long");
    }

    public final int c(long j) {
        BasicChronology basicChronology = this.f21571d;
        return basicChronology.j0(basicChronology.o0(j), j);
    }

    public final String d(int i6, Locale locale) {
        return j.b(locale).f21563e[i6];
    }

    public final String g(int i6, Locale locale) {
        return j.b(locale).f21562d[i6];
    }

    public final long k(long j, long j5) {
        if (j < j5) {
            return (long) (-j(j5, j));
        }
        BasicChronology basicChronology = this.f21571d;
        int o02 = basicChronology.o0(j);
        int j02 = basicChronology.j0(o02, j);
        int o03 = basicChronology.o0(j5);
        int j03 = basicChronology.j0(o03, j5);
        long j9 = ((((long) (o02 - o03)) * ((long) this.f21572e)) + ((long) j02)) - ((long) j03);
        int b02 = basicChronology.b0(j, o02, j02);
        if (b02 == basicChronology.d0(o02, j02) && basicChronology.b0(j5, o03, j03) > b02) {
            j5 = basicChronology.f21470y.I(b02, j5);
        }
        if (j - (basicChronology.q0(o02) + basicChronology.k0(o02, j02)) < j5 - (basicChronology.q0(o03) + basicChronology.k0(o03, j03))) {
            return j9 - 1;
        }
        return j9;
    }

    public final N8.d m() {
        return this.f21571d.f21453f;
    }

    public final int n(Locale locale) {
        return j.b(locale).f21569l;
    }

    public final int o() {
        return this.f21572e;
    }

    public final int t() {
        return 1;
    }

    public final N8.d x() {
        return this.f21571d.j;
    }

    public final boolean z(long j) {
        BasicChronology basicChronology = this.f21571d;
        int o02 = basicChronology.o0(j);
        if (!basicChronology.t0(o02) || basicChronology.j0(o02, j) != this.f21573f) {
            return false;
        }
        return true;
    }
}
