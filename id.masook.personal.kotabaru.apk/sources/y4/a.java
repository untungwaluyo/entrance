package Y4;

import S4.B;
import S4.C;
import S4.n;
import a5.C0263a;
import a5.b;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

public final class a extends B {

    /* renamed from: b  reason: collision with root package name */
    public static final C0000a f6503b = new C0000a();

    /* renamed from: a  reason: collision with root package name */
    public final SimpleDateFormat f6504a;

    /* renamed from: Y4.a$a  reason: collision with other inner class name */
    public class C0000a implements C {
        public final B a(n nVar, Z4.a aVar) {
            if (aVar.f6647a == Date.class) {
                return new a(0);
            }
            return null;
        }
    }

    public /* synthetic */ a(int i6) {
        this();
    }

    public final Object b(C0263a aVar) {
        Date date;
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        String x02 = aVar.x0();
        synchronized (this) {
            TimeZone timeZone = this.f6504a.getTimeZone();
            try {
                date = new Date(this.f6504a.parse(x02).getTime());
                this.f6504a.setTimeZone(timeZone);
            } catch (ParseException e9) {
                throw new RuntimeException("Failed parsing '" + x02 + "' as SQL Date; at path " + aVar.w(true), e9);
            } catch (Throwable th) {
                this.f6504a.setTimeZone(timeZone);
                throw th;
            }
        }
        return date;
    }

    public final void c(b bVar, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            bVar.w();
            return;
        }
        synchronized (this) {
            format = this.f6504a.format(date);
        }
        bVar.t0(format);
    }

    private a() {
        this.f6504a = new SimpleDateFormat("MMM d, yyyy");
    }
}
