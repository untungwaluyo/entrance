package org.joda.time.chrono;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.LocalDate;
import org.joda.time.field.g;

public final class d extends g {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f21541d;

    /* renamed from: e  reason: collision with root package name */
    public final BasicChronology f21542e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(BasicChronology basicChronology, N8.d dVar, int i6) {
        super(DateTimeFieldType.f21371h, dVar);
        this.f21541d = i6;
        switch (i6) {
            case 1:
                super(DateTimeFieldType.f21369f, dVar);
                this.f21542e = basicChronology;
                return;
            case 2:
                super(DateTimeFieldType.f21373k, dVar);
                this.f21542e = basicChronology;
                return;
            case 3:
                super(DateTimeFieldType.f21374l, dVar);
                this.f21542e = basicChronology;
                return;
            default:
                this.f21542e = basicChronology;
                return;
        }
    }

    public long C(long j) {
        switch (this.f21541d) {
            case 2:
                return super.C(j + 259200000);
            default:
                return super.C(j);
        }
    }

    public long D(long j) {
        switch (this.f21541d) {
            case 2:
                return super.D(j + 259200000) - 259200000;
            default:
                return super.D(j);
        }
    }

    public long E(long j) {
        switch (this.f21541d) {
            case 2:
                return super.E(j + 259200000) - 259200000;
            default:
                return super.E(j);
        }
    }

    public int L(String str, Locale locale) {
        switch (this.f21541d) {
            case 3:
                Integer num = (Integer) j.b(locale).f21566h.get(str);
                if (num != null) {
                    return num.intValue();
                }
                throw new IllegalFieldValueException(DateTimeFieldType.f21374l, str);
            default:
                return super.L(str, locale);
        }
    }

    public final int c(long j) {
        switch (this.f21541d) {
            case 0:
                BasicChronology basicChronology = this.f21542e;
                int o02 = basicChronology.o0(j);
                return basicChronology.b0(j, o02, basicChronology.j0(o02, j));
            case 1:
                BasicChronology basicChronology2 = this.f21542e;
                return ((int) ((j - basicChronology2.q0(basicChronology2.o0(j))) / 86400000)) + 1;
            case 2:
                BasicChronology basicChronology3 = this.f21542e;
                return basicChronology3.l0(basicChronology3.o0(j), j);
            default:
                this.f21542e.getClass();
                return BasicChronology.c0(j);
        }
    }

    public String d(int i6, Locale locale) {
        switch (this.f21541d) {
            case 3:
                return j.b(locale).f21561c[i6];
            default:
                return super.d(i6, locale);
        }
    }

    public String g(int i6, Locale locale) {
        switch (this.f21541d) {
            case 3:
                return j.b(locale).f21560b[i6];
            default:
                return super.g(i6, locale);
        }
    }

    public int n(Locale locale) {
        switch (this.f21541d) {
            case 3:
                return j.b(locale).f21568k;
            default:
                return super.n(locale);
        }
    }

    public final int o() {
        switch (this.f21541d) {
            case 0:
                this.f21542e.getClass();
                return 31;
            case 1:
                this.f21542e.getClass();
                return 366;
            case 2:
                return 53;
            default:
                return 7;
        }
    }

    public int p(long j) {
        switch (this.f21541d) {
            case 0:
                BasicChronology basicChronology = this.f21542e;
                int o02 = basicChronology.o0(j);
                return basicChronology.d0(o02, basicChronology.j0(o02, j));
            case 1:
                BasicChronology basicChronology2 = this.f21542e;
                if (basicChronology2.t0(basicChronology2.o0(j))) {
                    return 366;
                }
                return 365;
            case 2:
                BasicChronology basicChronology3 = this.f21542e;
                return basicChronology3.m0(basicChronology3.n0(j));
            default:
                return super.p(j);
        }
    }

    public int q(LocalDate localDate) {
        switch (this.f21541d) {
            case 0:
                DateTimeFieldType dateTimeFieldType = DateTimeFieldType.f21370g;
                if (localDate.j(dateTimeFieldType)) {
                    int b9 = localDate.b(dateTimeFieldType);
                    DateTimeFieldType dateTimeFieldType2 = DateTimeFieldType.f21368e;
                    boolean j = localDate.j(dateTimeFieldType2);
                    BasicChronology basicChronology = this.f21542e;
                    if (j) {
                        return basicChronology.d0(localDate.b(dateTimeFieldType2), b9);
                    }
                    ((BasicGJChronology) basicChronology).getClass();
                    return BasicGJChronology.f21491t0[b9 - 1];
                }
                o();
                return 31;
            case 1:
                DateTimeFieldType dateTimeFieldType3 = DateTimeFieldType.f21368e;
                boolean j5 = localDate.j(dateTimeFieldType3);
                BasicChronology basicChronology2 = this.f21542e;
                if (!j5) {
                    basicChronology2.getClass();
                    return 366;
                } else if (basicChronology2.t0(localDate.b(dateTimeFieldType3))) {
                    return 366;
                } else {
                    return 365;
                }
            case 2:
                DateTimeFieldType dateTimeFieldType4 = DateTimeFieldType.j;
                if (!localDate.j(dateTimeFieldType4)) {
                    return 53;
                }
                return this.f21542e.m0(localDate.b(dateTimeFieldType4));
            default:
                return super.q(localDate);
        }
    }

    public int r(LocalDate localDate, int[] iArr) {
        switch (this.f21541d) {
            case 0:
                int i6 = 0;
                int i9 = 0;
                while (i9 < 3) {
                    if (localDate.e(i9) == DateTimeFieldType.f21370g) {
                        int i10 = iArr[i9];
                        while (true) {
                            BasicChronology basicChronology = this.f21542e;
                            if (i6 >= 3) {
                                ((BasicGJChronology) basicChronology).getClass();
                                return BasicGJChronology.f21491t0[i10 - 1];
                            } else if (localDate.e(i6) == DateTimeFieldType.f21368e) {
                                return basicChronology.d0(iArr[i6], i10);
                            } else {
                                i6++;
                            }
                        }
                    } else {
                        i9++;
                    }
                }
                o();
                return 31;
            case 1:
                int i11 = 0;
                while (true) {
                    BasicChronology basicChronology2 = this.f21542e;
                    if (i11 >= 3) {
                        basicChronology2.getClass();
                        return 366;
                    } else if (localDate.e(i11) != DateTimeFieldType.f21368e) {
                        i11++;
                    } else if (basicChronology2.t0(iArr[i11])) {
                        return 366;
                    } else {
                        return 365;
                    }
                }
            case 2:
                for (int i12 = 0; i12 < 3; i12++) {
                    if (localDate.e(i12) == DateTimeFieldType.j) {
                        return this.f21542e.m0(iArr[i12]);
                    }
                }
                return 53;
            default:
                return super.r(localDate, iArr);
        }
    }

    public int s(long j, int i6) {
        switch (this.f21541d) {
            case 0:
                BasicGJChronology basicGJChronology = (BasicGJChronology) this.f21542e;
                basicGJChronology.getClass();
                if (i6 <= 28 && i6 >= 1) {
                    return 28;
                }
                int o02 = basicGJChronology.o0(j);
                return basicGJChronology.d0(o02, basicGJChronology.j0(o02, j));
            case 1:
                this.f21542e.getClass();
                if (i6 > 365 || i6 < 1) {
                    return p(j);
                }
                return 365;
            case 2:
                if (i6 > 52) {
                    return p(j);
                }
                return 52;
            default:
                return super.s(j, i6);
        }
    }

    public final int t() {
        switch (this.f21541d) {
            case 0:
                return 1;
            case 1:
                return 1;
            case 2:
                return 1;
            default:
                return 1;
        }
    }

    public final N8.d x() {
        switch (this.f21541d) {
            case 0:
                return this.f21542e.f21456i;
            case 1:
                return this.f21542e.j;
            case 2:
                return this.f21542e.f21455h;
            default:
                return this.f21542e.f21454g;
        }
    }

    public boolean z(long j) {
        switch (this.f21541d) {
            case 0:
                return this.f21542e.s0(j);
            case 1:
                return this.f21542e.s0(j);
            default:
                return super.z(j);
        }
    }
}
