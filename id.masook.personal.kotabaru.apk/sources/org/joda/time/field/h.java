package org.joda.time.field;

import N8.b;
import N8.d;
import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTimeFieldType;

public final class h extends b {

    /* renamed from: c  reason: collision with root package name */
    public final int f21607c;

    /* renamed from: d  reason: collision with root package name */
    public final d f21608d;

    /* renamed from: e  reason: collision with root package name */
    public final d f21609e;

    public h(c cVar) {
        this(cVar, cVar.f21592b.l(), cVar.f21591a);
    }

    public final long C(long j) {
        return this.f21592b.C(j);
    }

    public final long D(long j) {
        return this.f21592b.D(j);
    }

    public final long E(long j) {
        return this.f21592b.E(j);
    }

    public final long F(long j) {
        return this.f21592b.F(j);
    }

    public final long G(long j) {
        return this.f21592b.G(j);
    }

    public final long H(long j) {
        return this.f21592b.H(j);
    }

    public final long I(int i6, long j) {
        int i9;
        int i10 = this.f21607c;
        J1.t(this, i6, 0, i10 - 1);
        b bVar = this.f21592b;
        int c9 = bVar.c(j);
        if (c9 >= 0) {
            i9 = c9 / i10;
        } else {
            i9 = ((c9 + 1) / i10) - 1;
        }
        return bVar.I((i9 * i10) + i6, j);
    }

    public final int c(long j) {
        int c9 = this.f21592b.c(j);
        int i6 = this.f21607c;
        if (c9 >= 0) {
            return c9 % i6;
        }
        return ((c9 + 1) % i6) + (i6 - 1);
    }

    public final d l() {
        return this.f21608d;
    }

    public final int o() {
        return this.f21607c - 1;
    }

    public final int t() {
        return 0;
    }

    public final d x() {
        return this.f21609e;
    }

    public h(c cVar, d dVar, DateTimeFieldType dateTimeFieldType) {
        super(cVar.f21592b, dateTimeFieldType);
        this.f21607c = cVar.f21593c;
        this.f21608d = dVar;
        this.f21609e = cVar.f21594d;
    }

    public h(b bVar, d dVar) {
        super(bVar, DateTimeFieldType.f21372i);
        this.f21609e = dVar;
        this.f21608d = bVar.l();
        this.f21607c = 100;
    }
}
