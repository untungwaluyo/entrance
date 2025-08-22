package org.joda.time.field;

import N8.b;
import N8.d;
import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTimeFieldType;

public final class e extends b {

    /* renamed from: c  reason: collision with root package name */
    public final int f21600c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21601d;

    /* renamed from: e  reason: collision with root package name */
    public final int f21602e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public e(b bVar, int i6) {
        this(bVar, bVar == null ? null : bVar.y(), i6);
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
        J1.t(this, i6, this.f21601d, this.f21602e);
        return this.f21592b.I(i6 - this.f21600c, j);
    }

    public final long a(int i6, long j) {
        long a3 = super.a(i6, j);
        J1.t(this, c(a3), this.f21601d, this.f21602e);
        return a3;
    }

    public final long b(long j, long j5) {
        long b9 = super.b(j, j5);
        J1.t(this, c(b9), this.f21601d, this.f21602e);
        return b9;
    }

    public final int c(long j) {
        return this.f21592b.c(j) + this.f21600c;
    }

    public final d m() {
        return this.f21592b.m();
    }

    public final int o() {
        return this.f21602e;
    }

    public final int t() {
        return this.f21601d;
    }

    public final boolean z(long j) {
        return this.f21592b.z(j);
    }

    public e(b bVar, DateTimeFieldType dateTimeFieldType, int i6) {
        super(bVar, dateTimeFieldType);
        if (i6 != 0) {
            this.f21600c = i6;
            if (Integer.MIN_VALUE < bVar.t() + i6) {
                this.f21601d = bVar.t() + i6;
            } else {
                this.f21601d = Integer.MIN_VALUE;
            }
            if (Integer.MAX_VALUE > bVar.o() + i6) {
                this.f21602e = bVar.o() + i6;
            } else {
                this.f21602e = Integer.MAX_VALUE;
            }
        } else {
            throw new IllegalArgumentException("The offset cannot be zero");
        }
    }
}
