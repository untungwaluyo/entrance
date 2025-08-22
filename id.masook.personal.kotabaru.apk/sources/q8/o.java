package Q8;

import N8.b;
import java.util.Locale;

public final class o implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public b f4925a;

    /* renamed from: b  reason: collision with root package name */
    public int f4926b;

    /* renamed from: c  reason: collision with root package name */
    public String f4927c;

    /* renamed from: d  reason: collision with root package name */
    public Locale f4928d;

    public final long a(boolean z9, long j) {
        long j5;
        String str = this.f4927c;
        if (str == null) {
            j5 = this.f4925a.K(j, this.f4926b);
        } else {
            j5 = this.f4925a.J(j, str, this.f4928d);
        }
        if (z9) {
            return this.f4925a.E(j5);
        }
        return j5;
    }

    public final int compareTo(Object obj) {
        b bVar = ((o) obj).f4925a;
        int a3 = q.a(this.f4925a.x(), bVar.x());
        if (a3 != 0) {
            return a3;
        }
        return q.a(this.f4925a.l(), bVar.l());
    }
}
