package org.joda.time.chrono;

import N8.a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.j;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.SkipDateTimeField;

public final class JulianChronology extends BasicGJChronology {
    private static final long serialVersionUID = -8731039522547897247L;

    /* renamed from: w0  reason: collision with root package name */
    public static final JulianChronology f21503w0 = v0(DateTimeZone.f21387a, 4);

    /* renamed from: x0  reason: collision with root package name */
    public static final ConcurrentHashMap f21504x0 = new ConcurrentHashMap();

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

    public static JulianChronology v0(DateTimeZone dateTimeZone, int i6) {
        JulianChronology julianChronology;
        BasicChronology basicChronology;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.f();
        }
        ConcurrentHashMap concurrentHashMap = f21504x0;
        JulianChronology[] julianChronologyArr = (JulianChronology[]) concurrentHashMap.get(dateTimeZone);
        if (julianChronologyArr == null) {
            julianChronologyArr = new JulianChronology[7];
            JulianChronology[] julianChronologyArr2 = (JulianChronology[]) concurrentHashMap.putIfAbsent(dateTimeZone, julianChronologyArr);
            if (julianChronologyArr2 != null) {
                julianChronologyArr = julianChronologyArr2;
            }
        }
        int i9 = i6 - 1;
        try {
            JulianChronology julianChronology2 = julianChronologyArr[i9];
            JulianChronology julianChronology3 = julianChronology2;
            if (julianChronology2 == null) {
                synchronized (julianChronologyArr) {
                    try {
                        JulianChronology julianChronology4 = julianChronologyArr[i9];
                        julianChronology = julianChronology4;
                        if (julianChronology4 == null) {
                            DateTimeZone dateTimeZone2 = DateTimeZone.f21387a;
                            if (dateTimeZone == dateTimeZone2) {
                                basicChronology = new BasicChronology((ZonedChronology) null, i6);
                            } else {
                                basicChronology = new BasicChronology(ZonedChronology.W(v0(dateTimeZone2, i6), dateTimeZone), i6);
                            }
                            julianChronologyArr[i9] = basicChronology;
                            julianChronology = basicChronology;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                julianChronology3 = julianChronology;
            }
            return julianChronology3;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException(j.e(i6, "Invalid min days in first week: "));
        }
    }

    public final a K() {
        return f21503w0;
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
            aVar.f21510E = new SkipDateTimeField(this, aVar.f21510E);
            aVar.f21507B = new SkipDateTimeField(this, aVar.f21507B);
        }
    }

    public final long U(int i6) {
        int i9;
        int i10 = i6 - 1968;
        if (i10 <= 0) {
            i9 = (i6 - 1965) >> 2;
        } else {
            int i11 = i10 >> 2;
            if (!t0(i6)) {
                i9 = i11 + 1;
            } else {
                i9 = i11;
            }
        }
        return (((((long) i10) * 365) + ((long) i9)) * 86400000) - 62035200000L;
    }

    public final long V() {
        return 31083663600000L;
    }

    public final long W() {
        return 2629800000L;
    }

    public final long X() {
        return 31557600000L;
    }

    public final long Y() {
        return 15778800000L;
    }

    public final long Z(int i6, int i9, int i10) {
        if (i6 <= 0) {
            if (i6 != 0) {
                i6++;
            } else {
                throw new IllegalFieldValueException(DateTimeFieldType.f21368e, Integer.valueOf(i6), (Integer) null, (Integer) null);
            }
        }
        return super.Z(i6, i9, i10);
    }

    public final int f0() {
        return 292272992;
    }

    public final int h0() {
        return -292269054;
    }

    public final boolean t0(int i6) {
        return (i6 & 3) == 0;
    }
}
