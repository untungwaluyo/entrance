package c5;

import I7.n;
import java.io.Serializable;
import java.time.YearMonth;
import java.util.List;
import kotlin.jvm.internal.k;

/* renamed from: c5.b  reason: case insensitive filesystem */
public final class C0460b implements Comparable, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final YearMonth f9110a;

    /* renamed from: b  reason: collision with root package name */
    public final List f9111b;

    /* renamed from: c  reason: collision with root package name */
    public final int f9112c;

    /* renamed from: d  reason: collision with root package name */
    public final int f9113d;

    public C0460b(YearMonth yearMonth, List list, int i6, int i9) {
        k.f(yearMonth, "yearMonth");
        this.f9110a = yearMonth;
        this.f9111b = list;
        this.f9112c = i6;
        this.f9113d = i9;
        yearMonth.getYear();
        yearMonth.getMonthValue();
    }

    public final int compareTo(Object obj) {
        C0460b bVar = (C0460b) obj;
        k.f(bVar, "other");
        int e9 = this.f9110a.compareTo(bVar.f9110a);
        if (e9 == 0) {
            return k.i(this.f9112c, bVar.f9112c);
        }
        return e9;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!C0460b.class.equals(cls)) {
            return false;
        }
        k.d(obj, "null cannot be cast to non-null type com.kizitonwose.calendarview.model.CalendarMonth");
        C0460b bVar = (C0460b) obj;
        if (k.a(this.f9110a, bVar.f9110a)) {
            List list = this.f9111b;
            Object Y8 = n.Y((List) n.Y(list));
            List list2 = bVar.f9111b;
            if (!k.a(Y8, n.Y((List) n.Y(list2))) || !k.a(n.c0((List) n.c0(list)), n.c0((List) n.c0(list2)))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        List list = this.f9111b;
        return ((C0459a) n.c0((List) n.c0(list))).hashCode() + ((C0459a) n.Y((List) n.Y(list))).hashCode() + (this.f9110a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CalendarMonth { first = ");
        List list = this.f9111b;
        sb.append(n.Y((List) n.Y(list)));
        sb.append(", last = ");
        sb.append(n.c0((List) n.c0(list)));
        sb.append("} indexInSameMonth = ");
        sb.append(this.f9112c);
        sb.append(", numberOfSameMonth = ");
        sb.append(this.f9113d);
        return sb.toString();
    }
}
