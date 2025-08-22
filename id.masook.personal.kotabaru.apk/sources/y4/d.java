package Y4;

import S4.B;
import a5.C0263a;
import a5.b;
import java.sql.Timestamp;
import java.util.Date;

public final class d extends B {

    /* renamed from: b  reason: collision with root package name */
    public static final c f6507b = new c();

    /* renamed from: a  reason: collision with root package name */
    public final B f6508a;

    public d(B b9) {
        this.f6508a = b9;
    }

    public final Object b(C0263a aVar) {
        Date date = (Date) this.f6508a.b(aVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    public final void c(b bVar, Object obj) {
        this.f6508a.c(bVar, (Timestamp) obj);
    }
}
