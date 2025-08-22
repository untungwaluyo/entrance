package org.joda.time.chrono;

import N8.a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.j;
import org.joda.time.DateTimeZone;

public final class GregorianChronology extends BasicGJChronology {
    private static final long serialVersionUID = -861407383323710522L;

    /* renamed from: w0  reason: collision with root package name */
    public static final GregorianChronology f21498w0 = v0(DateTimeZone.f21387a, 4);

    /* renamed from: x0  reason: collision with root package name */
    public static final ConcurrentHashMap f21499x0 = new ConcurrentHashMap();

    private Object readResolve() {
        a R4 = R();
        int i02 = super.i0();
        if (i02 == 0) {
            i02 = 4;
        }
        if (R4 == null) {
            return v0(DateTimeZone.f21387a, i02);
        }
        return v0(R4.n(), i02);
    }

    public static GregorianChronology v0(DateTimeZone dateTimeZone, int i6) {
        GregorianChronology gregorianChronology;
        BasicChronology basicChronology;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.f();
        }
        ConcurrentHashMap concurrentHashMap = f21499x0;
        GregorianChronology[] gregorianChronologyArr = (GregorianChronology[]) concurrentHashMap.get(dateTimeZone);
        if (gregorianChronologyArr == null) {
            gregorianChronologyArr = new GregorianChronology[7];
            GregorianChronology[] gregorianChronologyArr2 = (GregorianChronology[]) concurrentHashMap.putIfAbsent(dateTimeZone, gregorianChronologyArr);
            if (gregorianChronologyArr2 != null) {
                gregorianChronologyArr = gregorianChronologyArr2;
            }
        }
        int i9 = i6 - 1;
        try {
            GregorianChronology gregorianChronology2 = gregorianChronologyArr[i9];
            GregorianChronology gregorianChronology3 = gregorianChronology2;
            if (gregorianChronology2 == null) {
                synchronized (gregorianChronologyArr) {
                    try {
                        GregorianChronology gregorianChronology4 = gregorianChronologyArr[i9];
                        gregorianChronology = gregorianChronology4;
                        if (gregorianChronology4 == null) {
                            DateTimeZone dateTimeZone2 = DateTimeZone.f21387a;
                            if (dateTimeZone == dateTimeZone2) {
                                basicChronology = new BasicChronology((ZonedChronology) null, i6);
                            } else {
                                basicChronology = new BasicChronology(ZonedChronology.W(v0(dateTimeZone2, i6), dateTimeZone), i6);
                            }
                            gregorianChronologyArr[i9] = basicChronology;
                            gregorianChronology = basicChronology;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                gregorianChronology3 = gregorianChronology;
            }
            return gregorianChronology3;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException(j.e(i6, "Invalid min days in first week: "));
        }
    }

    public final a K() {
        return f21498w0;
    }

    public final a L(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.f();
        }
        if (dateTimeZone == super.n()) {
            return this;
        }
        return v0(dateTimeZone, 4);
    }

    public final void Q(a aVar) {
        if (R() == null) {
            super.Q(aVar);
        }
    }

    public final long U(int i6) {
        int i9;
        int i10 = i6 / 100;
        if (i6 < 0) {
            i9 = ((((i6 + 3) >> 2) - i10) + ((i10 + 3) >> 2)) - 1;
        } else {
            i9 = ((i6 >> 2) - i10) + (i10 >> 2);
            if (t0(i6)) {
                i9--;
            }
        }
        return ((((long) i6) * 365) + ((long) (i9 - 719527))) * 86400000;
    }

    public final long V() {
        return 31083597720000L;
    }

    public final long W() {
        return 2629746000L;
    }

    public final long X() {
        return 31556952000L;
    }

    public final long Y() {
        return 15778476000L;
    }

    public final int f0() {
        return 292278993;
    }

    public final int h0() {
        return -292275054;
    }

    public final boolean t0(int i6) {
        if ((i6 & 3) != 0 || (i6 % 100 == 0 && i6 % 400 != 0)) {
            return false;
        }
        return true;
    }
}
