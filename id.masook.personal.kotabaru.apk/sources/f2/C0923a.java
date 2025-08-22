package f2;

import d8.l;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import kotlin.jvm.internal.k;
import org.joda.time.DateTime;
import org.joda.time.Duration;
import org.joda.time.LocalDate;
import org.joda.time.base.BaseDateTime;
import org.joda.time.format.a;

/* renamed from: f2.a  reason: case insensitive filesystem */
public abstract class C0923a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f16149a = 0;

    static {
        new DateTime(0);
        k.b(Duration.f21401a, "Duration.ZERO");
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [org.joda.time.base.BaseDateTime, org.joda.time.DateTime] */
    public static final DateTime a(String str) {
        try {
            if (l.N("yyyy-MM-dd")) {
                return new BaseDateTime((Object) str);
            }
            return DateTime.m(str, a.a("yyyy-MM-dd"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final LocalDate b(Date date) {
        HashSet hashSet = LocalDate.f21423b;
        if (date.getTime() >= 0) {
            return new LocalDate(date.getYear() + 1900, date.getMonth() + 1, date.getDate());
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        int i6 = gregorianCalendar.get(0);
        int i9 = gregorianCalendar.get(1);
        if (i6 != 1) {
            i9 = 1 - i9;
        }
        return new LocalDate(i9, gregorianCalendar.get(2) + 1, gregorianCalendar.get(5));
    }
}
