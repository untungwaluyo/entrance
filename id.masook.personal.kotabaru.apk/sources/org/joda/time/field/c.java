package org.joda.time.field;

import N8.b;
import N8.d;
import com.google.android.gms.internal.measurement.J1;

public final class c extends b {

    /* renamed from: c  reason: collision with root package name */
    public final int f21593c;

    /* renamed from: d  reason: collision with root package name */
    public final ScaledDurationField f21594d;

    /* renamed from: e  reason: collision with root package name */
    public final d f21595e;

    /* renamed from: f  reason: collision with root package name */
    public final int f21596f;

    /* renamed from: g  reason: collision with root package name */
    public final int f21597g;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(org.joda.time.field.b r4, N8.d r5) {
        /*
            r3 = this;
            org.joda.time.DateTimeFieldType r0 = org.joda.time.DateTimeFieldType.f21366c
            r3.<init>(r4, r0)
            N8.d r1 = r4.l()
            if (r1 != 0) goto L_0x000f
            r0 = 0
            r3.f21594d = r0
            goto L_0x001a
        L_0x000f:
            org.joda.time.field.ScaledDurationField r2 = new org.joda.time.field.ScaledDurationField
            org.joda.time.DurationFieldType r0 = r0.a()
            r2.<init>(r1, r0)
            r3.f21594d = r2
        L_0x001a:
            r3.f21595e = r5
            r5 = 100
            r3.f21593c = r5
            int r0 = r4.t()
            if (r0 < 0) goto L_0x0028
            int r0 = r0 / r5
            goto L_0x002d
        L_0x0028:
            int r0 = r0 + 1
            int r0 = r0 / r5
            int r0 = r0 + -1
        L_0x002d:
            int r4 = r4.o()
            if (r4 < 0) goto L_0x0035
            int r4 = r4 / r5
            goto L_0x003a
        L_0x0035:
            int r4 = r4 + 1
            int r4 = r4 / r5
            int r4 = r4 + -1
        L_0x003a:
            r3.f21596f = r0
            r3.f21597g = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.field.c.<init>(org.joda.time.field.b, N8.d):void");
    }

    public final long C(long j) {
        return I(c(this.f21592b.C(j)), j);
    }

    public final long E(long j) {
        int c9 = c(j) * this.f21593c;
        b bVar = this.f21592b;
        return bVar.E(bVar.I(c9, j));
    }

    public final long I(int i6, long j) {
        int i9;
        J1.t(this, i6, this.f21596f, this.f21597g);
        b bVar = this.f21592b;
        int c9 = bVar.c(j);
        int i10 = this.f21593c;
        if (c9 >= 0) {
            i9 = c9 % i10;
        } else {
            i9 = ((c9 + 1) % i10) + (i10 - 1);
        }
        return bVar.I((i6 * i10) + i9, j);
    }

    public final long a(int i6, long j) {
        return this.f21592b.a(i6 * this.f21593c, j);
    }

    public final long b(long j, long j5) {
        return this.f21592b.b(j, j5 * ((long) this.f21593c));
    }

    public final int c(long j) {
        int c9 = this.f21592b.c(j);
        int i6 = this.f21593c;
        if (c9 >= 0) {
            return c9 / i6;
        }
        return ((c9 + 1) / i6) - 1;
    }

    public final int j(long j, long j5) {
        return this.f21592b.j(j, j5) / this.f21593c;
    }

    public final long k(long j, long j5) {
        return this.f21592b.k(j, j5) / ((long) this.f21593c);
    }

    public final d l() {
        return this.f21594d;
    }

    public final int o() {
        return this.f21597g;
    }

    public final int t() {
        return this.f21596f;
    }

    public final d x() {
        d dVar = this.f21595e;
        if (dVar != null) {
            return dVar;
        }
        return super.x();
    }
}
