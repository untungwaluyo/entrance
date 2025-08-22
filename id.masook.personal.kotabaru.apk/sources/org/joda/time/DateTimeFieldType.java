package org.joda.time;

import N8.a;
import N8.b;
import N8.c;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.chrono.ISOChronology;

public abstract class DateTimeFieldType implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final DateTimeFieldType f21364a;

    /* renamed from: b  reason: collision with root package name */
    public static final DateTimeFieldType f21365b;

    /* renamed from: c  reason: collision with root package name */
    public static final DateTimeFieldType f21366c;

    /* renamed from: d  reason: collision with root package name */
    public static final DateTimeFieldType f21367d;

    /* renamed from: e  reason: collision with root package name */
    public static final DateTimeFieldType f21368e;

    /* renamed from: f  reason: collision with root package name */
    public static final DateTimeFieldType f21369f;

    /* renamed from: g  reason: collision with root package name */
    public static final DateTimeFieldType f21370g;

    /* renamed from: h  reason: collision with root package name */
    public static final DateTimeFieldType f21371h;

    /* renamed from: i  reason: collision with root package name */
    public static final DateTimeFieldType f21372i;
    public static final DateTimeFieldType j;

    /* renamed from: k  reason: collision with root package name */
    public static final DateTimeFieldType f21373k;

    /* renamed from: l  reason: collision with root package name */
    public static final DateTimeFieldType f21374l;

    /* renamed from: m  reason: collision with root package name */
    public static final DateTimeFieldType f21375m;

    /* renamed from: n  reason: collision with root package name */
    public static final DateTimeFieldType f21376n;

    /* renamed from: o  reason: collision with root package name */
    public static final DateTimeFieldType f21377o;

    /* renamed from: p  reason: collision with root package name */
    public static final DateTimeFieldType f21378p;

    /* renamed from: q  reason: collision with root package name */
    public static final DateTimeFieldType f21379q;

    /* renamed from: r  reason: collision with root package name */
    public static final DateTimeFieldType f21380r;

    /* renamed from: s  reason: collision with root package name */
    public static final DateTimeFieldType f21381s;
    private static final long serialVersionUID = -42615285973990L;

    /* renamed from: t  reason: collision with root package name */
    public static final DateTimeFieldType f21382t;

    /* renamed from: u  reason: collision with root package name */
    public static final DateTimeFieldType f21383u;

    /* renamed from: v  reason: collision with root package name */
    public static final DateTimeFieldType f21384v;

    /* renamed from: w  reason: collision with root package name */
    public static final DateTimeFieldType f21385w;
    private final String iName;

    public static class StandardDateTimeFieldType extends DateTimeFieldType {
        private static final long serialVersionUID = -9937958251642L;
        private final byte iOrdinal;
        public final transient DurationFieldType x;

        /* renamed from: y  reason: collision with root package name */
        public final transient DurationFieldType f21386y;

        public StandardDateTimeFieldType(String str, byte b9, DurationFieldType durationFieldType, DurationFieldType durationFieldType2) {
            super(str);
            this.iOrdinal = b9;
            this.x = durationFieldType;
            this.f21386y = durationFieldType2;
        }

        private Object readResolve() {
            switch (this.iOrdinal) {
                case 1:
                    return DateTimeFieldType.f21364a;
                case 2:
                    return DateTimeFieldType.f21365b;
                case 3:
                    return DateTimeFieldType.f21366c;
                case 4:
                    return DateTimeFieldType.f21367d;
                case 5:
                    return DateTimeFieldType.f21368e;
                case 6:
                    return DateTimeFieldType.f21369f;
                case 7:
                    return DateTimeFieldType.f21370g;
                case 8:
                    return DateTimeFieldType.f21371h;
                case 9:
                    return DateTimeFieldType.f21372i;
                case 10:
                    return DateTimeFieldType.j;
                case 11:
                    return DateTimeFieldType.f21373k;
                case 12:
                    return DateTimeFieldType.f21374l;
                case 13:
                    return DateTimeFieldType.f21375m;
                case 14:
                    return DateTimeFieldType.f21376n;
                case 15:
                    return DateTimeFieldType.f21377o;
                case 16:
                    return DateTimeFieldType.f21378p;
                case 17:
                    return DateTimeFieldType.f21379q;
                case 18:
                    return DateTimeFieldType.f21380r;
                case 19:
                    return DateTimeFieldType.f21381s;
                case 20:
                    return DateTimeFieldType.f21382t;
                case 21:
                    return DateTimeFieldType.f21383u;
                case 22:
                    return DateTimeFieldType.f21384v;
                case 23:
                    return DateTimeFieldType.f21385w;
                default:
                    return this;
            }
        }

        public final DurationFieldType a() {
            return this.x;
        }

        public final b b(a aVar) {
            AtomicReference atomicReference = c.f4379a;
            if (aVar == null) {
                aVar = ISOChronology.U();
            }
            switch (this.iOrdinal) {
                case 1:
                    return aVar.i();
                case 2:
                    return aVar.O();
                case 3:
                    return aVar.b();
                case 4:
                    return aVar.N();
                case 5:
                    return aVar.M();
                case 6:
                    return aVar.g();
                case 7:
                    return aVar.z();
                case 8:
                    return aVar.e();
                case 9:
                    return aVar.I();
                case 10:
                    return aVar.H();
                case 11:
                    return aVar.F();
                case 12:
                    return aVar.f();
                case 13:
                    return aVar.o();
                case 14:
                    return aVar.r();
                case 15:
                    return aVar.d();
                case 16:
                    return aVar.c();
                case 17:
                    return aVar.q();
                case 18:
                    return aVar.w();
                case 19:
                    return aVar.x();
                case 20:
                    return aVar.B();
                case 21:
                    return aVar.C();
                case 22:
                    return aVar.u();
                case 23:
                    return aVar.v();
                default:
                    throw new InternalError();
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StandardDateTimeFieldType) || this.iOrdinal != ((StandardDateTimeFieldType) obj).iOrdinal) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return 1 << this.iOrdinal;
        }
    }

    static {
        DurationFieldType durationFieldType = DurationFieldType.f21402a;
        f21364a = new StandardDateTimeFieldType("era", (byte) 1, durationFieldType, (DurationFieldType) null);
        DurationFieldType durationFieldType2 = DurationFieldType.f21405d;
        f21365b = new StandardDateTimeFieldType("yearOfEra", (byte) 2, durationFieldType2, durationFieldType);
        DurationFieldType durationFieldType3 = DurationFieldType.f21403b;
        f21366c = new StandardDateTimeFieldType("centuryOfEra", (byte) 3, durationFieldType3, durationFieldType);
        f21367d = new StandardDateTimeFieldType("yearOfCentury", (byte) 4, durationFieldType2, durationFieldType3);
        f21368e = new StandardDateTimeFieldType("year", (byte) 5, durationFieldType2, (DurationFieldType) null);
        DurationFieldType durationFieldType4 = DurationFieldType.f21408g;
        f21369f = new StandardDateTimeFieldType("dayOfYear", (byte) 6, durationFieldType4, durationFieldType2);
        DurationFieldType durationFieldType5 = DurationFieldType.f21406e;
        f21370g = new StandardDateTimeFieldType("monthOfYear", (byte) 7, durationFieldType5, durationFieldType2);
        f21371h = new StandardDateTimeFieldType("dayOfMonth", (byte) 8, durationFieldType4, durationFieldType5);
        DurationFieldType durationFieldType6 = DurationFieldType.f21404c;
        f21372i = new StandardDateTimeFieldType("weekyearOfCentury", (byte) 9, durationFieldType6, durationFieldType3);
        j = new StandardDateTimeFieldType("weekyear", (byte) 10, durationFieldType6, (DurationFieldType) null);
        DurationFieldType durationFieldType7 = DurationFieldType.f21407f;
        f21373k = new StandardDateTimeFieldType("weekOfWeekyear", (byte) 11, durationFieldType7, durationFieldType6);
        f21374l = new StandardDateTimeFieldType("dayOfWeek", (byte) 12, durationFieldType4, durationFieldType7);
        DurationFieldType durationFieldType8 = DurationFieldType.f21409h;
        f21375m = new StandardDateTimeFieldType("halfdayOfDay", (byte) 13, durationFieldType8, durationFieldType4);
        DurationFieldType durationFieldType9 = DurationFieldType.f21410i;
        f21376n = new StandardDateTimeFieldType("hourOfHalfday", (byte) 14, durationFieldType9, durationFieldType8);
        f21377o = new StandardDateTimeFieldType("clockhourOfHalfday", (byte) 15, durationFieldType9, durationFieldType8);
        f21378p = new StandardDateTimeFieldType("clockhourOfDay", (byte) 16, durationFieldType9, durationFieldType4);
        f21379q = new StandardDateTimeFieldType("hourOfDay", (byte) 17, durationFieldType9, durationFieldType4);
        DurationFieldType durationFieldType10 = DurationFieldType.j;
        f21380r = new StandardDateTimeFieldType("minuteOfDay", (byte) 18, durationFieldType10, durationFieldType4);
        f21381s = new StandardDateTimeFieldType("minuteOfHour", (byte) 19, durationFieldType10, durationFieldType9);
        DurationFieldType durationFieldType11 = DurationFieldType.f21411k;
        f21382t = new StandardDateTimeFieldType("secondOfDay", (byte) 20, durationFieldType11, durationFieldType4);
        f21383u = new StandardDateTimeFieldType("secondOfMinute", (byte) 21, durationFieldType11, durationFieldType10);
        DurationFieldType durationFieldType12 = DurationFieldType.f21412l;
        f21384v = new StandardDateTimeFieldType("millisOfDay", (byte) 22, durationFieldType12, durationFieldType4);
        f21385w = new StandardDateTimeFieldType("millisOfSecond", (byte) 23, durationFieldType12, durationFieldType11);
    }

    public DateTimeFieldType(String str) {
        this.iName = str;
    }

    public abstract DurationFieldType a();

    public abstract b b(a aVar);

    public final String c() {
        return this.iName;
    }

    public final String toString() {
        return this.iName;
    }
}
