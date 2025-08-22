package org.joda.time.chrono;

import android.support.v4.media.session.h;
import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTimeFieldType;
import org.joda.time.field.d;

public final class e extends d {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f21543d;

    /* renamed from: e  reason: collision with root package name */
    public final BasicChronology f21544e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(BasicChronology basicChronology, int i6) {
        super(DateTimeFieldType.j, basicChronology.X());
        this.f21543d = i6;
        switch (i6) {
            case 1:
                super(DateTimeFieldType.f21368e, basicChronology.X());
                this.f21544e = basicChronology;
                return;
            default:
                this.f21544e = basicChronology;
                return;
        }
    }

    public final boolean A() {
        switch (this.f21543d) {
            case 0:
                return false;
            default:
                return false;
        }
    }

    public final long C(long j) {
        switch (this.f21543d) {
            case 0:
                return j - E(j);
            default:
                return j - E(j);
        }
    }

    public long D(long j) {
        switch (this.f21543d) {
            case 1:
                BasicChronology basicChronology = this.f21544e;
                int o02 = basicChronology.o0(j);
                if (j != basicChronology.q0(o02)) {
                    return basicChronology.q0(o02 + 1);
                }
                return j;
            default:
                return super.D(j);
        }
    }

    public final long E(long j) {
        switch (this.f21543d) {
            case 0:
                BasicChronology basicChronology = this.f21544e;
                long E9 = basicChronology.f21438A.E(j);
                int l02 = basicChronology.l0(basicChronology.o0(E9), E9);
                if (l02 > 1) {
                    return E9 - (((long) (l02 - 1)) * 604800000);
                }
                return E9;
            default:
                BasicChronology basicChronology2 = this.f21544e;
                return basicChronology2.q0(basicChronology2.o0(j));
        }
    }

    public final long I(int i6, long j) {
        switch (this.f21543d) {
            case 0:
                int abs = Math.abs(i6);
                BasicChronology basicChronology = this.f21544e;
                J1.t(this, abs, basicChronology.h0(), basicChronology.f0());
                int n02 = basicChronology.n0(j);
                if (n02 == i6) {
                    return j;
                }
                int c02 = BasicChronology.c0(j);
                int m02 = basicChronology.m0(n02);
                int m03 = basicChronology.m0(i6);
                if (m03 < m02) {
                    m02 = m03;
                }
                int l02 = basicChronology.l0(basicChronology.o0(j), j);
                if (l02 <= m02) {
                    m02 = l02;
                }
                long u02 = basicChronology.u0(i6, j);
                int n03 = basicChronology.n0(u02);
                if (n03 < i6) {
                    u02 += 604800000;
                } else if (n03 > i6) {
                    u02 -= 604800000;
                }
                return basicChronology.x.I(c02, (((long) (m02 - basicChronology.l0(basicChronology.o0(u02), u02))) * 604800000) + u02);
            default:
                BasicChronology basicChronology2 = this.f21544e;
                J1.t(this, i6, basicChronology2.h0(), basicChronology2.f0());
                return basicChronology2.u0(i6, j);
        }
    }

    public long K(long j, int i6) {
        switch (this.f21543d) {
            case 1:
                BasicChronology basicChronology = this.f21544e;
                J1.t(this, i6, basicChronology.h0() - 1, basicChronology.f0() + 1);
                return basicChronology.u0(i6, j);
            default:
                return super.K(j, i6);
        }
    }

    public final long a(int i6, long j) {
        switch (this.f21543d) {
            case 0:
                if (i6 == 0) {
                    return j;
                }
                return I(this.f21544e.n0(j) + i6, j);
            default:
                if (i6 == 0) {
                    return j;
                }
                int o02 = this.f21544e.o0(j);
                int i9 = o02 + i6;
                if ((o02 ^ i9) >= 0 || (o02 ^ i6) < 0) {
                    return I(i9, j);
                }
                throw new ArithmeticException(h.m(o02, i6, "The calculation caused an overflow: ", " + "));
        }
    }

    public final long b(long j, long j5) {
        switch (this.f21543d) {
            case 0:
                return a(J1.r(j5), j);
            default:
                return a(J1.r(j5), j);
        }
    }

    public final int c(long j) {
        switch (this.f21543d) {
            case 0:
                return this.f21544e.n0(j);
            default:
                return this.f21544e.o0(j);
        }
    }

    public final long k(long j, long j5) {
        switch (this.f21543d) {
            case 0:
                if (j < j5) {
                    return (long) (-j(j5, j));
                }
                BasicChronology basicChronology = this.f21544e;
                int n02 = basicChronology.n0(j);
                int n03 = basicChronology.n0(j5);
                long E9 = j - E(j);
                long E10 = j5 - E(j5);
                if (E10 >= 31449600000L && basicChronology.m0(n02) <= 52) {
                    E10 -= 604800000;
                }
                int i6 = n02 - n03;
                if (E9 < E10) {
                    i6--;
                }
                return (long) i6;
            default:
                BasicChronology basicChronology2 = this.f21544e;
                if (j < j5) {
                    return -basicChronology2.p0(j5, j);
                }
                return basicChronology2.p0(j, j5);
        }
    }

    public final N8.d m() {
        switch (this.f21543d) {
            case 0:
                return this.f21544e.f21454g;
            default:
                return this.f21544e.f21453f;
        }
    }

    public final int o() {
        switch (this.f21543d) {
            case 0:
                return this.f21544e.f0();
            default:
                return this.f21544e.f0();
        }
    }

    public final int t() {
        switch (this.f21543d) {
            case 0:
                return this.f21544e.h0();
            default:
                return this.f21544e.h0();
        }
    }

    public final N8.d x() {
        switch (this.f21543d) {
            case 0:
                return null;
            default:
                return null;
        }
    }

    public final boolean z(long j) {
        switch (this.f21543d) {
            case 0:
                BasicChronology basicChronology = this.f21544e;
                if (basicChronology.m0(basicChronology.n0(j)) > 52) {
                    return true;
                }
                return false;
            default:
                BasicChronology basicChronology2 = this.f21544e;
                return basicChronology2.t0(basicChronology2.o0(j));
        }
    }
}
