package Y4;

import S4.B;
import S4.C;
import S4.n;
import a5.C0263a;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

public final class b extends B {

    /* renamed from: b  reason: collision with root package name */
    public static final a f6505b = new a();

    /* renamed from: a  reason: collision with root package name */
    public final SimpleDateFormat f6506a;

    public class a implements C {
        public final B a(n nVar, Z4.a aVar) {
            if (aVar.f6647a == Time.class) {
                return new b(0);
            }
            return null;
        }
    }

    public /* synthetic */ b(int i6) {
        this();
    }

    public final Object b(C0263a aVar) {
        Time time;
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        String x02 = aVar.x0();
        synchronized (this) {
            TimeZone timeZone = this.f6506a.getTimeZone();
            try {
                time = new Time(this.f6506a.parse(x02).getTime());
                this.f6506a.setTimeZone(timeZone);
            } catch (ParseException e9) {
                throw new RuntimeException("Failed parsing '" + x02 + "' as SQL Time; at path " + aVar.w(true), e9);
            } catch (Throwable th) {
                this.f6506a.setTimeZone(timeZone);
                throw th;
            }
        }
        return time;
    }

    public final void c(a5.b bVar, Object obj) {
        String format;
        Time time = (Time) obj;
        if (time == null) {
            bVar.w();
            return;
        }
        synchronized (this) {
            format = this.f6506a.format(time);
        }
        bVar.t0(format);
    }

    private b() {
        this.f6506a = new SimpleDateFormat("hh:mm:ss a");
    }
}
