package v2;

import java.util.HashMap;
import m2.C1409d;
import y2.C1869a;

/* renamed from: v2.a  reason: case insensitive filesystem */
public final class C1786a {

    /* renamed from: a  reason: collision with root package name */
    public final C1869a f23626a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f23627b;

    public C1786a(C1869a aVar, HashMap hashMap) {
        this.f23626a = aVar;
        this.f23627b = hashMap;
    }

    public final long a(C1409d dVar, long j, int i6) {
        long j5;
        long b9 = j - this.f23626a.b();
        C1787b bVar = (C1787b) this.f23627b.get(dVar);
        long j9 = bVar.f23628a;
        int i9 = i6 - 1;
        if (j9 > 1) {
            j5 = j9;
        } else {
            j5 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, (double) i9) * ((double) j9) * Math.max(1.0d, Math.log(10000.0d) / Math.log((double) (j5 * ((long) i9))))), b9), bVar.f23629b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1786a)) {
            return false;
        }
        C1786a aVar = (C1786a) obj;
        if (!this.f23626a.equals(aVar.f23626a) || !this.f23627b.equals(aVar.f23627b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f23626a.hashCode() ^ 1000003) * 1000003) ^ this.f23627b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f23626a + ", values=" + this.f23627b + "}";
    }
}
