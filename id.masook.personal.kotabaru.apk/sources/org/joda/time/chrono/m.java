package org.joda.time.chrono;

import N8.d;
import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTimeFieldType;
import org.joda.time.field.b;

public final class m extends b {

    /* renamed from: c  reason: collision with root package name */
    public static final m f21575c = new b(GregorianChronology.f21498w0.f21442E, DateTimeFieldType.f21365b);

    public final long C(long j) {
        return this.f21592b.C(j);
    }

    public final long D(long j) {
        return this.f21592b.D(j);
    }

    public final long E(long j) {
        return this.f21592b.E(j);
    }

    public final long I(int i6, long j) {
        N8.b bVar = this.f21592b;
        J1.t(this, i6, 0, bVar.o());
        if (bVar.c(j) < 0) {
            i6 = -i6;
        }
        return bVar.I(i6, j);
    }

    public final long a(int i6, long j) {
        return this.f21592b.a(i6, j);
    }

    public final long b(long j, long j5) {
        return this.f21592b.b(j, j5);
    }

    public final int c(long j) {
        int c9 = this.f21592b.c(j);
        if (c9 < 0) {
            return -c9;
        }
        return c9;
    }

    public final int j(long j, long j5) {
        return this.f21592b.j(j, j5);
    }

    public final long k(long j, long j5) {
        return this.f21592b.k(j, j5);
    }

    public final int o() {
        return this.f21592b.o();
    }

    public final int t() {
        return 0;
    }

    public final d x() {
        return GregorianChronology.f21498w0.f21458l;
    }
}
