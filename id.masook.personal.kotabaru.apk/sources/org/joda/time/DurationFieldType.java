package org.joda.time;

import N8.a;
import N8.c;
import N8.d;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.chrono.ISOChronology;

public abstract class DurationFieldType implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final DurationFieldType f21402a = new StandardDurationFieldType("eras", (byte) 1);

    /* renamed from: b  reason: collision with root package name */
    public static final DurationFieldType f21403b = new StandardDurationFieldType("centuries", (byte) 2);

    /* renamed from: c  reason: collision with root package name */
    public static final DurationFieldType f21404c = new StandardDurationFieldType("weekyears", (byte) 3);

    /* renamed from: d  reason: collision with root package name */
    public static final DurationFieldType f21405d = new StandardDurationFieldType("years", (byte) 4);

    /* renamed from: e  reason: collision with root package name */
    public static final DurationFieldType f21406e = new StandardDurationFieldType("months", (byte) 5);

    /* renamed from: f  reason: collision with root package name */
    public static final DurationFieldType f21407f = new StandardDurationFieldType("weeks", (byte) 6);

    /* renamed from: g  reason: collision with root package name */
    public static final DurationFieldType f21408g = new StandardDurationFieldType("days", (byte) 7);

    /* renamed from: h  reason: collision with root package name */
    public static final DurationFieldType f21409h = new StandardDurationFieldType("halfdays", (byte) 8);

    /* renamed from: i  reason: collision with root package name */
    public static final DurationFieldType f21410i = new StandardDurationFieldType("hours", (byte) 9);
    public static final DurationFieldType j = new StandardDurationFieldType("minutes", (byte) 10);

    /* renamed from: k  reason: collision with root package name */
    public static final DurationFieldType f21411k = new StandardDurationFieldType("seconds", (byte) 11);

    /* renamed from: l  reason: collision with root package name */
    public static final DurationFieldType f21412l = new StandardDurationFieldType("millis", (byte) 12);
    private static final long serialVersionUID = 8765135187319L;
    private final String iName;

    public static class StandardDurationFieldType extends DurationFieldType {
        private static final long serialVersionUID = 31156755687123L;
        private final byte iOrdinal;

        public StandardDurationFieldType(String str, byte b9) {
            super(str);
            this.iOrdinal = b9;
        }

        private Object readResolve() {
            switch (this.iOrdinal) {
                case 1:
                    return DurationFieldType.f21402a;
                case 2:
                    return DurationFieldType.f21403b;
                case 3:
                    return DurationFieldType.f21404c;
                case 4:
                    return DurationFieldType.f21405d;
                case 5:
                    return DurationFieldType.f21406e;
                case 6:
                    return DurationFieldType.f21407f;
                case 7:
                    return DurationFieldType.f21408g;
                case 8:
                    return DurationFieldType.f21409h;
                case 9:
                    return DurationFieldType.f21410i;
                case 10:
                    return DurationFieldType.j;
                case 11:
                    return DurationFieldType.f21411k;
                case 12:
                    return DurationFieldType.f21412l;
                default:
                    return this;
            }
        }

        public final d a(a aVar) {
            AtomicReference atomicReference = c.f4379a;
            if (aVar == null) {
                aVar = ISOChronology.U();
            }
            switch (this.iOrdinal) {
                case 1:
                    return aVar.j();
                case 2:
                    return aVar.a();
                case 3:
                    return aVar.J();
                case 4:
                    return aVar.P();
                case 5:
                    return aVar.A();
                case 6:
                    return aVar.G();
                case 7:
                    return aVar.h();
                case 8:
                    return aVar.p();
                case 9:
                    return aVar.s();
                case 10:
                    return aVar.y();
                case 11:
                    return aVar.D();
                case 12:
                    return aVar.t();
                default:
                    throw new InternalError();
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StandardDurationFieldType) || this.iOrdinal != ((StandardDurationFieldType) obj).iOrdinal) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return 1 << this.iOrdinal;
        }
    }

    public DurationFieldType(String str) {
        this.iName = str;
    }

    public abstract d a(a aVar);

    public final String b() {
        return this.iName;
    }

    public final String toString() {
        return this.iName;
    }
}
