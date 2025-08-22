package c5;

import java.io.Serializable;
import java.time.LocalDate;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import z.e;

/* renamed from: c5.a  reason: case insensitive filesystem */
public final class C0459a implements Comparable, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final LocalDate f9108a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9109b;

    public C0459a(LocalDate localDate, int i6) {
        k.f(localDate, "date");
        j.k(i6, "owner");
        this.f9108a = localDate;
        this.f9109b = i6;
        localDate.getDayOfMonth();
    }

    public final int compareTo(Object obj) {
        k.f((C0459a) obj, "other");
        throw new UnsupportedOperationException("Compare using the `date` parameter instead. Out and In dates can have the same date values as CalendarDay in another month.");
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
        if (!C0459a.class.equals(cls)) {
            return false;
        }
        k.d(obj, "null cannot be cast to non-null type com.kizitonwose.calendarview.model.CalendarDay");
        C0459a aVar = (C0459a) obj;
        if (!k.a(this.f9108a, aVar.f9108a) || this.f9109b != aVar.f9109b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (e.d(this.f9109b) + this.f9108a.hashCode()) * 31;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CalendarDay { date =  ");
        sb.append(this.f9108a);
        sb.append(", owner = ");
        int i6 = this.f9109b;
        if (i6 == 1) {
            str = "PREVIOUS_MONTH";
        } else if (i6 == 2) {
            str = "THIS_MONTH";
        } else if (i6 != 3) {
            str = "null";
        } else {
            str = "NEXT_MONTH";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
