package V4;

import S4.B;
import S4.C;
import S4.n;
import S4.z;
import Z4.a;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* renamed from: V4.o  reason: case insensitive filesystem */
public final class C0233o implements C {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6059a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6060b;

    public /* synthetic */ C0233o(Object obj, int i6) {
        this.f6059a = i6;
        this.f6060b = obj;
    }

    public final B a(n nVar, a aVar) {
        switch (this.f6059a) {
            case 0:
                if (aVar.f6647a == Number.class) {
                    return (C0234p) this.f6060b;
                }
                return null;
            case 1:
                if (aVar.f6647a == Object.class) {
                    return new C0235q(nVar, (z) this.f6060b);
                }
                return null;
            default:
                Class<GregorianCalendar> cls = aVar.f6647a;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    return (T) this.f6060b;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f6059a) {
            case 2:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((T) this.f6060b) + "]";
            default:
                return super.toString();
        }
    }
}
