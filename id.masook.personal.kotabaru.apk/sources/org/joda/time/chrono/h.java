package org.joda.time.chrono;

import N8.b;
import N8.d;
import org.joda.time.chrono.GJChronology;

public final class h extends g {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ GJChronology f21555i;

    public h(GJChronology gJChronology, b bVar, b bVar2, long j) {
        this(gJChronology, bVar, bVar2, (d) null, j, false);
    }

    public final long a(int i6, long j) {
        GJChronology gJChronology = this.f21555i;
        long j5 = this.f21550d;
        if (j >= j5) {
            long a3 = this.f21549c.a(i6, j);
            if (a3 >= j5 || gJChronology.iGapDuration + a3 >= j5) {
                return a3;
            }
            if (this.f21551e) {
                if (gJChronology.iGregorianChronology.f21439B.c(a3) <= 0) {
                    a3 = gJChronology.iGregorianChronology.f21439B.a(-1, a3);
                }
            } else if (gJChronology.iGregorianChronology.f21442E.c(a3) <= 0) {
                a3 = gJChronology.iGregorianChronology.f21442E.a(-1, a3);
            }
            return M(a3);
        }
        long a7 = this.f21548b.a(i6, j);
        if (a7 < j5 || a7 - gJChronology.iGapDuration < j5) {
            return a7;
        }
        return N(a7);
    }

    public final long b(long j, long j5) {
        GJChronology gJChronology = this.f21555i;
        long j9 = this.f21550d;
        if (j >= j9) {
            long b9 = this.f21549c.b(j, j5);
            if (b9 >= j9 || gJChronology.iGapDuration + b9 >= j9) {
                return b9;
            }
            if (this.f21551e) {
                if (gJChronology.iGregorianChronology.f21439B.c(b9) <= 0) {
                    b9 = gJChronology.iGregorianChronology.f21439B.a(-1, b9);
                }
            } else if (gJChronology.iGregorianChronology.f21442E.c(b9) <= 0) {
                b9 = gJChronology.iGregorianChronology.f21442E.a(-1, b9);
            }
            return M(b9);
        }
        long b10 = this.f21548b.b(j, j5);
        if (b10 < j9 || b10 - gJChronology.iGapDuration < j9) {
            return b10;
        }
        return N(b10);
    }

    public final int j(long j, long j5) {
        b bVar = this.f21548b;
        b bVar2 = this.f21549c;
        long j9 = this.f21550d;
        if (j >= j9) {
            if (j5 >= j9) {
                return bVar2.j(j, j5);
            }
            return bVar.j(M(j), j5);
        } else if (j5 < j9) {
            return bVar.j(j, j5);
        } else {
            return bVar2.j(N(j), j5);
        }
    }

    public final long k(long j, long j5) {
        b bVar = this.f21548b;
        b bVar2 = this.f21549c;
        long j9 = this.f21550d;
        if (j >= j9) {
            if (j5 >= j9) {
                return bVar2.k(j, j5);
            }
            return bVar.k(M(j), j5);
        } else if (j5 < j9) {
            return bVar.k(j, j5);
        } else {
            return bVar2.k(N(j), j5);
        }
    }

    public final int p(long j) {
        if (j >= this.f21550d) {
            return this.f21549c.p(j);
        }
        return this.f21548b.p(j);
    }

    public h(GJChronology gJChronology, b bVar, b bVar2, d dVar, d dVar2, long j) {
        this(gJChronology, bVar, bVar2, dVar, j, false);
        this.f21553g = dVar2;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(GJChronology gJChronology, b bVar, b bVar2, d dVar, long j, boolean z9) {
        super(gJChronology, bVar, bVar2, (d) null, j, z9);
        this.f21555i = gJChronology;
        this.f21552f = dVar == null ? new GJChronology.LinkedDurationField(this.f21552f, this) : dVar;
    }
}
