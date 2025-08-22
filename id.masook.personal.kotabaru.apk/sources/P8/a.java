package P8;

import O8.c;
import Q8.C0157a;
import Q8.t;
import a.C0252a;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeZone;
import org.joda.time.Instant;
import org.joda.time.LocalDate;
import org.joda.time.chrono.BaseChronology;
import org.joda.time.chrono.BuddhistChronology;
import org.joda.time.chrono.GJChronology;
import org.joda.time.chrono.GregorianChronology;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.chrono.JulianChronology;

public final class a extends C0252a implements f, g {

    /* renamed from: d  reason: collision with root package name */
    public static final a f4649d = new a(0);

    /* renamed from: e  reason: collision with root package name */
    public static final a f4650e = new a(1);

    /* renamed from: f  reason: collision with root package name */
    public static final a f4651f = new a(2);

    /* renamed from: g  reason: collision with root package name */
    public static final a f4652g = new a(3);

    /* renamed from: h  reason: collision with root package name */
    public static final a f4653h = new a(4);

    /* renamed from: i  reason: collision with root package name */
    public static final a f4654i = new a(5);

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4655c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i6) {
        super(5);
        this.f4655c = i6;
    }

    public N8.a a(Object obj) {
        DateTimeZone dateTimeZone;
        Instant instant;
        switch (this.f4655c) {
            case 0:
                Calendar calendar = (Calendar) obj;
                try {
                    dateTimeZone = DateTimeZone.e(calendar.getTimeZone());
                } catch (IllegalArgumentException unused) {
                    dateTimeZone = DateTimeZone.f();
                }
                if (calendar.getClass().getName().endsWith(".BuddhistCalendar")) {
                    return BuddhistChronology.U(dateTimeZone);
                }
                if (!(calendar instanceof GregorianCalendar)) {
                    return ISOChronology.V(dateTimeZone);
                }
                long time = ((GregorianCalendar) calendar).getGregorianChange().getTime();
                if (time == Long.MIN_VALUE) {
                    return GregorianChronology.v0(dateTimeZone, 4);
                }
                if (time == Long.MAX_VALUE) {
                    return JulianChronology.v0(dateTimeZone, 4);
                }
                if (time == GJChronology.f21496K.b()) {
                    instant = null;
                } else {
                    instant = new Instant(time);
                }
                return GJChronology.X(dateTimeZone, instant, 4);
            case 4:
                N8.a a3 = ((c) obj).a();
                AtomicReference atomicReference = N8.c.f4379a;
                if (a3 == null) {
                    return ISOChronology.U();
                }
                return a3;
            default:
                return super.a(obj);
        }
    }

    public final Class b() {
        switch (this.f4655c) {
            case 0:
                return Calendar.class;
            case 1:
                return Date.class;
            case 2:
                return Long.class;
            case 3:
                return null;
            case 4:
                return c.class;
            default:
                return String.class;
        }
    }

    public int[] c(LocalDate localDate, Date date, N8.a aVar, C0157a aVar2) {
        switch (this.f4655c) {
            case 5:
                DateTimeZone dateTimeZone = aVar2.f4897f;
                if (dateTimeZone != null) {
                    aVar = aVar.L(dateTimeZone);
                }
                long b9 = aVar2.g(aVar).b((String) date);
                BaseChronology baseChronology = (BaseChronology) aVar;
                baseChronology.getClass();
                int[] iArr = new int[3];
                for (int i6 = 0; i6 < 3; i6++) {
                    iArr[i6] = localDate.e(i6).b(baseChronology).c(b9);
                }
                return iArr;
            default:
                return super.c(localDate, date, aVar, aVar2);
        }
    }

    public long d(Object obj, N8.a aVar) {
        switch (this.f4655c) {
            case 0:
                return ((Calendar) obj).getTime().getTime();
            case 1:
                return ((Date) obj).getTime();
            case 2:
                return ((Long) obj).longValue();
            case 4:
                return ((c) obj).b();
            case 5:
                return t.e0.g(aVar).b((String) obj);
            default:
                return super.d(obj, aVar);
        }
    }
}
